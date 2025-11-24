import passwordUtility.PasswordUtility;

public class App {
    public static void main(String[] args) throws Exception {

		System.out.println(PasswordUtility.clasificarPassword("Hola123!"));
		System.out.println(PasswordUtility.clasificarPassword("holaholahola"));
		System.out.println(PasswordUtility.clasificarPassword("Hola123"));
		System.out.println(PasswordUtility.clasificarPassword("12345678"));
		System.out.println(PasswordUtility.clasificarPassword("!!!!AAAA"));
	}
}
