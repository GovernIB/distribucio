/**
 * 
 */
package es.caib.distribucio.persist.repository;

import java.util.List;

import javax.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import es.caib.distribucio.persist.entity.UsuariEntity;

/**
 * Definició dels mètodes necessaris per a gestionar una entitat de base
 * de dades del tipus usuari.
 * 
 * @author Limit Tecnologies <limit@limit.es>
 */
public interface UsuariRepository extends JpaRepository<UsuariEntity, String> {

	public UsuariEntity findByCodi(String codi);

	public UsuariEntity findByNif(String nif);

	/**
	 * Consulta l'usuari i en bloqueja la fila fins al final de la transacció. Ho fa servir el canvi de codi
	 * d'usuari perquè dos canvis del mateix usuari no puguin començar alhora.
	 */
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select u from UsuariEntity u where u.codi = :codi")
	public UsuariEntity findByCodiPerActualitzar(@Param("codi") String codi);

	@Query(   "select "
			+ "    u "
			+ "from "
			+ "    UsuariEntity u "
			+ "where "
			+ "    lower(u.nom) like concat('%', lower(?1), '%') "
			+ "order by "
			+ "    u.nom desc")
	public List<UsuariEntity> findByText(String text);
	
	@Query(   "select "
			+ "    u "
			+ "from "
			+ "    UsuariEntity u "
			+ "where "
			+ "    lower(u.nom) like concat('%', lower(?1), '%') "
			+ "or  lower(u.codi) like concat('%', lower(?1), '%') "
			+ "order by "
			+ "    u.nom asc")
	public List<UsuariEntity> findByCodiAndNom(String filtre);

}
