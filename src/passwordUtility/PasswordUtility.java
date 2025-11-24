package passwordUtility;

public class PasswordUtility {

	//	NIVEL 1
	// =======================================================
	//    Funciones de Análisis de Caracteres Individuales
	// =======================================================

	/**
	 * Determina si el caracter pasado es un espacio.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si el caracter {"code c"} es 
	 * un espacio y {@code false} si no lo es.
	 */
	public static boolean esEspacio(char c) {
		return c == ' ';
	}

	/**
	 * Determina si el caracter pasado está entre {@code inicio}
	 * y {@code fin}, ambos incluidos.
	 * 
	 * @param c un caracter.
	 * @param inicio el caracter a partir del cual se empieza a buscar.
	 * @param fin el caracter hasta el que se busca.
	 * @return devuelve {@code true} si el caracter {@code c} está entre
	 * {@code inicio} y {@code fin}, y {@code false} si no lo está.
	 */
	public static boolean estaEntre(char c, char inicio, char fin) {
		return c >= inicio && c <= fin;
	}

	/**
	 * Determina si el caracter pasado es un dígito.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si el caracter {"code c"} es 
	 * un dígito y {@code false} si no lo es.
	 */
	public static boolean esDigito(char c) {
		return estaEntre(c, '0', '9');
	}

	/**
	 * Determina si el caracter pasado es una letra minúscula.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si el caracter {"code c"} es 
	 * una letra minúscula y {@code false} si no lo es.
	 */
	public static boolean esMinuscula(char c) {
		return estaEntre(c, 'a', 'z');
	}

	/**
	 * Determina si el caracter pasado es una letra mayúscula.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si el caracter {"code c"} es 
	 * una letra mayúscula y {@code false} si no lo es.
	 */
	public static boolean esMayuscula(char c) {
		return estaEntre(c, 'A', 'Z');
	}

	/**
	 * Determina si el caracter pasado es una letra.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si el caracter {"code c"} es 
	 * una letra y {@code false} si no lo es.
	 */
	public static boolean esLetra(char c) {
		return esMinuscula(c) || esMayuscula(c);
	}

	/**
	 * Determina si el caracter pasado es un símbolo.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si el caracter {"code c"} es 
	 * un símbolo y {@code false} si no lo es.
	 */
	public static boolean esSimbolo(char c) {
		return !esDigito(c) && !esLetra(c) && !esEspacio(c);
	}


	//	NIVEL 2
	// =======================================
	//    Funciones de Análisis de Cadenas
	// =======================================

	/**
	 * Determina si la cadena contine al menos un dígito.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si la cadena {"code s"} contine
	 * un símbolo y {@code false} si no.
	 */
	public static boolean contieneDigito(String s) {
		return contieneCaracter(s, "digito");
	}

	/**
	 * Determina si la cadena contine al menos una minúscula.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si la cadena {"code s"} contine
	 * una minúscula y {@code false} si no.
	 */
	public static boolean contieneMinuscula(String s) {
		return contieneCaracter(s, "minuscula");
	}

	/**
	 * Determina si la cadena contine al menos una mayúscula.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si la cadena {"code s"} contine
	 * una mayúscula y {@code false} si no.
	 */
	public static boolean contieneMayuscula(String s) {
		return contieneCaracter(s, "mayuscula");
	}

	/**
	 * Determina si la cadena contine al menos un símbolo.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si la cadena {"code s"} contine
	 * un símbolo y {@code false} si no.
	 */
	public static boolean contieneSímbolo(String s) {
		return contieneCaracter(s, "simbolo");
	}

	/**
	 * Determina si la cadena contine únicamentre letras.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si la cadena {"code s"} contine
	 * únicamente letras y {@code false} si no.
	 */
	public static boolean esSoloLetras(String s) {
		if (s == null || s == "")
			return false;
		for (int i = 0; i < s.length(); i++)
			if (!esLetra(s.charAt(i)))
				return false;
		return true;
	}

	/**
	 * Determina si la cadena contine un tipo de caracter.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si la cadena {"code s"} contine
	 * ese tipo de caracter y {@code false} si no.
	 */
	private static boolean contieneCaracter(String s, String tipo) {
		if (s == null)
			return false;

		for (int i = 0; i < s.length(); i++)
			if (esDeTipo(s.charAt(i), tipo))
				return true;
		return false;
	}

	/**
	 * Determina si el tipo pasado como parámetro se encuentra en la lista.
	 * 
	 * @param c un caracter.
	 * @return devuelve {@code true} si el tipo pasado se encuentra en la lista
	 *  y {@code false} si no.
	 */
	private static boolean esDeTipo(char c, String tipo) {
		switch (tipo) {
			case "digito": return esDigito(c);
			case "minuscula": return esMinuscula(c);
			case "mayuscula": return esMayuscula(c);
			case "simbolo": return esSimbolo(c);
			default: return false;
		}
	}


	//	NIVEL 3
	// =====================================
	//    Funciones de Análisis General
	// =====================================

	/**
	 * Determina si la contraseña pasada como parámetro tiene un mínimo de 
	 * caracteres.
	 * 
	 * @param password la contraseña a comprobar.
	 * @param minimo la longitud mínima requerida.
	 * @return devuelve {@code true} si la contraseña {@code password} tiene
	 * al menos {@code minimo} caracteres.
	 */
	public static boolean tieneLongitudMinima(String password, int minimo) {
		return password != null && password.length() >= minimo;
	}

	/**
	 * Determina cuántos tipos distintos de caracteres contine la contraseña pasada 
	 * como parámetro.
	 * <p>
	 * Los tipos son:
	 * <ul>
	 * 	<li>minúsculas</li>
	 * 	<li>mayúsculas</li>
	 * 	<li>dígitos</li>
	 * 	<li>símbolos</li>
	 * </ul>
	 * 
	 * @param password la contraseña a comprobar.
	 * @return devuelve cuántos tipos de caracteres tiene la contraseña {@code password}.
	 */
	public static int contarTiposCaracteres(String password) {
		if (password == null)
			return 0;
		int tipos = 0;
		if (contieneCaracter(password, "minuscula")) tipos++;
		if (contieneCaracter(password, "mayuscula")) tipos++;
		if (contieneCaracter(password, "digito")) tipos++;
		if (contieneCaracter(password, "simbolo")) tipos++;
		return tipos;
	}


	//	NIVEL 4
	// ================================
	//    Funciones de Sanitización
	// ================================

	/**
	 * Elimina los espacios al inicio y al final de la cadena.
	 * 
	 * @param s el String al que se le quieren eliminar los espacios.
	 * @return el String resultante.
	 */
	public static String eliminarEspaciosExtremos(String s) {
		if (s == null) return "";
		int inicio = encontrarPrimerCaracter(s);
		int fin = encontrarUltimoCaracter(s);
		if (inicio > fin) return "";
		return extraerString(s, inicio, fin);
	}

	/**
	 * Encuentra el primer caracter que no es un espacio de la cadena.
	 * 
	 * @param s el String al que se le quieren eliminar los espacios.
	 * @return la posición del primer caracter que no es un espacio.
	 */
	public static int encontrarPrimerCaracter(String s) {
		int pos = 0;
		while (pos < s.length() && esEspacio(s.charAt(pos))) pos++;
		return pos;
	}

	/**
	 * Encuentra el ultimo caracter que no es un espacio de la cadena.
	 * 
	 * @param s el String al que se le quieren eliminar los espacios.
	 * @return la posición del último caracter que no es un espacio.
	 */
	public static int encontrarUltimoCaracter(String s) {
		int pos = s.length() - 1;
		while (pos >= 0 && esEspacio(s.charAt(pos))) pos--;
		return pos;
	}
	
	/**
	 * Extrae la porción de String entre las posiciones pasadas como 
	 * parámetros.
	 * @param s el String que se quiere recortar.
	 * @param incio la posición inicial.
	 * @param fin la posición final.
	 * @return la porción del String {@code s} entre {@code inicio} y
	 * {@code fin}.
	 */
	public static String extraerString(String s, int inicio, int fin) {
		String res = "";
		for (int i = inicio; i <= fin; i++)
			res += s.charAt(i);
		return res;
	}

	/**
	 * Reduce los grupos de espacios consecutivos dejando como máximo 
	 * {@code minimoEspacios}.
	 * 
	 * @param s el String al que se le quieren reducir los espacios.
	 * @param minimoEspacios el tamaño de espacios máximo.
	 * @return el String resultante.
	 */
	public static String reducirEspacios(String s, int minimoEspacios) {
		if (s == null || s.isEmpty()) return "";

		String res = "";
		int espacios = 0;
		for (int i = 0; i < s.length(); i++) {
			if (esEspacio(s.charAt(i))) {
				espacios++;
				if (espacios <= minimoEspacios)
					res += s.charAt(i);
			}
			else {
				espacios = 0;
				res += s.charAt(i);
			}
		}
		return res;
	}

	/**
	 * Elimina todos los espacios dentro de la cadena pasada como parámetro.
	 * 
	 * @param s el String al que se le quieren eliminar los espacios.
	 * @return el String resultante.
	 */
	public static String eliminarEspaciosInternos(String s) {
		return reducirEspacios(s, 0);
	}

	/**
	 * Limpia la contraseña que se pasa como parámetro eliminando espacios
	 * extremos y espacios internos.
	 * 
	 * @param s el String al que se quieren eliminar los espacios.
	 * @return el String resultante.
	 */
	public static String sanitizarPassword(String s) {
		if (s == null) return "";
		
		String res = eliminarEspaciosExtremos(s);
		return eliminarEspaciosInternos(res);
	}


	//	NIVEL 5
	// ===================================
	//    Clasificación de contraseñas
	// ===================================

	/**
	 * Clasifica la contraseña pasada por parámetro con longitud mínima 0 
	 * (sin restricción de longitud).
	 * 
	 * @param password la contraseña a evaluar.
	 * @return la clasificación de {@code password} de acuerdo a los criterios establecidos.
	 */
	public static String clasificarPassword(String password) {
		return clasificarPassword(password, 0);
	}
	/**
	 * Clasifica la contraseña pasada por parámetro de acuerdo a una serie de criterios.
	 * 
	 * @param password la contraseña a evaluar.
	 * @param longitudMinima la longitud mínima de {@code password}.
	 * @return la clasificación de {@code password} de acuerdo a los criterios establecidos.
	 */
	public static String clasificarPassword(String password, int longitudMinima) {
		String clasificacion = ""; 
		if (password == null) 
			clasificacion = "INVALIDA";

		String sanitizada = sanitizarPassword(password);
		if (contarTiposCaracteres(sanitizada) == 1 || sanitizada.length() < longitudMinima)
			clasificacion = "DEBIL";
		else if (contarTiposCaracteres(sanitizada) == 2)
			clasificacion = "MEDIA";
		else if (contarTiposCaracteres(sanitizada) >= 3)
			clasificacion = "FUERTE";
		return clasificacion;
	}
}