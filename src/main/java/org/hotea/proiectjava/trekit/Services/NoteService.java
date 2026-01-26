package org.hotea.proiectjava.trekit.Services;

import org.hotea.proiectjava.trekit.Models.Note;
import org.hotea.proiectjava.trekit.Repository.NoteRepository;

import java.util.List;

/**
 * Service pentru note
 */
public class NoteService {
    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    /**
     * Creaza o notita
     *
     * @param note
     */
    public void createNote(Note note) {
        System.out.println("NOTE IN SERVICE" + note);
        noteRepository.insertNote(note);
    }

    /**
     * Stergea unei notite
     * @param note
     */
    public void deleteNote(Note note) {
        noteRepository.deleteNote(note.getNoteId());
    }

    /**
     * Salvarea unei notite, deja exitanta in BD
     * @param note - notita care trebuie salvata
     */
    public void saveNote(Note note) {
        noteRepository.saveNote(note);
    }

    /**
     * Returneaza lista de notite aferenta unei drumetii
     * @param hikeId
     * @return
     */
    public List<Note> getNotes(int hikeId) {
        return noteRepository.getHikeNotes(hikeId);
    }
}
