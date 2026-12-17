package es.caib.distribucio.persist.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import es.caib.distribucio.logic.intf.config.BaseConfig;
import es.caib.distribucio.logic.intf.dto.UsuariCanviCodiEstatDto;
import lombok.Getter;

/**
 * Historial dels canvis de codi d'usuari: una fila per canvi, també els que no s'han pogut fer.
 * <p/>
 * A més de deixar-ne constància, la taula fa dues funcions (veure {@code UsuariCanviCodiHelper}):
 * <ul>
 *     <li>Les files {@link UsuariCanviCodiEstatDto#EN_CURS} no caducades són el bloqueig dels dos codis a la
 *     base de dades: la cua d'execucions massives ajorna les dels dos usuaris i no es pot començar cap altre
 *     canvi amb cap dels dos.</li>
 *     <li>Les files {@link UsuariCanviCodiEstatDto#FET} diuen quins codis s'han retirat: un codi antic sense
 *     usuari a {@code dis_usuari} no es torna a crear (ni en iniciar sessió ni en refrescar les dades de
 *     l'usuari) i a qui hi intenta entrar se li indica el codi nou.</li>
 * </ul>
 * No té claus foranes cap a {@code dis_usuari}: l'usuari antic s'esborra en acabar el canvi.
 *
 * @author Límit Tecnologies
 */
@Getter
@Entity
@Table(name = BaseConfig.DB_PREFIX + "usuari_canvi_codi")
@EntityListeners(AuditingEntityListener.class)
public class UsuariCanviCodiEntity extends DistribucioAuditable<Long> {

	public static final int ERROR_MISSATGE_MAX = 4000;

	@Column(name = "codi_antic", length = 64, nullable = false)
	private String codiAntic;

	@Column(name = "codi_nou", length = 64, nullable = false)
	private String codiNou;

	@Column(name = "estat", length = 16, nullable = false)
	@Enumerated(EnumType.STRING)
	private UsuariCanviCodiEstatDto estat;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "data_inici", nullable = false)
	private Date dataInici;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "data_fi")
	private Date dataFi;

	@Column(name = "registres_modificats")
	private Long registresModificats;

	@Column(name = "error_missatge", length = ERROR_MISSATGE_MAX)
	private String errorMissatge;

	/** Un canvi que comença ara: queda {@link UsuariCanviCodiEstatDto#EN_CURS}. */
	public static UsuariCanviCodiEntity enCurs(String codiAntic, String codiNou, Date dataInici) {
		UsuariCanviCodiEntity canvi = new UsuariCanviCodiEntity();
		canvi.codiAntic = codiAntic;
		canvi.codiNou = codiNou;
		canvi.estat = UsuariCanviCodiEstatDto.EN_CURS;
		canvi.dataInici = dataInici;
		return canvi;
	}

	public void updateFet(Date dataFi, long registresModificats) {
		this.estat = UsuariCanviCodiEstatDto.FET;
		this.dataFi = dataFi;
		this.registresModificats = registresModificats;
	}

	public void updateError(Date dataFi, String errorMissatge) {
		this.estat = UsuariCanviCodiEstatDto.ERROR;
		this.dataFi = dataFi;
		this.errorMissatge = errorMissatge != null && errorMissatge.length() > ERROR_MISSATGE_MAX
				? errorMissatge.substring(0, ERROR_MISSATGE_MAX)
				: errorMissatge;
	}

}
