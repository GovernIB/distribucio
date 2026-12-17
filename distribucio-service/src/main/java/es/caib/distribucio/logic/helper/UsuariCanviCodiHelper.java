package es.caib.distribucio.logic.helper;

import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import es.caib.distribucio.logic.intf.dto.UsuariCanviCodiEstatDto;
import es.caib.distribucio.logic.intf.dto.UsuariCodiBloqueigDto;
import es.caib.distribucio.logic.intf.exception.NotFoundException;
import es.caib.distribucio.logic.intf.exception.UsuariCanviCodiException;
import es.caib.distribucio.logic.intf.exception.ValidationException;
import es.caib.distribucio.logic.intf.util.Utils;
import es.caib.distribucio.persist.entity.UsuariCanviCodiEntity;
import es.caib.distribucio.persist.entity.UsuariEntity;
import es.caib.distribucio.persist.repository.ExecucioMassivaRepository;
import es.caib.distribucio.persist.repository.UsuariCanviCodiRepository;
import es.caib.distribucio.persist.repository.UsuariRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Bloqueig dels dos usuaris d'un canvi de codi mentre dura, i codis d'usuari retirats pels canvis ja fets.
 * El canvi el fa {@link UsuariCodiHelper#updateUsuariCodi}; aquest helper n'és el control d'accés.
 * <p/>
 * <b>Bloqueig.</b> Abans del canvi es desa a l'historial ({@code dis_usuari_canvi_codi}) una fila EN_CURS, en una
 * transacció pròpia: quan {@link #bloquejar} torna, el bloqueig ja està confirmat. A partir d'aquí:
 * <ul>
 *     <li>Les peticions dels dos usuaris es comproven contra els codis bloquejats <b>en memòria</b> (veure
 *     {@link #getBloqueig}), sense accedir a la base de dades. <b>Només val amb un sol node</b>: amb més d'un,
 *     els altres no veurien el bloqueig.</li>
 *     <li>La tasca d'execucions massives ajorna les dels dos usuaris segons la base de dades
 *     ({@code ExecucioMassivaRepository.findMassivesAmbPendentsByEntitatPerProcessar}). Com que el canvi els
 *     passa al codi nou, després s'executen en nom de l'usuari nou.</li>
 *     <li>No es pot començar cap altre canvi amb cap dels dos codis.</li>
 * </ul>
 * Quan el canvi es confirma, la fila passa a FET; si falla, a ERROR. Si el servidor cau a mitges, la fila EN_CURS
 * caduca sola als {@link #CADUCITAT_MS} (i el bloqueig de memòria es perd amb el reinici).
 * <p/>
 * <b>Codis retirats.</b> Un codi amb un canvi FET com a codi antic i sense usuari a {@code dis_usuari} està
 * retirat: no es torna a crear l'usuari (ni en iniciar sessió, ni en refrescar-ne les dades, ni en fer-hi
 * referència) i a qui hi intenta entrar se li indica el codi nou. Si el codi es torna a assignar a un usuari
 * (desfent el canvi), deixa d'estar retirat.
 *
 * @author Límit Tecnologies
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class UsuariCanviCodiHelper {

	/** Timeout (en segons) de la transacció del canvi. */
	public static final int TIMEOUT_CANVI_S = 1200;
	/**
	 * Caducitat del bloqueig de la base de dades si el servidor cau a mitges. Ha de ser més gran que l'espera
	 * màxima més {@link #TIMEOUT_CANVI_S}: el bloqueig no pot caducar mentre el canvi encara es pot confirmar.
	 */
	public static final long CADUCITAT_MS = 30 * 60 * 1000L;
	/** Propietat amb els segons d'espera entre bloquejar i fer el canvi. */
	public static final String PROPIETAT_ESPERA = "es.caib.distribucio.usuari.canvi.codi.espera.segons";
	public static final int ESPERA_PER_DEFECTE_S = 5;
	public static final int ESPERA_MAXIMA_S = 60;

	private final UsuariRepository usuariRepository;
	private final UsuariCanviCodiRepository usuariCanviCodiRepository;
	private final ExecucioMassivaRepository execucioMassivaRepository;
	private final MessageHelper messageHelper;
	private final ConfigHelper configHelper;
	private final EventHelper eventHelper;

	/**
	 * Codis amb un canvi en curs, antics i nous, amb el nombre de canvis que el tenen bloquejat. Normalment
	 * és 1: dos canvis amb un codi en comú no poden passar alhora de {@link #comprovarAbansDelCanvi}, però sí que
	 * poden estar bloquejats a la vegada un instant, i el primer que acaba no ha de desbloquejar el de l'altre.
	 */
	private final Map<String, Integer> codisEnCurs = new ConcurrentHashMap<>();
	/**
	 * Codis retirats ja consultats: codi actual de l'usuari, o buit si el codi no està retirat. Es buida
	 * cada vegada que es confirma un canvi. La generació evita que una consulta que ha començat abans de
	 * buidar-lo hi desi un resultat de l'estat anterior.
	 */
	private final Map<String, Optional<String>> codisCanviats = new ConcurrentHashMap<>();
	private long generacioCodisCanviats = 0;

	/** Límit de caducitat: els canvis en curs començats abans d'aquesta data ja no compten. */
	public static Date getLimitCaducitat(Date ara) {
		return new Date(ara.getTime() - CADUCITAT_MS);
	}

	/**
	 * B L O Q U E I G
	 */

	/**
	 * Bloqueja els dos codis a la base de dades en una transacció pròpia: quan torna, el bloqueig ja està
	 * confirmat. Comprova que l'usuari antic existeixi, que cap dels dos codis tingui un altre canvi en curs i
	 * que cap dels dos usuaris tingui execucions massives en curs. Mentre es fa, la fila de l'usuari antic
	 * queda bloquejada, perquè dos canvis del mateix usuari no puguin començar alhora. Després cal
	 * {@link #activar}.
	 *
	 * @return l'identificador del canvi a l'historial.
	 */
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public Long bloquejar(String codiAntic, String codiNou) {
		Date ara = new Date();
		tancarCanvisCaducats(ara);
		UsuariEntity usuariAntic = usuariRepository.findByCodiPerActualitzar(codiAntic);
		if (usuariAntic == null) {
			throw new NotFoundException(codiAntic, UsuariEntity.class);
		}
		if (usuariCanviCodiRepository.countEnCurs(Arrays.asList(codiAntic, codiNou), getLimitCaducitat(ara)) > 0) {
			throw new UsuariCanviCodiException(
					UsuariCanviCodiException.Motiu.CANVI_EN_CURS,
					messageHelper.getMessage("usuari.canvi.codi.en.curs"));
		}
		comprovarExecucionsMassivesEnCurs(codiAntic, codiNou);
		UsuariCanviCodiEntity canvi = usuariCanviCodiRepository.save(
				UsuariCanviCodiEntity.enCurs(codiAntic, codiNou, ara));
		log.info("Canvi de codi d'usuari {} -> {}: usuaris bloquejats (canvi {})", codiAntic, codiNou, canvi.getId());
		return canvi.getId();
	}

	/**
	 * Bloqueja els dos codis per a les peticions, un cop confirmat el bloqueig a la base de dades, i tanca les
	 * connexions SSE dels dos usuaris perquè la interfície REACT ho detecti tot d'una.
	 */
	public void activar(String codiAntic, String codiNou) {
		List<String> codis = Arrays.asList(codiAntic, codiNou);
		codis.forEach(codi -> codisEnCurs.merge(codi, 1, Integer::sum));
		eventHelper.notifyUsuarisBloquejats(codis);
	}

	/** Desbloqueja els dos codis per a les peticions, quan el canvi ha acabat (bé o malament). */
	public void desactivar(String codiAntic, String codiNou) {
		for (String codi: Arrays.asList(codiAntic, codiNou)) {
			codisEnCurs.computeIfPresent(codi, (c, canvis) -> canvis > 1 ? canvis - 1 : null);
		}
	}

	/** Mil·lisegons d'espera entre bloquejar i fer el canvi, perquè acabin les peticions que ja eren en curs. */
	public long getEsperaMs() {
		int segons = ESPERA_PER_DEFECTE_S;
		String valor = configHelper.getConfig(PROPIETAT_ESPERA);
		if (valor != null && !valor.trim().isEmpty()) {
			try {
				segons = Integer.parseInt(valor.trim());
			} catch (NumberFormatException ex) {
				log.warn("Valor no numèric a la propietat {} ({}): s'esperaran {} s", PROPIETAT_ESPERA, valor, ESPERA_PER_DEFECTE_S);
			}
		}
		return Math.max(0, Math.min(ESPERA_MAXIMA_S, segons)) * 1000L;
	}

	/**
	 * Comprovacions al principi de la transacció del canvi (que ha de ser la que crida): que el bloqueig encara
	 * sigui vigent, que no hi hagi cap altre canvi en curs amb algun dels dos codis i que, durant l'espera, la
	 * tasca d'execucions massives no n'hagi començat cap dels dos usuaris. Torna l'usuari antic, amb la fila
	 * bloquejada fins al final del canvi.
	 */
	@Transactional(propagation = Propagation.MANDATORY)
	public UsuariEntity comprovarAbansDelCanvi(Long canviId, String codiAntic, String codiNou) {
		Date limitCaducitat = getLimitCaducitat(new Date());
		UsuariCanviCodiEntity canvi = usuariCanviCodiRepository.findById(canviId).orElse(null);
		if (canvi == null
				|| canvi.getEstat() != UsuariCanviCodiEstatDto.EN_CURS
				|| !canvi.getDataInici().after(limitCaducitat)) {
			throw new ValidationException(messageHelper.getMessage("usuari.canvi.codi.bloqueig.perdut"));
		}
		UsuariEntity usuariAntic = usuariRepository.findByCodiPerActualitzar(codiAntic);
		if (usuariAntic == null) {
			throw new NotFoundException(codiAntic, UsuariEntity.class);
		}
		if (usuariCanviCodiRepository.countAltresEnCurs(canviId, Arrays.asList(codiAntic, codiNou), limitCaducitat) > 0) {
			throw new UsuariCanviCodiException(
					UsuariCanviCodiException.Motiu.CANVI_EN_CURS,
					messageHelper.getMessage("usuari.canvi.codi.en.curs"));
		}
		comprovarExecucionsMassivesEnCurs(codiAntic, codiNou);
		return usuariAntic;
	}

	/** Al final de la transacció del canvi (que ha de ser la que crida): el canvi queda FET a l'historial. */
	@Transactional(propagation = Propagation.MANDATORY)
	public void registrarFet(Long canviId, long registresModificats) {
		usuariCanviCodiRepository.findById(canviId).ifPresent(
				canvi -> canvi.updateFet(new Date(), registresModificats));
	}

	/** Deixa a l'historial, en una transacció pròpia, que el canvi no s'ha fet. Treu el bloqueig de la base de dades. */
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void registrarError(Long canviId, String errorMissatge) {
		usuariCanviCodiRepository.findById(canviId).
				filter(canvi -> canvi.getEstat() == UsuariCanviCodiEstatDto.EN_CURS).
				ifPresent(canvi -> canvi.updateError(new Date(), errorMissatge));
	}

	/**
	 * Un canvi s'ha confirmat: s'oblida el que se sabia dels codis retirats. S'ha de cridar després del commit
	 * i abans de {@link #desactivar}: altrament, entre una cosa i l'altra, una petició amb el codi antic podria
	 * trobar la resposta antiga ("no retirat") i passar.
	 */
	public void canviConfirmat() {
		synchronized (codisCanviats) {
			generacioCodisCanviats++;
			codisCanviats.clear();
		}
	}

	/**
	 * C O M P R O V A C I O N S   D E L S   C O D I S
	 */

	/**
	 * Indica si l'usuari amb aquest codi ha de quedar fora de l'aplicació: perquè té un canvi en curs (com a
	 * codi antic o com a nou) o perquè el codi ja s'ha retirat. Es consulta a cada petició: no accedeix a la
	 * base de dades si no és la primera vegada que es consulta el codi des de l'últim canvi confirmat.
	 *
	 * @return null si l'usuari pot continuar.
	 */
	public UsuariCodiBloqueigDto getBloqueig(String codi) {
		String codiNormalitzat = Utils.normalitzarCodiUsuari(codi);
		if (codiNormalitzat == null) {
			return null;
		}
		if (codisEnCurs.containsKey(codiNormalitzat)) {
			return UsuariCodiBloqueigDto.canviEnCurs();
		}
		String codiNou = getCodiNouMemoritzat(codiNormalitzat);
		return codiNou != null ? UsuariCodiBloqueigDto.codiCanviat(codiNou) : null;
	}

	/** Si el codi té un canvi en curs, com a codi antic o com a nou. No accedeix a la base de dades. */
	public boolean isCodiEnCurs(String codi) {
		String codiNormalitzat = Utils.normalitzarCodiUsuari(codi);
		return codiNormalitzat != null && codisEnCurs.containsKey(codiNormalitzat);
	}

	/**
	 * Comprovació abans de crear un usuari a {@code dis_usuari}, per a tots els punts que ho fan: no es pot
	 * crear un usuari amb un canvi de codi en curs (el canvi el crea o el modifica) ni amb un codi retirat.
	 * Consulta la base de dades directament, sense la memòria de {@link #getBloqueig}.
	 *
	 * @throws ValidationException si no es pot crear.
	 */
	public void comprovarCreacioUsuari(String codi) {
		String codiNormalitzat = Utils.normalitzarCodiUsuari(codi);
		if (codiNormalitzat == null) {
			return;
		}
		if (codisEnCurs.containsKey(codiNormalitzat)) {
			throw new ValidationException(messageHelper.getMessage("usuari.canvi.codi.bloquejat"));
		}
		String codiNou = calcularCodiNou(codiNormalitzat);
		if (codiNou != null) {
			log.warn("No es crea l'usuari {}: el seu codi s'ha canviat a {}", codiNormalitzat, codiNou);
			throw new ValidationException(messageHelper.getMessage(
					"usuari.codi.canviat",
					new Object[] {codiNormalitzat, codiNou}));
		}
	}

	/** El mateix que {@link #comprovarCreacioUsuari}, sense llançar cap excepció: si es pot crear l'usuari. */
	public boolean isCreacioUsuariPermesa(String codi) {
		String codiNormalitzat = Utils.normalitzarCodiUsuari(codi);
		return codiNormalitzat == null
				|| (!codisEnCurs.containsKey(codiNormalitzat) && calcularCodiNou(codiNormalitzat) == null);
	}

	private String getCodiNouMemoritzat(String codi) {
		Optional<String> memoritzat = codisCanviats.get(codi);
		if (memoritzat != null) {
			return memoritzat.orElse(null);
		}
		long generacio;
		synchronized (codisCanviats) {
			generacio = generacioCodisCanviats;
		}
		String codiNou = calcularCodiNou(codi);
		synchronized (codisCanviats) {
			if (generacio == generacioCodisCanviats) {
				codisCanviats.put(codi, Optional.ofNullable(codiNou));
			}
		}
		return codiNou;
	}

	/**
	 * Codi actual de l'usuari que tenia aquest codi, si el codi s'ha retirat; null si no s'ha retirat (perquè
	 * no s'ha canviat mai o perquè s'ha tornat a assignar). Segueix la cadena de canvis (a -> b, b -> c) fins a
	 * un codi que existeixi.
	 */
	private String calcularCodiNou(String codi) {
		if (usuariRepository.existsById(codi)) {
			return null;
		}
		String codiActual = codi;
		Set<String> visitats = new HashSet<>();
		while (visitats.add(codiActual)) {
			UsuariCanviCodiEntity canvi = usuariCanviCodiRepository.findFirstByCodiAnticAndEstatOrderByDataFiDescIdDesc(
					codiActual,
					UsuariCanviCodiEstatDto.FET);
			if (canvi == null) {
				break;
			}
			codiActual = canvi.getCodiNou();
			if (usuariRepository.existsById(codiActual)) {
				break;
			}
		}
		return codiActual.equals(codi) ? null : codiActual;
	}

	private void comprovarExecucionsMassivesEnCurs(String codiAntic, String codiNou) {
		List<Long> ids = execucioMassivaRepository.findIdsEnCursByUsuariCodi(Arrays.asList(codiAntic, codiNou));
		if (!ids.isEmpty()) {
			throw new UsuariCanviCodiException(
					UsuariCanviCodiException.Motiu.MASSIVA_EN_CURS,
					messageHelper.getMessage(
							"usuari.canvi.codi.massiva.en.curs",
							new Object[] {joinIds(ids)}),
					ids);
		}
	}

	/** Tanca com a ERROR els canvis EN_CURS caducats: el servidor es va aturar mentre es feien. */
	private void tancarCanvisCaducats(Date ara) {
		Collection<UsuariCanviCodiEntity> caducats = usuariCanviCodiRepository.findByEstatAndDataIniciLessThanEqual(
				UsuariCanviCodiEstatDto.EN_CURS,
				getLimitCaducitat(ara));
		for (UsuariCanviCodiEntity canvi: caducats) {
			log.warn("Canvi de codi d'usuari {} -> {} (canvi {}) caducat sense acabar: es tanca com a ERROR",
					canvi.getCodiAntic(), canvi.getCodiNou(), canvi.getId());
			canvi.updateError(ara, "El canvi no va acabar: va caducar al cap de " + (CADUCITAT_MS / 60000) + " minuts");
		}
	}

	public static String joinIds(List<Long> ids) {
		return ids.stream().map(String::valueOf).collect(Collectors.joining(", "));
	}

}
