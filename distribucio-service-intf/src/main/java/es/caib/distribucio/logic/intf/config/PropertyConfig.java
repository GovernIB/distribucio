/**
 * 
 */
package es.caib.distribucio.logic.intf.config;

/**
 * Configuració de les propietats de l'aplicació.
 * 
 * @author Limit Tecnologies
 */
public class PropertyConfig {

	private static final String PROPERTY_PREFIX = "es.caib.distribucio.";

	public static final String APP_NAME = PROPERTY_PREFIX + "app.name";
	public static final String APP_URL = PROPERTY_PREFIX + "app.url";

	public static final String MAIL_FROM = PROPERTY_PREFIX + "mail.from";
	public static final String FILES_PATH = PROPERTY_PREFIX + "files.path";
	public static final String DEFAULT_AUDITOR = PROPERTY_PREFIX + "default.auditor";

	public static final String PERSISTENCE_CONTAINER_TRANSACTIONS_DISABLED = PROPERTY_PREFIX + "persist.container-transactions-disabled";
	public static final String PERSISTENCE_TRANSACTION_MANAGER_ENABLED = PROPERTY_PREFIX + "persist.transaction-manager.enabled";

    public static final String DADESEXT_PLUGIN_DIR3_REST_URL = PROPERTY_PREFIX + "plugin.dadesext.dir3.rest.url";

	/**
	 * Interfície ({@link es.caib.distribucio.logic.intf.dto.InterficieUsuariEnumDto}) amb la que
	 * s'entra a l'aplicació quan l'usuari no n'ha triat cap al seu perfil.
	 */
	public static final String INTERFACE_DEFECTE = PROPERTY_PREFIX + "interface.defecte";

    public static final String LOG_PATH = PROPERTY_PREFIX + "plugin.comanda.logs.path";
}
