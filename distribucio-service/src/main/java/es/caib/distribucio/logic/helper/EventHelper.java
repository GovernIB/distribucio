package es.caib.distribucio.logic.helper;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.time.DateUtils;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import es.caib.distribucio.logic.intf.config.BaseConfig;
import es.caib.distribucio.logic.intf.model.sse.AvisSseDto;
import es.caib.distribucio.logic.intf.model.sse.AvisosActiusEvent;
import es.caib.distribucio.logic.intf.model.sse.UsuarisBloquejatsEvent;
import es.caib.distribucio.persist.entity.AvisEntity;
import es.caib.distribucio.persist.repository.AvisRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Lògica dels esdeveniments que s'envien als clients per SSE.
 *
 * @author Límit Tecnologies
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class EventHelper {

	/** Cua on es publica que els avisos han canviat. */
	public static final String DESTINACIO_AVISOS = "avisos";
	/** Cua on es publica que uns usuaris han quedat bloquejats per un canvi de codi en curs. */
	public static final String DESTINACIO_USUARIS_BLOQUEJATS = "usuarisBloquejats";

	private final JmsTemplate jmsTemplate;
	private final AvisRepository avisRepository;

	/**
	 * Publica que els avisos actius han canviat.
	 * <p/>
	 * El missatge viatja buit: qui el rep torna a consultar els avisos de cada connexió oberta,
	 * perquè el resultat depèn del rol i de l'entitat de cadascuna. Per això l'enviament es
	 * difereix al commit de la transacció: si es publicàs amb la transacció encara oberta, la
	 * consulta del consumidor podria llegir l'estat anterior al canvi.
	 */
	public void notifyAvisosActius() {
		TransactionAfterCommitUtils.run(() -> {
			try {
				log.debug("Notificant als clients que els avisos actius han canviat");
				jmsTemplate.convertAndSend(DESTINACIO_AVISOS, new AvisosActiusEvent(null));
			} catch (Exception ex) {
				// Que no es pugui notificar no pot fer fallar l'operació que ha canviat l'avís:
				// com a molt els clients connectats no el veuran fins que recarreguin la pàgina.
				log.error("Error notificant als clients que els avisos actius han canviat", ex);
			}
		});
	}

	/**
	 * Publica que els usuaris indicats han quedat bloquejats per un canvi de codi en curs, perquè se'ls tanquin
	 * les connexions SSE obertes (veure {@link UsuarisBloquejatsEvent}).
	 * <p/>
	 * S'envia tot d'una, sense esperar cap commit: es crida amb el bloqueig ja confirmat a la base de dades (en una
	 * transacció pròpia que ja ha acabat). No es fa servir {@link TransactionAfterCommitUtils}: l'acció REACT del
	 * canvi de codis s'executa amb {@code Propagation.NOT_SUPPORTED}, que obre una transacció buida amb
	 * sincronització, i el missatge no sortiria fins que acabàs el canvi. Si no es pot enviar no passa res greu: el
	 * navegador no se n'adonarà fins a la propera crida.
	 */
	public void notifyUsuarisBloquejats(Collection<String> usuarisCodi) {
		try {
			log.debug("Notificant que els usuaris {} han quedat bloquejats per un canvi de codi", usuarisCodi);
			jmsTemplate.convertAndSend(
					DESTINACIO_USUARIS_BLOQUEJATS,
					new UsuarisBloquejatsEvent(new ArrayList<>(usuarisCodi)));
		} catch (Exception ex) {
			log.error("Error notificant que els usuaris " + usuarisCodi + " han quedat bloquejats per un canvi de codi", ex);
		}
	}

	/**
	 * Avisos actius que ha de veure un usuari que opera amb el rol i l'entitat indicats.
	 * <p/>
	 * Mateix criteri que {@code AvisHelper.findAvisos} de la interfície JSP: amb el rol de
	 * superusuari, tots els avisos actius; amb qualsevol altre rol, els globals (sense entitat) i
	 * els de l'entitat de treball.
	 */
	@Transactional(readOnly = true)
	public AvisosActiusEvent getAvisosActius(String rol, Long entitatId) {
		List<AvisEntity> actius = avisRepository.findActive(DateUtils.truncate(new Date(), Calendar.DATE));
		boolean superusuari = BaseConfig.ROLE_SUPER.equals(rol);
		List<AvisSseDto> avisos = actius.stream().
				filter(avis -> superusuari
						|| avis.getEntitatId() == null
						|| avis.getEntitatId().equals(entitatId)).
				map(this::toAvisSseDto).
				collect(Collectors.toList());
		return new AvisosActiusEvent(avisos);
	}

	private AvisSseDto toAvisSseDto(AvisEntity avis) {
		return new AvisSseDto(
				avis.getId(),
				avis.getAssumpte(),
				avis.getMissatge(),
				avis.getAvisNivell(),
				avis.getDataInici(),
				avis.getDataFinal());
	}

}
