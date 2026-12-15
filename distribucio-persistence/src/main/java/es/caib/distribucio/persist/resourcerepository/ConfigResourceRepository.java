package es.caib.distribucio.persist.resourcerepository;

import es.caib.distribucio.persist.base.repository.BaseRepository;
import es.caib.distribucio.persist.resourceentity.ConfigResourceEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ConfigResourceRepository extends BaseRepository<ConfigResourceEntity, String> {
    @Query("SELECT COUNT(e)" +
            " FROM ConfigResourceEntity e" +
            " WHERE e.key LIKE :key" +
            " AND e.entitatCodi IS NOT NULL" +
            " AND e.value IS NOT NULL")
    Integer countByKey(@Param("key") String key);
}