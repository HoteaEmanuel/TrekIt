package TestareModels;

import org.hotea.proiectjava.trekit.Models.Note;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NoteModelTest {
    @DisplayName("Test Note Model")
    @Test
    public void TestNoteModel(){
        Note note = new Note("Intalnire cu ursul","Ne am intalnit cu ursulache, noroc cu bear spray ul",26, LocalDateTime.of(2025,12,20,10,25));
        assertEquals(note.getTitle(),"Intalnire cu ursul");
        assertEquals(note.getDescription(),"Ne am intalnit cu ursulache, noroc cu bear spray ul");
        assertEquals(note.getHikeId(),26);
//        assertEquals(note.getCreatedAt(),LocalDateTime.now());
    }


}
