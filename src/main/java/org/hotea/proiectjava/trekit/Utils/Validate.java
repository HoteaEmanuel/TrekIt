package org.hotea.proiectjava.trekit.Utils;

/**
 * Clasa utilitara care se ocupa cu validarea
 */
public class Validate {
    /**
     * Verifica daca un email e valid
     * @param email
     * @return true - daca emailul respecta un format valid
     */
    public static boolean isEmailValid(String email) {
        String emailRegex = "^[A-Za-z0-9.-]+@[A-Za-z0-9.-]+$";
        return email.matches(emailRegex);
    }

    /**
     * Verifica daca parola e valida
     * @param password
     * @return
     */
    public static boolean isPasswordValid(String password) {
        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!*#]).{8,}$";
        return password.matches(passwordRegex);
    }
}
