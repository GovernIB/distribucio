package es.caib.distribucio.logic.intf.dto;

import java.io.Serializable;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Per què l'usuari actual no pot fer cap petició a causa de l'eina de canvi de codis d'usuari: o bé té un
 * canvi en curs (com a codi antic o com a nou), o bé el seu codi ja s'ha canviat i ha de tornar a entrar amb
 * el codi nou. Veure {@code AplicacioService.getBloqueigCodiUsuariActual}.
 *
 * @author Límit Tecnologies
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class UsuariCodiBloqueigDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** Cert si el codi té un canvi en curs: l'usuari ho ha de tornar a provar quan acabi. */
	private final boolean canviEnCurs;
	/** Si el codi ja s'ha canviat, el codi actual de l'usuari; null si hi ha un canvi en curs. */
	private final String codiNou;

	public static UsuariCodiBloqueigDto canviEnCurs() {
		return new UsuariCodiBloqueigDto(true, null);
	}

	public static UsuariCodiBloqueigDto codiCanviat(String codiNou) {
		return new UsuariCodiBloqueigDto(false, codiNou);
	}

}
