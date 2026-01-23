package org.hotea.proiectjava.trekit.Models;

import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entitate
 * Reprezintă o notiță care aparține unei drumeții
 * Contine infomații care o descriu: titlu, descriere, id, data creării
 */
public class Note {
    private String title;
    private String description;
    private int hikeId;
    private int noteId;
    private LocalDateTime createdAt;
    /**
     * Creează o notiță cu toate datele necesare.
     *
     * @param title titlul notitei
     * @param description descrierea notitei
     * @param hikeId id ul drumetiei referinta
     * @param date data creării

     */
    public Note(String title, String description, int hikeId,int noteId, LocalDateTime date) {
        this.title = title;
        this.description = description;
        this.hikeId = hikeId;
        this.noteId=noteId;
        this.createdAt = date;
    }
    public Note(String title,String description,Integer noteId, LocalDateTime localDate)
    {
        this.title = title;
        this.description = description;
        this.noteId=noteId;
        this.createdAt = localDate;
    }

    public Note(String title,String description,int  hikeId, LocalDateTime localDate)
    {
        this.title = title;
        this.description = description;
        this.hikeId=hikeId;
        this.createdAt = localDate;
    }

    public Note(int  noteId,String title,String description, LocalDateTime localDate)
    {
        this.title = title;
        this.description = description;
        this.noteId=noteId;
        this.createdAt = localDate;
    }



    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getHikeId() {
        return hikeId;
    }
    public int getNoteId(){
        return noteId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Metodă care verifică dacă 2 notițe sunt egale
     * @param note
     * @return true dacă 2 notițe sunt egale
     */
    public boolean equals(Note note) {
        return note.title.equals(note.title) && note.description.equals(note.description) && note.hikeId == note.hikeId;
    }
    @Override
    public String toString(){
        return "NOTE: "  + title + " DESC: " + description + " NOTE ID: " + noteId +  "HIKE ID: " + hikeId;
    }
}
