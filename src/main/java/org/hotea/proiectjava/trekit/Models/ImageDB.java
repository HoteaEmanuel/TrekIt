package org.hotea.proiectjava.trekit.Models;

/**
 * Entitate
 * Reprezintă o imagine care se salvează în baza de date
 * Contine calea și id ul entității referință
 */
public class ImageDB {
    private String path;
    private int hike_id;
    private int imageId;

    public ImageDB(int imageId, int hikeId, String path) {
        this.imageId = imageId;
        this.path = path;
        this.hike_id = hike_id;
    }

    public String getPath() {
        return path;
    }

    public int getHikeId() {
        return hike_id;
    }

    public int getImageId() {
        return imageId;
    }

    @Override
    public String toString() {
        return "Image DB: " + path + "  " + hike_id;
    }
}
