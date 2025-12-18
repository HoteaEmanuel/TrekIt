package org.hotea.proiectjava.trekit.Models;

/**
 * Entitate
 * Reprezintă o imagine care se salvează în baza de date
 * Contine calea și id ul entității referință
 */
public class ImageDB {
    private String path;
    private int hike_id;

    public ImageDB(String path, int hike_id) {
        this.path = path;
        this.hike_id=hike_id;
    }

    public String getPath() {
        return path;
    }

    public int getHikeId() {
        return hike_id;
    }

    @Override
    public String toString() {
        return "Image DB: " + path + "  " + hike_id;
    }
}
