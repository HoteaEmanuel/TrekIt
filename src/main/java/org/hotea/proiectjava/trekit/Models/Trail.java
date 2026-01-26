package org.hotea.proiectjava.trekit.Models;

/**
 * Entitate
 * Reprezintă un traseu predefinit.
 * Conține informații de nume, lungime, regiune, dificultate, durată medie în secunde
 */
public class Trail {
    private int id;
    private String name;
    private double length;
    /**
     * Contine o regiune, care reprezintă o entitate
     */
    private Region region;
    /**
     * Contine o dificultate, care reprezintă o entitate
     */
    private Difficulty difficulty;
    /**
     * Durata în secunde
     */
    private int duration;

    /**
     * Creează un trail cu anumite date.
     *
     * @param name       titlul hike-ului
     * @param region     regiunea/locația hike-ului
     * @param length     lungimea traseului în km
     * @param duration   durata în secunde
     * @param difficulty dificultatea
     */
    public Trail(int id, String name, double length, int duration, String region, String difficulty) {
        this.id = id;
        this.name = name;
        this.length = length;
        this.duration = duration;
        this.difficulty = new Difficulty(difficulty);
        this.region = new Region(region);
    }

    public Trail(int id, String name, double length, int duration, Region region, Difficulty difficulty) {
        this.id = id;
        this.name = name;
        this.length = length;
        this.duration = duration;
        this.difficulty = difficulty;
        this.region = region;
    }

    public Trail(String name, double length, int duration, Region region, Difficulty difficulty) {
        this.name = name;
        this.length = length;
        this.duration = duration;
        this.region = region;
        this.difficulty = difficulty;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getLength() {
        return length;
    }

    public String getDifficulty() {
        return difficulty.getDifficultyLevel();
    }

    public Difficulty getDiffculty() {
        return difficulty;
    }

    /**
     * Intoarce regiunea ca string
     *
     * @return regiunea sub forma de string
     */
    public String getRegionString() {
        return region.getRegion();
    }

    public Region getRegion() {
        return region;
    }

    public int getRegionId() {
        return id;
    }

    public int getDuration() {
        return duration;
    }

    public boolean equals(Trail trail) {
        return this.name.equals(trail.name) && this.length == trail.length && this.difficulty.equals(trail.difficulty) & this.duration == trail.duration && this.region.equals(trail.region);
    }

    @Override
    public String toString() {
        return "TRAIL : " + id  + "  " +  name + " " + length + " " + difficulty + " " + region;
    }
}
