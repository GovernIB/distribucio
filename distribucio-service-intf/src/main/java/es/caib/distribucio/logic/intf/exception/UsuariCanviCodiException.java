package es.caib.distribucio.logic.intf.exception;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Un canvi de codi d'usuari que no es pot fer ara, però que es podrà tornar a provar més endavant: no és un
 * error de les dades. La interfície REACT en mostra el motiu com a advertència i no com a error.
 *
 * @author Límit Tecnologies
 */
@SuppressWarnings("serial")
public class UsuariCanviCodiException extends ValidationException {

	public enum Motiu {
		/** Algun dels dos codis ja té un altre canvi en curs. */
		CANVI_EN_CURS,
		/** Algun dels dos usuaris té execucions massives en curs. */
		MASSIVA_EN_CURS
	}

	private final Motiu motiu;
	/** Execucions massives en curs dels dos usuaris (només amb {@link Motiu#MASSIVA_EN_CURS}). */
	private final ArrayList<Long> execucionsMassivesIds;

	public UsuariCanviCodiException(Motiu motiu, String error) {
		this(motiu, error, null);
	}

	public UsuariCanviCodiException(Motiu motiu, String error, List<Long> execucionsMassivesIds) {
		super(error);
		this.motiu = motiu;
		this.execucionsMassivesIds = execucionsMassivesIds != null ? new ArrayList<>(execucionsMassivesIds) : new ArrayList<>();
	}

	public Motiu getMotiu() {
		return motiu;
	}

	public List<Long> getExecucionsMassivesIds() {
		return Collections.unmodifiableList(execucionsMassivesIds);
	}

}
