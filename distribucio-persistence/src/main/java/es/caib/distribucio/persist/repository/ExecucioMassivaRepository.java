package es.caib.distribucio.persist.repository;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import es.caib.distribucio.logic.intf.dto.ExecucioMassivaTipusDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;

import es.caib.distribucio.persist.entity.ExecucioMassivaEntity;
import es.caib.distribucio.persist.entity.UsuariEntity;

@Component
public interface ExecucioMassivaRepository extends JpaRepository<ExecucioMassivaEntity, Long> {

    @Query("select e " +
        "from 	ExecucioMassivaEntity e " +
        "where 	e.entitat.id = :entitatId " +
        "	and (:isNullUsuari = true or e.usuari.codi = :usuariCodi) " +
        "	and (:isNullTipus  = true or e.tipus = :tipus) " +
        "	order by e.createdDate desc")
    Page<ExecucioMassivaEntity> findExecucionsFiltrades(
        @Param("entitatId") Long entitatId,
        @Param("isNullUsuari") boolean isNullUsuari,
        @Param("usuariCodi") String usuariCodi,
        @Param("isNullTipus") boolean isNullTipus,
        @Param("tipus") ExecucioMassivaTipusDto tipus,
        Pageable pageable);

	/**
	 * Execucions amb continguts pendents que la tasca periòdica pot agafar. Les d'un usuari amb un canvi de
	 * codi en curs (com a codi antic o com a nou, i començat després de {@code limitCanviCodi}) s'ajornen fins
	 * que el canvi acaba: el canvi els passa al codi nou i després s'executen en nom de l'usuari nou.
	 */
	@Query("select e " +
			"from 	ExecucioMassivaEntity e " +
			"where 	e.dataCreacio <= :ara " +
			"	and e.dataFi is null " +
			"	and e.entitat.id = :entitatId " +
			"   and exists (select 1 from e.continguts c where c.estat = es.caib.distribucio.logic.intf.dto.ExecucioMassivaContingutEstatDto.PENDENT) " +
			"	and not exists (select 1 from UsuariCanviCodiEntity cc " +
			"		where cc.estat = es.caib.distribucio.logic.intf.dto.UsuariCanviCodiEstatDto.EN_CURS " +
			"			and cc.dataInici > :limitCanviCodi " +
			"			and (cc.codiAntic = e.usuari.codi or cc.codiNou = e.usuari.codi)) " +
			"	order by e.id asc")
	List<ExecucioMassivaEntity> findMassivesAmbPendentsByEntitatPerProcessar(
			@Param("ara") Date ara,
			@Param("entitatId") Long entitatId,
			@Param("limitCanviCodi") Date limitCanviCodi);

	/**
	 * Execucions en curs (començades per la tasca periòdica i no acabades) d'algun dels usuaris. Les fa servir
	 * el canvi de codi d'usuari, que no es pot fer mentre en corre alguna: la tasca té l'execució carregada en
	 * memòria amb el codi antic i, en desar-la, el tornaria a escriure quan l'usuari antic ja no existeix.
	 */
	@Query("select e.id " +
			"from 	ExecucioMassivaEntity e " +
			"where 	e.dataFi is null " +
			"	and e.estat = es.caib.distribucio.logic.intf.dto.ExecucioMassivaEstatDto.PROCESSANT " +
			"	and e.usuari.codi in (:usuarisCodi) " +
			"	order by e.id asc")
	List<Long> findIdsEnCursByUsuariCodi(
			@Param("usuarisCodi") Collection<String> usuarisCodi);

    @Query("select e " +
        "from ExecucioMassivaEntity e " +
        "where e.dataFi < :dataLimit " +
        "	and e.nomDocument is not null")
	List<ExecucioMassivaEntity> findZipByDataLimit(
			@Param("dataLimit") Date dataLimit);

    @Query("select COUNT(e) " +
        "from ExecucioMassivaEntity e " +
        "where e.dataCreacio >= :data " +
        "   and e.tipus = 'DESCARREGAR'" +
        "   and e.usuari.codi = :user")
	Integer countNombreAccionsMassives(
            @Param("user") String user,
			@Param("data") Date data);

    @Modifying
    @Query(value = "update dis_execucio_massiva " +
            "set usuari_codi = :codiNou where usuari_codi = :codiAntic",
            nativeQuery = true)
    int updateUsuariCodi(
            @Param("codiAntic") String codiAntic,
            @Param("codiNou") String codiNou);

    @Modifying
    @Query(value = "update dis_execucio_massiva " +
            "SET CREATEDBY_CODI = CASE WHEN CREATEDBY_CODI = :codiAntic THEN :codiNou ELSE CREATEDBY_CODI END, " +
            "    LASTMODIFIEDBY_CODI = CASE WHEN LASTMODIFIEDBY_CODI = :codiAntic THEN :codiNou ELSE LASTMODIFIEDBY_CODI END " +
            "WHERE CREATEDBY_CODI = :codiAntic OR LASTMODIFIEDBY_CODI = :codiAntic",
            nativeQuery = true)
    int updateUsuariAuditoria(
            @Param("codiAntic") String codiAntic,
            @Param("codiNou") String codiNou);
}
