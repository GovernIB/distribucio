package es.caib.distribucio.back.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import es.caib.distribucio.back.config.UsuariCanviCodiFilter;
import es.caib.distribucio.back.config.WebSecurityConfig;

/**
 * Pàgines informatives per als usuaris que {@link UsuariCanviCodiFilter} deixa fora de l'aplicació. Són
 * públiques i sense decorar: no depenen de cap dada de sessió de l'aplicació, que en el cas del canvi en curs ja
 * s'ha invalidat.
 *
 * @author Límit Tecnologies
 */
@Controller
public class UsuariCanviCodiController {

	/** S'està canviant el codi de l'usuari: ho ha de tornar a provar quan hagi acabat. */
	@RequestMapping(value = UsuariCanviCodiFilter.URL_CANVI_EN_CURS, method = RequestMethod.GET)
	public String canviEnCurs() {
		return "usuariCanviCodi";
	}

	/**
	 * El codi de l'usuari ja s'ha canviat: ha de tornar a entrar amb el codi nou. El codi nou el desa a la sessió
	 * el filtre (no viatja a la URL, perquè ningú no pugui fer una pàgina amb un codi qualsevol); si no hi és, la
	 * pàgina ho explica sense dir-lo.
	 */
	@RequestMapping(value = UsuariCanviCodiFilter.URL_CODI_CANVIAT, method = RequestMethod.GET)
	public String codiCanviat(HttpServletRequest request, Model model) {
		HttpSession sessio = request.getSession(false);
		Object codiNou = sessio != null ? sessio.getAttribute(UsuariCanviCodiFilter.SESSION_ATTRIBUTE_CODI_NOU) : null;
		model.addAttribute("codiNou", codiNou);
		model.addAttribute("logoutUrl", WebSecurityConfig.LOGOUT_URL);
		return "usuariCodiCanviat";
	}

}
