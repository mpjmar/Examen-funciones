package digitos;

public class DigitosUtility {

	// ====================================
	//    Funciones Auxiliares Privadas
	// ====================================

	/**
	 * Cuenta la cantidad de dígitos que tiene un número entero.
	 * 
	 * @param numero un número entero.
	 * @return la cantidad de dígitos de {@code numero}
	*/

	private static int digitos(long numero) {
		if (numero < 0)
			numero = -numero;
		if (numero == 0)
			return 1;
		int digitos = 0;
		while (num > 0) {
			digitos++;
			num /= 10;
		}
		return digitos;
	}
	 
	/**
	 * Versión sobrecargada de {@link #digitos(long)} 
	 * que admite {@code int}.
	 * 
	 * @param numero un número entero.
	 * @return la cantidad de dígitos de {@code numero}
	 */
	private static int digitos(int numero) {
	return digitos((long) numero);
	}

	/**
	 * Invierte el orden de los dígitos de un número entero..
	 * <p>
	 * Funciona correctamente con números que terminan en cero.
	 * 
	 * @param numero un número entero.
	 * @return el número {@code numero} invertido.
	*/
	private static long voltea(long numero) {
		if (numero < 0)
			return -voltea(-numero);
		long volteado = 0;
		while (digitos(numero) > 0) {
			volteado = volteado * 10 + numero % 10;
			numero /= 10;
		}
		return volteado;
	}

	/**
	 * Versión sobrecargada de {@link #voltea(long)}
	 * que admite {@code int}.
	 * @param numero un número entero.
	 * @return el número {@code numero} invertido.
	*/
	private static int voltea(int numero) {
		return voltea((long) numero);
	}


	// =========================
	//    Funciones Públicas
	// =========================

	/**
	 * Comprueba si un número entero es capicúa.
	 * <p>
	 * Un número es capicúa cuando se lee igual de izquiera a derecha
	 * que de derecha a izquierda.
	 * 
	 * @param numero un número entero.
	 * @return {@code true} si {@code numero} es capicúa o {@code false}
	 * en caso contrario.
	*/
	public static boolean esCapicua(long numero) {
		return numero == voltea(numero);
	}

	/**
	 * Versión sobrecargada de {@link #esCapicua(long)}
	 * que admite {@code int}.
	 * @param numero un número entero.
	 * @return {@code true} si {@code numero} es capicúa o {@code false}
	 * en caso contrario.
	*/
	public static boolean esCapicua(int numero) {
		return esCapicua((long) numero);
	}

	/**
	 * Comprueba si un número entero es primo.
	 * <p>
	 * Un número es primo cuando es mayor que 1 y sólo es divisible por 
	 * 1 y por sí mismo.
	 * 
	 * @param numero un número entero.
	 * @return {@code true} si {@code numero} es primo o {@code false}
	 * en caso contrario.
	*/
	public static boolean esPrimo(long numero) {
		boolean esPrimo = true;
		if (numero < 2)
			esPrimo = false;
		else {
			for (long i = numero / 2; i >= 2 && esPrimo; i--)
				if (numero % i == 0)
					esPrimo = false;
		}
		return esPrimo;
	}

	/**
	 * Versión sobrecargada de {@link #esPrimo(long)}
	 * que admite {@code int}.
	 * @param numero un número entero.
	 * @return {@code true} si {@code numero} es primo o {@code false}
	 * en caso contrario.
	*/
	public static boolean esPrimo(int numero) {
		return esPrimo((long) numero);
	}
}