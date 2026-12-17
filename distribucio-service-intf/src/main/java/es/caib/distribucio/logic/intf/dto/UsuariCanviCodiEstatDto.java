package es.caib.distribucio.logic.intf.dto;

/**
 * Estat d'un canvi de codi d'usuari a l'historial (taula {@code dis_usuari_canvi_codi}).
 *
 * @author Límit Tecnologies
 */
public enum UsuariCanviCodiEstatDto {
	/**
	 * El canvi s'està fent. Mentre no caduca, fa de bloqueig dels dos codis: s'ajornen les execucions
	 * massives dels dos usuaris i no es pot començar cap altre canvi amb cap dels dos.
	 */
	EN_CURS,
	/** El canvi s'ha confirmat: el codi antic queda retirat (si no s'hi ha tornat a canviar un altre usuari). */
	FET,
	/** El canvi no s'ha fet, o el servidor va caure mentre es feia. */
	ERROR
}
