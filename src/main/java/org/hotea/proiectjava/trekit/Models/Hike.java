package org.hotea.proiectjava.trekit.Models;

import org.postgresql.util.PGInterval;

import java.awt.*;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Date;

public class Hike {
    private String title;
    private List<Image> images;
    private List<Note> notes;
    private WeatherInfo weatherInfo;
    private LocalDateTime createdAt;
    private String location;
    private PGInterval duration;
    private double distance;
    private LocalDate startDate;
    private LocalDate endDate;

    public Hike(String title, String location, double distance, PGInterval duration, Date date, List<Image> images, List<Note> notes, WeatherInfo weatherInfo, LocalDateTime createdAt) {
        this.title = title;
        this.location = location;
        this.distance = distance;
        this.duration = duration;
        this.images = images;
        this.notes = notes;
        this.weatherInfo = weatherInfo;
        this.createdAt = createdAt;
    }

    public Hike(String title, String location, double distance, PGInterval duration, LocalDate startDate, LocalDate endDate) {
        this.title = title;
        this.location = location;
        this.distance = distance;
        this.duration = duration;
        this.startDate = startDate;
        this.endDate = endDate;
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

    public PGInterval getDuration() {
        return duration;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public List<Image> getImages() {
        return images;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }


    public void setDuration(PGInterval duration) {
        this.duration = duration;
    }


    public void setImages(List<Image> images) {
        this.images = images;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Hike{" +
                "name='" + title + '\'' +
                ", images=" + images +
                ", notes=" + notes +
                ", weatherInfo=" + weatherInfo +
                ", createdAt=" + createdAt +
                ", distance=" + distance +
                ", duration=" + duration +
                '}';
    }
}
