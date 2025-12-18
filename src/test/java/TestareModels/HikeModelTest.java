package TestareModels;

import org.hotea.proiectjava.trekit.Models.Difficulty;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.Note;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HikeModelTest {
   @DisplayName("Testare constructor Hike")
    @Test
    public void TestHike(){
        Hike hike=new Hike("Drumetie Retezat, Lac Bucura","Retezat",30, 36000,LocalDate.of(2025,8,15),LocalDate.of(2025,8,17),new Difficulty(2,"Medium"));
        assertEquals("Drumetie Retezat, Lac Bucura",hike.getTitle());
        assertEquals("Retezat",hike.getLocation());
        assertEquals(30,hike.getDistance());
        assertEquals(36000,hike.getDuration());
        assertEquals("2025-08-15",hike.getStartDate().toString());
        assertEquals("2025-08-17",hike.getEndDate().toString());
        assertEquals("Medium",hike.getDifficulty());
    }
    @DisplayName("Test Add Note")
    @Test
    void TestAddHike(){
        Note note = new Note("Intalnire cu ursul","Ne am intalnit cu ursulache, noroc cu bear spray ul",26, LocalDateTime.of(2025,12,20,10,25));
        Hike hike = new Hike("Drumetie Muntii Rodnei Maramures", "Muntii Rodnei", 20, 20000, LocalDate.now(), LocalDate.now(), new Difficulty(2,"Medium"));
        hike.addNote(note);
        assertEquals(true,checkNoteExistsinHike(hike.getNotes(),note));
   }
   public boolean checkNoteExistsinHike(List<Note> notes, Note note)
   {
       for(Note notee: notes)
       {
           if(notee.equals(note))
           {
               return true;
           }
       }
       return false;
   }
}
