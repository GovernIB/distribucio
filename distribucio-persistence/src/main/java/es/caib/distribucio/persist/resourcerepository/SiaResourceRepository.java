package es.caib.distribucio.persist.resourcerepository;

import es.caib.distribucio.logic.intf.dto.ProcedimentEstatEnumDto;
import es.caib.distribucio.logic.intf.dto.RegistreClassificarTipusEnum;
import es.caib.distribucio.persist.base.repository.BaseRepository;
import es.caib.distribucio.persist.resourceentity.SiaResourceEntity;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

/**
 * Repositori per a la gestió d'entitats de tipus {@link SiaResourceEntity}.
 *
 * @author Límit Tecnologies
 */
public interface SiaResourceRepository extends BaseRepository<SiaResourceEntity, Long> {

    Optional<SiaResourceEntity> findByEntitatIdAndCodi(Long entitatId, String codi);
    Optional<SiaResourceEntity> findByEntitatIdAndCodiSia(Long entitatId, String codiSia);

    List<SiaResourceEntity> findAllByEntitatIdAndEstatAndTipus(
            Long entitatId,
            ProcedimentEstatEnumDto estat,
            RegistreClassificarTipusEnum tipus);

    @Modifying
    @Query(value = "update dis_sia " +
            "SET CREATEDBY_CODI = CASE WHEN CREATEDBY_CODI = :codiAntic THEN :codiNou ELSE CREATEDBY_CODI END, " +
            "    LASTMODIFIEDBY_CODI = CASE WHEN LASTMODIFIEDBY_CODI = :codiAntic THEN :codiNou ELSE LASTMODIFIEDBY_CODI END " +
            "WHERE CREATEDBY_CODI = :codiAntic OR LASTMODIFIEDBY_CODI = :codiAntic",
            nativeQuery = true)
    int updateUsuariAuditoria(
            @Param("codiAntic") String codiAntic,
            @Param("codiNou") String codiNou);
}
