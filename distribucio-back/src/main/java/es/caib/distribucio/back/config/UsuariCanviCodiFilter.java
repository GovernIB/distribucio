package es.caib.distribucio.back.config;

import java.io.IOException;
import java.util.List;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import es.caib.distribucio.logic.intf.config.BaseConfig;
import es.caib.distribucio.logic.intf.dto.UsuariCodiBloqueigDto;
import es.caib.distribucio.logic.intf.service.AplicacioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Deixa fora de l'aplicació els usuaris afectats per l'eina de canvi de codis d'usuari (veure
 * {@code UsuariCanviCodiHelper}). És l'únic punt de comprovació per a les dues interfícies: les peticions de la
 * JSP i les de l'API de la interfície REACT, que no passen per {@code SessioInterceptor}.
 * <ul>
 *     <li><b>Canvi de codi en curs</b> (com a codi antic o com a nou): s'invalida la sessió de DISTRIBUCIO (no
 *     la de Keycloak, que és de totes les aplicacions), perquè quan acabi l'usuari torni a entrar amb les dades
 *     que toquin, i se'l du a {@link #URL_CANVI_EN_CURS}.</li>
 *     <li><b>Codi retirat</b> (el canvi ja s'ha fet): se'l du a {@link #URL_CODI_CANVIAT}, que li indica el codi
 *     nou. La sessió es conserva: la pàgina en treu el codi nou, i el botó de tancar la sessió l'ha de trobar
 *     viva per poder tancar també la de Keycloak i deixar entrar amb el codi nou.</li>
 * </ul>
 * A les peticions de l'API no se les redirigeix: es respon un 403 amb un codi que la interfície REACT reconeix
 * per anar a la pàgina corresponent ({@code DistribucioAuthProvider}).
 * <p/>
 * La comprovació es fa a cada petició, també amb una sessió ja oberta, i normalment es resol en memòria. Les
 * rutes públiques, el logout i les pàgines d'error no es comproven.
 *
 * @author Límit Tecnologies
 */
@Slf4j
@RequiredArgsConstructor
public class UsuariCanviCodiFilter extends OncePerRequestFilter {

	/** Pàgina pública per a l'usuari a qui s'està canviant el codi. */
	public static final String URL_CANVI_EN_CURS = "/public/usuariCanviCodi";
	/** Pàgina pública per a l'usuari que entra amb un codi retirat. */
	public static final String URL_CODI_CANVIAT = "/public/usuariCodiCanviat";
	/** Atribut de sessió amb el codi nou de l'usuari, per a la pàgina {@link #URL_CODI_CANVIAT}. */
	public static final String SESSION_ATTRIBUTE_CODI_NOU = "UsuariCanviCodiFilter.codiNou";
	/** Codi del 403 de l'API mentre es canvia el codi de l'usuari. */
	public static final String CODI_ERROR_CANVI_EN_CURS = "USUARI_CANVI_CODI";
	/** Codi del 403 de l'API quan el codi de l'usuari ja s'ha canviat. */
	public static final String CODI_ERROR_CODI_CANVIAT = "USUARI_CODI_CANVIAT";

	private static final RequestMatcher API_MATCHER = new AntPathRequestMatcher(BaseConfig.API_PATH + "/**");

	private final AplicacioService aplicacioService;
	/** Rutes que no es comproven: les públiques, el logout i la d'error. */
	private final List<RequestMatcher> exclusions;

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {
		return exclusions.stream().anyMatch(matcher -> matcher.matches(request));
	}

	@Override
	protected void doFilterInternal(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain filterChain) throws ServletException, IOException {
		UsuariCodiBloqueigDto bloqueig = getBloqueig();
		if (bloqueig == null) {
			filterChain.doFilter(request, response);
			return;
		}
		HttpSession sessio = request.getSession(false);
		String url;
		String codiError;
		if (bloqueig.isCanviEnCurs()) {
			if (sessio != null) {
				sessio.invalidate();
			}
			url = URL_CANVI_EN_CURS;
			codiError = CODI_ERROR_CANVI_EN_CURS;
		} else {
			if (sessio != null) {
				sessio.setAttribute(SESSION_ATTRIBUTE_CODI_NOU, bloqueig.getCodiNou());
			}
			url = URL_CODI_CANVIAT;
			codiError = CODI_ERROR_CODI_CANVIAT;
		}
		if (API_MATCHER.matches(request)) {
			response.setStatus(HttpStatus.FORBIDDEN.value());
			response.setContentType(MediaType.APPLICATION_JSON_VALUE);
			response.setCharacterEncoding("UTF-8");
			response.getWriter().write("{\"code\":\"" + codiError + "\"}");
		} else {
			response.sendRedirect(request.getContextPath() + url);
		}
	}

	/** Bloqueig de l'usuari autenticat, o null si no n'hi ha (o si la petició no està autenticada). */
	private UsuariCodiBloqueigDto getBloqueig() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
			return null;
		}
		try {
			return aplicacioService.getBloqueigCodiUsuariActual();
		} catch (Exception ex) {
			// Que no es pugui comprovar no ha d'aturar l'aplicació a tothom: l'usuari continua, i les comprovacions
			// de la capa de negoci impedeixen igualment que es torni a crear un usuari amb un codi retirat.
			log.error("No s'ha pogut comprovar si l'usuari " + auth.getName() + " té un canvi de codi en curs", ex);
			return null;
		}
	}

}
