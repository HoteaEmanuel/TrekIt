package TestareServices;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Context.Context;
import org.hotea.proiectjava.trekit.Models.Note;
import org.hotea.proiectjava.trekit.Models.User;
import org.hotea.proiectjava.trekit.Repository.AuthRepository;
import org.hotea.proiectjava.trekit.Repository.HikeRepository;
import org.hotea.proiectjava.trekit.Repository.NoteRepository;
import org.hotea.proiectjava.trekit.Services.AuthService;
import org.hotea.proiectjava.trekit.Services.HikeService;
import org.hotea.proiectjava.trekit.Services.NoteService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NoteServiceTest {
    @DisplayName("Test creare notita")
    @Test
      void TestCreareNotita(){
        Context context = new Context();
        App.setContext(context);
        User user=new User(8);
        App.getContext().setCurrentUser(user);
        NoteRepository noteRepository=new NoteRepository();
        NoteService noteService=new NoteService(noteRepository);
        Note note=new Note("Inceputul Drumetiei","Am inceput drumetie de la cabana de jos",55, LocalDateTime.now());

        noteService.createNote(note);
        List<Note> notes= noteService.getNotes(26);
        assertTrue(testNoteInHike(note,notes));

    }
    public boolean testNoteInHike(Note note,List<Note> notes)
    {
        for(Note notee: notes)
        {
            if(notee.equals(note)) return true;
        }
        return false;
    }
}
