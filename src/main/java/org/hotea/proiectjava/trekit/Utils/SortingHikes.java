package org.hotea.proiectjava.trekit.Utils;

import org.hotea.proiectjava.trekit.Models.Hike;

import java.util.*;

/**
 * Clasa utilitara pentru sortare dupa diferite criterii: nume, distanta, durata, data, dificultate
 */
public class SortingHikes {
    public static List<Hike> sortareNume(List<Hike> hikes, int order) {
//        Collections.sort(hikes, new Comparator<Hike>() {
//            @Override
//            public int compare(Hike o1, Hike o2) {
//                if(o1.getTitle().equals(o2.getTitle())) return 0;
//                int result=o1.getTitle().compareTo(o2.getTitle());
//                if(order==1)
//                return result;
//                return -result;
//            }
//        });
        if (order == 1)
            hikes.sort(Comparator.comparing(Hike::getTitle));
        else hikes.sort(Comparator.comparing(Hike::getTitle).reversed());
        return hikes;
    }

    public static List<Hike> sortareDistanta(List<Hike> hikes, int order) {
        if (order == 1)
            hikes.sort(Comparator.comparing(Hike::getDistance));
        else hikes.sort(Comparator.comparing(Hike::getDistance).reversed());
        return hikes;
    }

    public static List<Hike> sortareData(List<Hike> hikes, int order) {
        if (order == 1)
            hikes.sort(Comparator.comparing(Hike::getStartDate));
        else hikes.sort(Comparator.comparing(Hike::getStartDate).reversed());
        return hikes;
    }

    public static List<Hike> sortareDurata(List<Hike> hikes, int order) {
        if (order == 1)
            hikes.sort(Comparator.comparing(Hike::getDuration));
        else hikes.sort(Comparator.comparing(Hike::getDuration).reversed());
        return hikes;
    }

    public static List<Hike> sortareDificultate(List<Hike> hikes, int order) {
        Map<String, Integer> mapDif = new HashMap<>();
        mapDif.put("Easy", 1);
        mapDif.put("Medium", 2);
        mapDif.put("Challenging", 3);
        mapDif.put("Hard", 4);
        mapDif.put("UNKNOWN", 0);
        System.out.println("ORDER: " + order);
        if (order == 1) {
            System.out.println("SORTARE CRESC");
            hikes.sort((a, b) -> {
                int difA = mapDif.get(a.getDifficulty());
                int difB = mapDif.get(b.getDifficulty());
                if (difA == difB) return 0;
                if (difA < difB) return -1;
                return 1;

            });
        } else {
            System.out.println("SORTARE DESC");
            hikes.sort((a, b) -> {
                        int difA = mapDif.get(a.getDifficulty());
                        int difB = mapDif.get(b.getDifficulty());
                        if (difA == difB) return 0;
                        if (difA < difB) return 1;
                        return -1;
                    }
            );
        }
        return hikes;

    }
}
