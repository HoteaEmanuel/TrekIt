package org.hotea.proiectjava.trekit.Models;

import javafx.scene.image.Image;
import org.postgresql.util.PGInterval;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Date;


/**
 * Entitate
 * Reprezintă o drumeție creată de utilizator.
 * Conține informații despre o drumeție: titlu, imagini, locație, durată,
 * data de început, de sfârșit, dificultate, id ul trail-ului căreia îi aparține
 *
 */
public class Hike {
    private String title;
    private List<ImageDB> imageDBS;
    /**
     * Lista de notițe care îi corespunde
     */
    private List<Note> notes;
    private WeatherInfo weatherInfo;
    private String location;
    /** Durata în secunde */
    private int duration;
    /** Distanța parcursă în kilometri */
    private double distance;
    private LocalDate startDate;
    private LocalDate endDate;
    private String mainImagePath;
    private Difficulty difficulty;
    private int hikeId;
    private int trailId;


    public Hike(String title, String location, double distance, int duration, Date date, List<ImageDB> imageDBS, List<Note> notes, WeatherInfo weatherInfo) {
        this.title = title;
        this.location = location;
        this.distance = distance;
        this.duration = duration;
        this.imageDBS = imageDBS;
        this.notes = notes;
        this.weatherInfo = weatherInfo;
    }
    /**
     * Creează un hike cu anumite date.
     *
     * @param title titlul hike-ului
     * @param location locația hike-ului
     * @param distance distanța în km
     * @param duration durata în secunde
     * @param startDate data de început
     * @param endDate data de final
     * @param difficulty dificultatea
     */
    public Hike(String title, String location, double distance, int duration, LocalDate startDate, LocalDate endDate, Difficulty difficulty) {
        this.title = title;
        this.location = location;
        this.distance = distance;
        this.duration = duration;
        this.startDate = startDate;
        this.endDate = endDate;
        this.difficulty = difficulty;
    }
    /**
     * Creează un hike cu anumite date..
     *
     * @param title titlul hike-ului
     * @param location locația hike-ului
     * @param distance distanța în km
     * @param duration durata în secunde
     * @param startDate data de început
     * @param endDate data de final
     * @param difficulty dificultatea
     * @param trailId id ul trailului referință
     */
    public Hike(String title, String location, double distance, int duration, LocalDate startDate, LocalDate endDate, Difficulty difficulty, int trailId) {
        this.title = title;
        this.location = location;
        this.distance = distance;
        this.duration = duration;
        this.startDate = startDate;
        this.endDate = endDate;
        this.difficulty = difficulty;
        this.trailId = trailId;
    }
    /**
     * Creează un hike cu anumite date.
     *
     * @param title titlul hike-ului
     * @param location locația hike-ului
     * @param distance distanța în km
     * @param duration durata în secunde
     * @param startDate data de început
     * @param endDate data de final
     * @param difficulty dificultatea
     * @param mainImagePath path ul imaginii principale ale drumeției
     * @param trailId id ul traiului referință
     */
    public Hike(int id, String title, String location, double distance, int duration, LocalDate startDate, LocalDate endDate, String mainImagePath, Difficulty difficulty, int trailId) {
        this.hikeId = id;
        this.title = title;
        this.location = location;
        this.distance = distance;
        this.duration = duration;
        this.startDate = startDate;
        this.endDate = endDate;
        this.mainImagePath = mainImagePath;
        this.difficulty = difficulty;
        this.trailId = trailId;
    }
    /**
     * Creează un hike cu datele principale.
     */
    public Hike(int id, String title, String location, double distance, int duration, LocalDate startDate, LocalDate endDate, Difficulty difficulty, int trailId) {
        this.hikeId = id;
        this.title = title;
        this.location = location;
        this.distance = distance;
        this.duration = duration;
        this.startDate = startDate;
        this.endDate = endDate;
        this.difficulty = difficulty;
        this.trailId = trailId;
    }
    public Hike(String title,String location,double distance,int duration,LocalDate startDate,LocalDate endDate,String difficulty,int trailId)
    {
        this.title=title;
        this.location=location;
        this.distance=distance;
        this.duration=duration;
        this.startDate=startDate;
        this.endDate=endDate;
        this.difficulty = new Difficulty(difficulty);
//        this.difficulty.setDiffcultyLevel(difficulty);
        this.trailId=trailId;
    }
    public Hike(int hikeId,String title,String location,double distance,int duration,LocalDate startDate,LocalDate endDate,String difficulty,int trailId)
    {
        this.hikeId=hikeId;
        this.title=title;
        this.location=location;
        this.distance=distance;
        this.duration=duration;
        this.startDate=startDate;
        this.endDate=endDate;
        this.difficulty.setDiffcultyLevel(difficulty);
    }
    public int getHikeId() {
        return hikeId;
    }

    public String getTitle() {
        return title;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getDistance() {
        return distance;
    }

    public int getDuration() {
        return duration;
    }

    public String getMainImagePath() {
        return mainImagePath;
    }

    public String getDifficulty() {
        return difficulty.getDifficultyLevel();
    }
    public Difficulty getDifficultyEntity(){ return difficulty;}
    public int getTrailId() {
        return trailId;
    }

    public void setHikeId(int id) {
        this.hikeId = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public List<ImageDB> getImages() {
        return imageDBS;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }


    public void setDuration(int duration) {
        this.duration = duration;
    }


    public void setImages(List<ImageDB> imageDBS) {
        this.imageDBS = imageDBS;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }

    public WeatherInfo getWeatherInfo() {
        return weatherInfo;
    }

    public void setWeatherInfo(WeatherInfo weatherInfo) {
        this.weatherInfo = weatherInfo;
    }
    public void setDifficulty(Difficulty difficulty)
    {
        this.difficulty=difficulty;
    }
    /**
     * Metodă pentru verificarea egalității a două drumeții
     * Le compară după atribute de mai sus
     */
    public boolean equals(Hike hike) {
        return this.title.equals(hike.title) && this.location.equals(hike.location) && this.distance == hike.distance && this.difficulty.getDifficultyLevel().equals(hike.difficulty.getDifficultyLevel()) && this.startDate.equals(hike.startDate) && this.endDate.equals(hike.endDate);
    }
    /**
     * Adaugă o notiță drumeției.
     */
    public void addNote(Note note)
    {
        if(notes==null) notes=new ArrayList<>();
        notes.add(note);
    }

    @Override
    public String toString() {
        return "Hike{" +
                "id: " + hikeId +
                "name='" + title + '\'' +
                ", images=" + imageDBS +
                ", notes=" + notes +
                ", weatherInfo=" + weatherInfo +
                ", distance=" + distance +
                ", duration=" + duration +
                ", difficulty= " + difficulty +
                '}';
    }
}
