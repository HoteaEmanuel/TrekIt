package org.hotea.proiectjava.trekit.Utils;

/**
 * Clasa utilitara pentru transformarea duratei din secunde intr o durata formatata usor de citit
 */
public class TimeFormat {
    public static String fromSecondsToDuration(int duration)
    {
        // Numarul de zile
        int days = duration / 3600 / 24;
        // Numarul de ore
        int hours = (duration % (24 * 3600)) / 3600;
        // Numarul de minute
        int minutes = (duration % 3600) / 60;

        StringBuilder result = new StringBuilder();

        if (days > 0) {
            result.append(days).append(" days ");
        }

        if (hours > 0) {
            result.append((hours - 1)).append(" - ").append(hours).append(" hours ");
        }
        else if (minutes > 0) {
            result.append((minutes - 1)).append(" - ").append(minutes).append(" minutes");
        }

        return result.toString().trim();
    }
}
