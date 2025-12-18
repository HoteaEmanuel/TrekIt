package TestareModels;

import org.hotea.proiectjava.trekit.Models.Trail;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TrailModelTest {
    @DisplayName("Testare Trail Model")
    @Test
    public void TestCreareTrail(){
        Trail trail=new Trail(15,"Sfinxul",50,7200,"Bucegi","Easy");
        assertEquals(15,trail.getId());
        assertEquals("Sfinxul",trail.getName());
        assertEquals(50,trail.getLength());
        assertEquals(7200,trail.getDuration());
        assertEquals("Bucegi",trail.getRegion());
        assertEquals("Easy",trail.getDifficulty());
    }
}
