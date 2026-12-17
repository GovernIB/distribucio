/**
 * 
 */
package es.caib.distribucio.ejb;

import es.caib.distribucio.logic.intf.config.BaseConfig;
import es.caib.distribucio.logic.intf.dto.BustiaDto;
import es.caib.distribucio.logic.intf.dto.ExcepcioLogDto;
import es.caib.distribucio.logic.intf.dto.PaginaDto;
import es.caib.distribucio.logic.intf.dto.PaginacioParamsDto;
import es.caib.distribucio.logic.intf.dto.UsuariCodiBloqueigDto;
import es.caib.distribucio.logic.intf.dto.UsuariDto;
import org.springframework.security.core.Authentication;

import javax.annotation.security.PermitAll;
import javax.annotation.security.RolesAllowed;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import java.util.List;
import java.util.Properties;

/**
 * Implementació de AplicacioService com a EJB que empra una clase
 * delegada per accedir a la funcionalitat del servei.
 * 
 * @author Limit Tecnologies <limit@limit.es>
 */
@Stateless
public class AplicacioService extends AbstractService<es.caib.distribucio.logic.intf.service.AplicacioService> implements es.caib.distribucio.logic.intf.service.AplicacioService {

	@Override
	@RolesAllowed("**")
	public String getVersioActual() {
		return getDelegateService().getVersioActual();
	}

	@Override
	@RolesAllowed("**")
	public String getVersioData() {
		return getDelegateService().getVersioData();
	}

	@Override
	@RolesAllowed("**")
	public void processarAutenticacioUsuari() {
		getDelegateService().processarAutenticacioUsuari();
	}

	@Override
	@RolesAllowed("**")
	public UsuariDto getUsuariActual() {
		return getDelegateService().getUsuariActual();
	}

	@Override
	@RolesAllowed("**")
	public UsuariDto updateUsuariActual(UsuariDto usuari, Long entitatId) {
		return getDelegateService().updateUsuariActual(usuari, entitatId);
	}

	@Override
	@RolesAllowed("**")
	public UsuariDto findUsuariAmbCodi(String codi) {
		return getDelegateService().findUsuariAmbCodi(codi);
	}

	@Override
	@RolesAllowed("**")
	public List<UsuariDto> findUsuariAmbText(String text) {
		return getDelegateService().findUsuariAmbText(text);
	}

	@Override
	@RolesAllowed("**")
	public List<UsuariDto> findUsuariAmbCodiAndNom(String text) {
		return getDelegateService().findUsuariAmbCodiAndNom(text);
	}

	@Override
	@PermitAll
	public void excepcioSave(String uri, Throwable exception, String origen) {
		getDelegateService().excepcioSave(uri, exception, origen);
	}

	@Override
	@RolesAllowed(BaseConfig.ROLE_SUPER)
	public ExcepcioLogDto excepcioFindOne(Long id) {
		return getDelegateService().excepcioFindOne(id);
	}

	@Override
	@RolesAllowed(BaseConfig.ROLE_SUPER)
	public PaginaDto<ExcepcioLogDto> excepcioFindPage(PaginacioParamsDto paginacioParams) {
		return getDelegateService().excepcioFindPage(paginacioParams);
	}

	@Override
	public List<String> permisosFindRolsDistinctAll() {
		return getDelegateService().permisosFindRolsDistinctAll();
	}

	@RolesAllowed("**")
	public boolean isPluginArxiuActiu() {
		return getDelegateService().isPluginArxiuActiu();
	}

	@Override
	@RolesAllowed("**")
	public String propertyBaseUrl() {
		return getDelegateService().propertyBaseUrl();
	}

	@Override
	@RolesAllowed("**")
	public Properties propertyFindByPrefix(String prefix) {
		return getDelegateService().propertyFindByPrefix(prefix);
	}

	@Override
	@RolesAllowed("**")
	public String propertyPluginPassarelaFirmaIgnorarModalIds() {
		return getDelegateService().propertyPluginPassarelaFirmaIgnorarModalIds();
	}

	@Override
	@RolesAllowed("**")
	public String propertyFindByNom(String nom) {
		return getDelegateService().propertyFindByNom(nom);
	}

	@Override
	@RolesAllowed("**")
	public BustiaDto getBustiaPerDefecte(UsuariDto usuari, Long entitatId) {
		return getDelegateService().getBustiaPerDefecte(usuari, entitatId);
	}

	@Override
	@RolesAllowed("**")
	public void setRolUsuariActual(String rolActual) {
		getDelegateService().setRolUsuariActual(rolActual);
	}

	@Override
	@RolesAllowed("**")
	public UsuariDto updateUsuari(String codi) {
		return getDelegateService().updateUsuari(codi);
	}
	
	// Sense transacció de l'EJB: el canvi de codi obre la seva (UsuariCodiHelper, REQUIRES_NEW amb timeout de 1200 s).
	// Amb la per defecte del contenidor (uns 300 s), una línia lenta la faria caducar mentre està suspesa: el canvi es
	// confirmaria però l'EJB no podria tancar la seva i la JSP mostraria un error (veure UsuariResourceServiceEjb).
	@TransactionAttribute(TransactionAttributeType.NOT_SUPPORTED)
	@Override
	@RolesAllowed(BaseConfig.ROLE_SUPER)
	public Long updateUsuariCodi(String codiAntic, String codiNou) {
		return getDelegateService().updateUsuariCodi(codiAntic, codiNou);
	}

	// Es crida a cada petició de la interfície (UsuariCanviCodiFilter) i normalment es resol en memòria: amb
	// SUPPORTS no s'obre una transacció per a cadascuna.
	@TransactionAttribute(TransactionAttributeType.SUPPORTS)
	@Override
	@RolesAllowed("**")
	public UsuariCodiBloqueigDto getBloqueigCodiUsuariActual() {
		return getDelegateService().getBloqueigCodiUsuariActual();
	}

	@Override
	@RolesAllowed("**")
	public List<String> getRolsUsuariActual() {
		return getDelegateService().getRolsUsuariActual();
	}

	@Override
	@RolesAllowed("**")
	public Authentication getAuthentication() {
		return getDelegateService().getAuthentication();
	}

}
