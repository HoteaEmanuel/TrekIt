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
     * @param note
     */
    public void createNote(Note note) {
        noteRepository.insertNote(note);
    }

    public List<Note> getNotes(int hikeId) {
        return noteRepository.getHikeNotes(hikeId);
    }
}
