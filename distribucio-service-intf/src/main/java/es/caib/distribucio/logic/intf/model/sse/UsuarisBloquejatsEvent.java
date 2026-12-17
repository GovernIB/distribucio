package es.caib.distribucio.logic.intf.model.sse;

import java.io.Serializable;
import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Missatge JMS que indica que els usuaris han quedat bloquejats per un canvi de codi en curs. Qui el rep
 * ({@code SseResourceController}) els tanca les connexions SSE obertes: el navegador detecta la desconnexió,
 * torna a comprovar la sessió i porta l'usuari a la pàgina que explica el canvi, sense esperar que faci res.
 *
 * @author Límit Tecnologies
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarisBloquejatsEvent implements Serializable {

	private static final long serialVersionUID = 1L;

	/** Codis bloquejats (el codi antic i el nou del canvi), normalitzats. */
	private ArrayList<String> usuarisCodi;

}
