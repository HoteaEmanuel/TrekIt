package org.hotea.proiectjava.trekit.Utils;

public class Validate {
    public static boolean isEmailValid(String email) {
        String emailRegex = "^[A-Za-z0-9.-]+@[A-Za-z0-9.-]+$";
        return email.matches(emailRegex);
    }

    public static boolean isPasswordValid(String password) {
//        String passwordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!*#]).{8,}$\n";
        return password.trim().length()>3;
    }
}
