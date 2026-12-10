package es.caib.distribucio.persist.repository;

import es.caib.distribucio.persist.entity.LimitCanviEstatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface LimitCanviEstatRepository extends JpaRepository<LimitCanviEstatEntity, Long> {
    Optional<LimitCanviEstatEntity> findByUsuariCodi(String usuariCodi);

    @Modifying
    @Query(value = "update DIS_LIMIT_CANVI_ESTAT " +
            "set usuari_codi = :codiNou where usuari_codi = :codiAntic",
            nativeQuery = true)
    int updateUsuariCodi(
            @Param("codiAntic") String codiAntic,
            @Param("codiNou") String codiNou);

    @Modifying
    @Query(value = "delete from DIS_LIMIT_CANVI_ESTAT f " +
            "where f.usuari_codi = :codiAntic " +
            "and exists (select 1 from DIS_LIMIT_CANVI_ESTAT n where n.usuari_codi = :codiNou)",
            nativeQuery = true)
    int deleteDuplicatsUsuariCodi(
            @Param("codiAntic") String codiAntic,
            @Param("codiNou") String codiNou);
}
