package org.hotea.proiectjava.trekit.Utils;

/**
 * Clasa utilitara pentru transformarea duratei din secunde intr o durata formatata usor de citit
 */
public class TimeFormat {
    public static String fromSecondsToDuration(int duration)
    {
        int days = duration / 3600 / 24;
        int hours = (duration % (24 * 3600)) / 3600;
        int minutes = (duration % 3600) / 60;

        StringBuilder result = new StringBuilder();

        if (days > 0) {
            result.append(days).append("D ");
        }

        if (hours > 0) {
            result.append((hours - 1)).append(" - ").append(hours).append("H ");
        }

        if (minutes > 0) {
            result.append((minutes - 1)).append(" - ").append(minutes).append("M");
        }

        return result.toString().trim();
    }
}
