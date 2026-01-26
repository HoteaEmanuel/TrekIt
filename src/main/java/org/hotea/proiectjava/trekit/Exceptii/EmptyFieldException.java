package org.hotea.proiectjava.trekit.Exceptii;

/**
 * Exceptie referitoare la un camp de input gol
 */
public class EmptyFieldException extends RuntimeException {
    public EmptyFieldException(String message) {
        super(message);
    }
}
