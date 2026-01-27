package TestareServices;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Context.Context;
import org.hotea.proiectjava.trekit.Models.Difficulty;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.User;
import org.hotea.proiectjava.trekit.Repository.AuthRepository;
import org.hotea.proiectjava.trekit.Repository.HikeRepository;
import org.hotea.proiectjava.trekit.Repository.ImageRepository;
import org.hotea.proiectjava.trekit.Services.AuthService;
import org.hotea.proiectjava.trekit.Services.HikeService;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HikeServiceTest {
    @DisplayName("Testare creare hike")
    @Test
     void TestCreareHike() {
        Context context = new Context();
        App.setContext(context);
        HikeRepository hikeRepository = new HikeRepository();
        ImageRepository imageRepository= new ImageRepository();
        HikeService hikeService = new HikeService(hikeRepository,imageRepository);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        Hike hike = new Hike("Drumetie Ignis", "Muntii Ignis - Maramures", 20, 20000, LocalDate.now(), LocalDate.now(), new Difficulty(2,"Medium"));

        hikeService.createHike(hike);
        assertEquals(true, checkHikeExists(hike));
    }

    @DisplayName("Testare stergere hike")
    @Test
     void TestDeleteHike() {
        Context context = new Context();
        App.setContext(context);
        HikeRepository hikeRepository = new HikeRepository();
        ImageRepository imageRepository=new ImageRepository();
        HikeService hikeService = new HikeService(hikeRepository,imageRepository);
        User user=new User(8);
        App.getContext().setCurrentUser(user);
        Hike hike=hikeRepository.getHikeById(53);
        hikeService.deleteHike(53);
        assertEquals(false,checkHikeExists(hike));
    }
    @DisplayName("Testare Edit Hike")
    @Test
     void TestEditHike(){
        Context context = new Context();
        App.setContext(context);
        HikeRepository hikeRepository = new HikeRepository();
        ImageRepository imageRepository=new ImageRepository();
        HikeService hikeService = new HikeService(hikeRepository,imageRepository);
        User user=new User(8);
        App.getContext().setCurrentUser(user);
        Hike hike=hikeRepository.getHikeById(55);
        hike.setDifficulty(new Difficulty(1,"Easy"));
        hike.setDuration(10000);
        hikeService.editHike(hike);
        Hike hikeEdited=hikeRepository.getHikeById(55);
        System.out.println("EDITED???");
        System.out.println(hikeEdited);
        assertTrue(hikeEdited.getDifficulty().equals("Easy") && hikeEdited.getDuration()==10000);
    }
    public boolean checkHikeExists(Hike hike) {
        for (Hike hikey : App.getContext().getAllHikes()) {
            if (hikey.equals(hike)) return true;
        }
        return false;
    }

    @DisplayName("Testare numar user hikes")
    @Test
     void TestListareUserHikesNumber() {
        Context context = new Context();
        App.setContext(context);
        HikeRepository hikeRepository = new HikeRepository();
        ImageRepository imageRepository=new ImageRepository();
        HikeService hikeService = new HikeService(hikeRepository,imageRepository);
        User user = new User(8);
        App.getContext().setCurrentUser(user);
        List<Hike> hikes = hikeService.getHikesWithoutImages();
        assertEquals(4, hikes.size());

    }

}
