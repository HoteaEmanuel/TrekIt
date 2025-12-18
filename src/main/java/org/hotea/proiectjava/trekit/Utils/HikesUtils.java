package org.hotea.proiectjava.trekit.Utils;

import java.util.HashMap;
import java.util.Map;

/**
 * Utilitati pentru hikes
 */
public class HikesUtils {
    private static Map<String, Integer> mapDif;

    public HikesUtils() {

    }

    /**
     * Convertire dificultate - numar
     * @param difficulty
     * @return
     */
    public static int convertDifficultyToNumber(String difficulty) {
        System.out.println("DIFFICULTY IN THE CONVERT: " + difficulty);
        mapDif = new HashMap<>();
        mapDif.put("Easy", 1);
        mapDif.put("Medium", 2);
        mapDif.put("Challenging", 3);
        mapDif.put("Hard", 4);
        mapDif.put("UNKNOWN", 0);
        return mapDif.get(difficulty);
    }
}
