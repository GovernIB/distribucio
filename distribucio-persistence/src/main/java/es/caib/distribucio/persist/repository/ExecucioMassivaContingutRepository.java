package es.caib.distribucio.persist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;

import es.caib.distribucio.logic.intf.dto.ExecucioMassivaContingutEstatDto;
import es.caib.distribucio.persist.entity.ExecucioMassivaContingutEntity;
import es.caib.distribucio.persist.entity.ExecucioMassivaEntity;

@Component
public interface ExecucioMassivaContingutRepository extends JpaRepository<ExecucioMassivaContingutEntity, Long> {

	
	@Query( "from ExecucioMassivaContingutEntity emc " +
			"where emc.elementId in (:continguts) " +
			"and emc.estat in (:estats)")
	public List<ExecucioMassivaContingutEntity> findByContingutsAndEstatIn(
			@Param("continguts") List<Long> continguts,
			@Param("estats") List<ExecucioMassivaContingutEstatDto> estats);
	
	public ExecucioMassivaContingutEntity findByElementIdAndEstatIn(
			Long elementId,
			List<ExecucioMassivaContingutEstatDto> estats);

	@Query( "select emc.elementId from ExecucioMassivaContingutEntity emc " +
			"where emc.estat in (:estats)")
	public List<Long> findElementIdByEstatIn(@Param("estats") List<ExecucioMassivaContingutEstatDto> estats);
	
	@Query( "select emc.elementNom from ExecucioMassivaContingutEntity emc " +
			"where emc.elementId in (:continguts) " +
			"and emc.estat in (:estats)")
	public List<String> findElementNomByContingutsAndEstatIn(
			@Param("continguts") List<Long> continguts,
			@Param("estats") List<ExecucioMassivaContingutEstatDto> estats);
	
	public List<ExecucioMassivaContingutEntity> findByExecucioMassivaOrderByOrdreAsc(ExecucioMassivaEntity execucioMassiva);

    @Modifying
    @Query(value = "update dis_execucio_massiva_cont " +
            "SET CREATEDBY_CODI = CASE WHEN CREATEDBY_CODI = :codiAntic THEN :codiNou ELSE CREATEDBY_CODI END, " +
            "    LASTMODIFIEDBY_CODI = CASE WHEN LASTMODIFIEDBY_CODI = :codiAntic THEN :codiNou ELSE LASTMODIFIEDBY_CODI END " +
            "WHERE CREATEDBY_CODI = :codiAntic OR LASTMODIFIEDBY_CODI = :codiAntic",
            nativeQuery = true)
    int updateUsuariAuditoria(
            @Param("codiAntic") String codiAntic,
            @Param("codiNou") String codiNou);
}
