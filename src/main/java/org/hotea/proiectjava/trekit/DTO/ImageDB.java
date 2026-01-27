package org.hotea.proiectjava.trekit.Models;

/**
 * Entitate
 * Reprezintă o imagine care se salvează în baza de date
 * Contine calea și id ul entității referință
 */
public class ImageDB {
    private String path;
    private int entityId;
    private int imageId;

    public ImageDB(int imageId, int entityId, String path) {
        this.imageId = imageId;
        this.path = path;
        this.entityId=entityId;
    }
    public ImageDB(String path, int entityId)
    {
        this.path=path;
        this.entityId=entityId   ;
    }

    public String getPath() {
        return path;
    }

    public int getEntityId() {
        return entityId;
    }

    public int getImageId() {
        return imageId;
    }

    @Override
    public String toString() {
        return "Image DB: " + path + "  " + entityId;
    }
}
