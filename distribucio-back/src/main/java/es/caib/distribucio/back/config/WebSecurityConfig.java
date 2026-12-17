/**
 *
 */
package es.caib.distribucio.back.config;

import es.caib.distribucio.back.base.config.BaseWebSecurityConfig;
import es.caib.distribucio.back.base.config.MethodSecurityConfig;
import es.caib.distribucio.logic.intf.config.BaseConfig;
import es.caib.distribucio.logic.intf.model.auth.AuthenticationDetails;
import es.caib.distribucio.logic.intf.service.AplicacioService;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.KeycloakPrincipal;
import org.keycloak.representations.AccessToken;
import org.keycloak.representations.IDToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationDetailsSource;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.authority.mapping.SimpleAttributes2GrantedAuthoritiesMapper;
import org.springframework.security.core.authority.mapping.SimpleMappableAttributesRetriever;
import org.springframework.security.oauth2.client.oidc.web.logout.OidcClientInitiatedLogoutSuccessHandler;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.logout.LogoutHandler;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedGrantedAuthoritiesWebAuthenticationDetails;
import org.springframework.security.web.authentication.preauth.j2ee.J2eeBasedPreAuthenticatedWebAuthenticationDetailsSource;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Configuració de Spring Security. Suporta dos modes d'autenticació segons el tipus de
 * desplegament, seleccionats en temps d'execució mitjançant {@link #isJboss()}:
 * <ul>
 *     <li>Desplegat sobre JBoss (dins l'EAR): autenticació delegada al contenidor web
 *     (adaptador Keycloak de JBoss) i llegida via pre-autenticació J2EE.</li>
 *     <li>Standalone (Spring Boot): OAuth2 login (sessió) combinat amb OAuth2 resource
 *     server (Bearer JWT, usat pel SPA React quan es corre amb {@code npm run dev}).</li>
 * </ul>
 *
 * @author Limit Tecnologies
 */
@Slf4j
@Configuration
public class WebSecurityConfig extends BaseWebSecurityConfig {

	public static final String LOGOUT_URL = "/usuari/logout";

	// Només serveix per a detectar els rols J2EE en mode EAR (el contenidor no els pot enumerar,
	// només respondre isUserInRole). No filtra les autoritats: l'usuari té tots els rols de l'IdP
	// (veure filterAllowedGrantedAuthorities).
	@Value("${es.caib.distribucio.security.mappableRoles:" +
			BaseConfig.ROLE_SUPER + "," +
			BaseConfig.ROLE_ADMIN + "," +
			BaseConfig.ROLE_ADMIN_LECTURA + "," +
			BaseConfig.ROLE_REGLA + "," +
			BaseConfig.ROLE_BUSTIA_WS + "," +
			BaseConfig.ROLE_COMANDA + "," +
			BaseConfig.ROLE_USER + "}")
	private String mappableRoles;
	@Value("${" + BaseConfig.PROP_SECURITY_ROLE_HTTP_HEADER + ":X-App-Role}")
	private String selectedRoleHttpHeader;
	@Value("${es.caib.distribucio.security.nameAttributeKey:preferred_username}")
	private String nameAttributeKey;
	@Value("${jboss.home.dir:#{null}}")
	private String jbossHomeDir;

	@Autowired(required = false)
	private ClientRegistrationRepository clientRegistrationRepository;
	// Lazy: la configuració de seguretat s'inicialitza abans que el servei (o el proxy de l'EJB) estigui a punt.
	@Lazy
	@Autowired
	private AplicacioService aplicacioService;

	@Override
	protected void customHttpSecurityConfiguration(HttpSecurity http) throws Exception {
		if (isJboss()) {
			// Sobre JBoss la sessió és la del contenidor (adaptador Keycloak): el logout el fa
			// HttpServletRequest.logout(), com a RIPEA (JBossWebSecurityConfig). Sense això ningú
			// atén LOGOUT_URL i l'enllaç de tancar la sessió (JSP i REACT) respon 404.
			http.logout(lo -> lo.
					addLogoutHandler(getContenidorLogoutHandler()).
					logoutRequestMatcher(new AntPathRequestMatcher(LOGOUT_URL)).
					invalidateHttpSession(true).
					logoutSuccessUrl("/").
					permitAll(false));
			// L'API no la protegeix el contenidor (veure web.xml): sense sessió hi respon Spring, i
			// la pre-autenticació J2EE no defineix cap entry point, així que per defecte seria un 403.
			// DistribucioAuthProvider espera un 401 per tornar a iniciar la sessió amb una sola
			// navegació (una redirecció per petició AJAX faria malbé la galeta d'estat de l'adaptador).
			http.exceptionHandling(eh -> eh.defaultAuthenticationEntryPointFor(
					new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED),
					new AntPathRequestMatcher(BaseConfig.API_PATH + "/**")));
		} else {
			OidcClientInitiatedLogoutSuccessHandler oidcLogoutSuccessHandler = new OidcClientInitiatedLogoutSuccessHandler(
					clientRegistrationRepository);
			oidcLogoutSuccessHandler.setPostLogoutRedirectUri("{baseUrl}/");
			http.logout(lo -> lo.
					addLogoutHandler(getDeleteCookiesLogoutHandler()).
					logoutRequestMatcher(new AntPathRequestMatcher(LOGOUT_URL)).
					invalidateHttpSession(true).
					clearAuthentication(true).
					deleteCookies("OAuth_Token_Request_State", "JSESSIONID").
					logoutSuccessHandler(oidcLogoutSuccessHandler).
					logoutSuccessUrl("/"));
		}
		http.authorizeHttpRequests().
				requestMatchers(publicRequestMatchers()).permitAll();
		// Els usuaris d'un canvi de codi en curs, o amb un codi ja retirat, no poden fer cap petició (veure
		// UsuariCanviCodiFilter).
		http.addFilterBefore(
				usuariCanviCodiFilter(),
				AuthorizationFilter.class);
		// La interfície REACT indica a cada petició amb quin rol està operant l'usuari; el filtre
		// hi restringeix les autoritats perquè les comprovacions per rol responguin "opera amb
		// aquest rol" i no "té aquest rol" (veure RolSeleccionatFilter).
		http.addFilterBefore(
				new RolSeleccionatFilter(selectedRoleHttpHeader),
				AuthorizationFilter.class);
		if (!isJboss()) {
			http.sessionManagement(session -> session
					.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
					.invalidSessionUrl("/"));
		}
		http.servletApi(servletApi -> servletApi.rolePrefix(MethodSecurityConfig.DEFAULT_ROLE_PREFIX));
		super.customHttpSecurityConfiguration(http);
	}

	/**
	 * Matchers públics addicionals als de {@link #internalPublicRequestMatchers()}: recursos
	 * estàtics de la webapp JSP i documentació de l'API.
	 */
	protected RequestMatcher[] publicRequestMatchers() {
		return new RequestMatcher[] {
				new AntPathRequestMatcher("/swagger-resources/**"),
				new AntPathRequestMatcher("/swagger-ui/**"),
				new AntPathRequestMatcher("/public/**"),
				new AntPathRequestMatcher("/api-docs"),
				new AntPathRequestMatcher("/api-docs/**/*"),
				new AntPathRequestMatcher("/css/**/*"),
				new AntPathRequestMatcher("/fonts/**/*"),
				new AntPathRequestMatcher("/img/**/*"),
				new AntPathRequestMatcher("/js/**/*"),
				new AntPathRequestMatcher("/webjars/**/*"),
				// Estàtics de la interfície REACT, públics també al contenidor (veure web.xml)
				new AntPathRequestMatcher(BaseConfig.REACT_APP_PATH + "/assets/**"),
				new AntPathRequestMatcher(BaseConfig.REACT_APP_PATH + "/favicon.png"),
				new AntPathRequestMatcher(BaseConfig.REACT_APP_PATH + "/favicon.svg"),
		};
	}

	/** Filtre del canvi de codis d'usuari. No comprova les rutes públiques, el logout ni la pàgina d'error. */
	private UsuariCanviCodiFilter usuariCanviCodiFilter() {
		List<RequestMatcher> exclusions = new ArrayList<>();
		exclusions.addAll(Arrays.asList(internalPublicRequestMatchers()));
		exclusions.addAll(Arrays.asList(publicRequestMatchers()));
		exclusions.add(new AntPathRequestMatcher(LOGOUT_URL));
		exclusions.add(new AntPathRequestMatcher("/error"));
		return new UsuariCanviCodiFilter(aplicacioService, exclusions);
	}

	private LogoutHandler getContenidorLogoutHandler() {
		return (request, response, authentication) -> {
			try {
				request.logout();
			} catch (ServletException ex) {
				log.error("Error en el logout", ex);
			}
		};
	}

	@Bean
	public LogoutHandler getDeleteCookiesLogoutHandler() {
		return (request, response, authentication) -> {
			try {
				log.info("Logout called");
				Cookie[] cookies = request.getCookies();
				if (cookies != null) {
					for (Cookie cookie : cookies) {
						Cookie deletedCookie = new Cookie(cookie.getName(), "");
						deletedCookie.setPath(cookie.getPath() != null ? cookie.getPath() : "/");
						deletedCookie.setMaxAge(0);
						deletedCookie.setHttpOnly(cookie.isHttpOnly());
						deletedCookie.setSecure(cookie.getSecure());
						response.addCookie(deletedCookie);
					}
				}
				request.logout();
			} catch (ServletException ex) {
				log.error("Error en el logout", ex);
			}
		};
	}

	@Override
	protected boolean isWebContainerAuthActive() {
		return isJboss();
	}
	@Override
	protected boolean isOauth2ResourceServerActive() {
		return !isJboss();
	}
	@Override
	protected boolean isOidcClientActive() {
		return !isJboss();
	}

	private Set<String> getMappableRoles() {
		return Set.of(mappableRoles.split(","));
	}

	/**
	 * No filtra les autoritats: l'usuari conserva tots els rols que té configurats a l'IdP, igual
	 * que en mode EAR, on els rols de realm de Keycloak s'afegeixen sencers (veure
	 * {@link #getPreauthFilterAuthenticationDetailsSource()}). La restricció al rol seleccionat de
	 * la interfície REACT la fa {@link RolSeleccionatFilter} a cada petició.
	 * <p/>
	 * A més, concedeix el rol "tothom" ({@link BaseConfig#ROLE_USER}) a qualsevol usuari
	 * autenticat. No és un rol de Keycloak ni està declarat al web.xml: és el rol base amb què
	 * opera qualsevol usuari de l'aplicació, i la interfície JSP ja l'ofereix al selector sempre
	 * que l'usuari tengui permís de lectura sobre l'entitat actual (veure
	 * {@code RolHelper.getRolsUsuariActual}). Sense això el selector de rols de la interfície REACT
	 * no el pot oferir mai.
	 * <p/>
	 * RIPEA fa el mateix a {@code SpringBootWebSecurityConfig.java:104} (camí Spring Boot) i a
	 * {@code JBossWebSecurityConfig.java:141} (camí JBoss, que aquí es cobreix a
	 * {@link #getPreauthFilterAuthenticationDetailsSource()}).
	 */
	@Override
	protected void filterAllowedGrantedAuthorities(Set<GrantedAuthority> grantedAuthorities) {
		grantedAuthorities.add(new SimpleGrantedAuthority(BaseConfig.ROLE_USER));
	}

	private boolean isJboss() {
		return jbossHomeDir != null;
	}

	@Override
	protected AuthenticationDetailsSource<HttpServletRequest, ?> getPreauthFilterAuthenticationDetailsSource() {
		J2eeBasedPreAuthenticatedWebAuthenticationDetailsSource authenticationDetailsSource = new J2eeBasedPreAuthenticatedWebAuthenticationDetailsSource() {
			@Override
			public PreAuthenticatedGrantedAuthoritiesWebAuthenticationDetails buildDetails(HttpServletRequest context) {
				// El contenidor no coneix el rol "tothom" (no està declarat al web.xml), així que
				// s'afegeix aquí als rols J2EE perquè tot usuari autenticat el tengui també en
				// mode EAR -- veure filterAllowedGrantedAuthorities.
				Collection<String> j2eeUserRoles = new HashSet<>(getUserRoles(context));
				j2eeUserRoles.add(BaseConfig.ROLE_USER);
				logger.debug("Roles from ServletRequest for " + context.getUserPrincipal().getName() + ": " + j2eeUserRoles);
				PreAuthenticatedGrantedAuthoritiesWebAuthenticationDetails result;
				if (context.getUserPrincipal() instanceof KeycloakPrincipal) {
					KeycloakPrincipal<?> keycloakPrincipal = ((KeycloakPrincipal<?>)context.getUserPrincipal());
					Set<String> roles = new HashSet<>(j2eeUserRoles);
					AccessToken.Access realmAccess = keycloakPrincipal.getKeycloakSecurityContext().getToken().getRealmAccess();
					if (realmAccess != null && realmAccess.getRoles() != null) {
						logger.debug("Keycloak token realm roles: " + realmAccess.getRoles());
						realmAccess.getRoles().stream().
								map(r -> MethodSecurityConfig.DEFAULT_ROLE_PREFIX + r).
								forEach(roles::add);
					}
					IDToken idToken = keycloakPrincipal.getKeycloakSecurityContext().getIdToken();
					// Les autoritats es construeixen senceres a posta: la restricció al rol
					// seleccionat es fa per petició a RolSeleccionatFilter, no aquí, perquè
					// aquest detall es calcula un sol cop i deixaria els rols congelats al que
					// hi hagués a la capçalera de la primera petició de la sessió.
					result = new PreauthWebAuthenticationDetails(
							context,
							j2eeUserRoles2GrantedAuthoritiesMapper.getGrantedAuthorities(roles),
							keycloakPrincipal.getKeycloakSecurityContext().getIdTokenString(),
							nameAttributeKey.equals("preferred_username") ?
									idToken.getPreferredUsername() :
									(String)idToken.getOtherClaims().get(nameAttributeKey),
							idToken.getName(),
							idToken.getEmail(),
							(String)idToken.getOtherClaims().get("nif"),
							roles.toArray(new String[0]));
				} else {
					// Veure el comentari del bloc anterior sobre la restricció per rol.
					Collection<? extends GrantedAuthority> grantedAuthorities = j2eeUserRoles2GrantedAuthoritiesMapper.
							getGrantedAuthorities(j2eeUserRoles);
					result = new PreAuthenticatedGrantedAuthoritiesWebAuthenticationDetails(
							context,
							grantedAuthorities);
				}
				log.debug("Created WebAuthenticationDetails for {} with roles {}",
						context.getUserPrincipal().getName(),
						result.getGrantedAuthorities());
				return result;
			}
		};
		SimpleMappableAttributesRetriever mappableAttributesRetriever = new SimpleMappableAttributesRetriever();
		mappableAttributesRetriever.setMappableAttributes(getMappableRoles());
		authenticationDetailsSource.setMappableRolesRetriever(mappableAttributesRetriever);
		SimpleAttributes2GrantedAuthoritiesMapper attributes2GrantedAuthoritiesMapper = new SimpleAttributes2GrantedAuthoritiesMapper();
		attributes2GrantedAuthoritiesMapper.setAttributePrefix(MethodSecurityConfig.DEFAULT_ROLE_PREFIX);
		authenticationDetailsSource.setUserRoles2GrantedAuthoritiesMapper(attributes2GrantedAuthoritiesMapper);
		return authenticationDetailsSource;
	}

	@Getter
	public static class PreauthWebAuthenticationDetails
			extends PreAuthenticatedGrantedAuthoritiesWebAuthenticationDetails
			implements AuthenticationDetails {
		private final String jwtToken;
		private final String preferredUsername;
		private final String name;
		private final String email;
		private final String nif;
		private final String[] originalRoles;
		public PreauthWebAuthenticationDetails(
				HttpServletRequest request,
				Collection<? extends GrantedAuthority> authorities,
				String jwtToken,
				String preferredUsername,
				String name,
				String email,
				String nif,
				String[] originalRoles) {
			super(request, authorities);
			this.jwtToken = jwtToken;
			this.preferredUsername = preferredUsername;
			this.name = name;
			this.email = email;
			this.nif = nif;
			this.originalRoles = originalRoles;
		}
	}
}
