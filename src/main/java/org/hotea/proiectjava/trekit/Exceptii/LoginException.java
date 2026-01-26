package org.hotea.proiectjava.trekit.Exceptii;

/**
 * Exceptie referitoare la eroare de logare
 */
public class LoginException extends RuntimeException {
    public LoginException(String message) {
        super(message);
    }
}
