package es.caib.distribucio.persist.repository;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import es.caib.distribucio.logic.intf.dto.UsuariCanviCodiEstatDto;
import es.caib.distribucio.persist.entity.UsuariCanviCodiEntity;

/**
 * Historial dels canvis de codi d'usuari (veure {@link UsuariCanviCodiEntity}).
 *
 * @author Límit Tecnologies
 */
public interface UsuariCanviCodiRepository extends JpaRepository<UsuariCanviCodiEntity, Long> {

	/** Canvis en curs i no caducats en què hi ha algun dels codis, com a antic o com a nou. */
	@Query("select count(c) " +
			"from 	UsuariCanviCodiEntity c " +
			"where 	c.estat = es.caib.distribucio.logic.intf.dto.UsuariCanviCodiEstatDto.EN_CURS " +
			"	and c.dataInici > :limitCaducitat " +
			"	and (c.codiAntic in (:codis) or c.codiNou in (:codis))")
	long countEnCurs(
			@Param("codis") Collection<String> codis,
			@Param("limitCaducitat") Date limitCaducitat);

	/** El mateix que {@link #countEnCurs}, sense comptar-hi el canvi indicat. */
	@Query("select count(c) " +
			"from 	UsuariCanviCodiEntity c " +
			"where 	c.id <> :id " +
			"	and c.estat = es.caib.distribucio.logic.intf.dto.UsuariCanviCodiEstatDto.EN_CURS " +
			"	and c.dataInici > :limitCaducitat " +
			"	and (c.codiAntic in (:codis) or c.codiNou in (:codis))")
	long countAltresEnCurs(
			@Param("id") Long id,
			@Param("codis") Collection<String> codis,
			@Param("limitCaducitat") Date limitCaducitat);

	/** Canvis amb l'estat indicat començats abans de la data (per tancar els en curs caducats). */
	List<UsuariCanviCodiEntity> findByEstatAndDataIniciLessThanEqual(
			UsuariCanviCodiEstatDto estat,
			Date dataInici);

	/** Darrer canvi amb el codi com a antic i l'estat indicat. */
	UsuariCanviCodiEntity findFirstByCodiAnticAndEstatOrderByDataFiDescIdDesc(
			String codiAntic,
			UsuariCanviCodiEstatDto estat);

	/**
	 * Auditoria de l'historial, com a la resta de taules. Els codis CODI_ANTIC i CODI_NOU no es toquen
	 * mai: són la dada que es vol conservar.
	 */
	@Modifying
	@Query(value = "update dis_usuari_canvi_codi " +
			"SET CREATEDBY_CODI = CASE WHEN CREATEDBY_CODI = :codiAntic THEN :codiNou ELSE CREATEDBY_CODI END, " +
			"    LASTMODIFIEDBY_CODI = CASE WHEN LASTMODIFIEDBY_CODI = :codiAntic THEN :codiNou ELSE LASTMODIFIEDBY_CODI END " +
			"WHERE CREATEDBY_CODI = :codiAntic OR LASTMODIFIEDBY_CODI = :codiAntic",
			nativeQuery = true)
	int updateUsuariAuditoria(
			@Param("codiAntic") String codiAntic,
			@Param("codiNou") String codiNou);

}
