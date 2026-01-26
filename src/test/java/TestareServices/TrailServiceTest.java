package TestareServices;

import org.checkerframework.checker.units.qual.C;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Context.Context;
import org.hotea.proiectjava.trekit.Models.Difficulty;
import org.hotea.proiectjava.trekit.Models.Note;
import org.hotea.proiectjava.trekit.Models.Region;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Repository.ImageRepository;
import org.hotea.proiectjava.trekit.Repository.TrailRepository;
import org.hotea.proiectjava.trekit.Services.TrailService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TrailServiceTest {
    @Test
     void TestTrailServiceCreate(){
        Context context= new Context();
        App.setContext(context);
        TrailRepository trailRepository=new TrailRepository();
        ImageRepository imageRepository=new ImageRepository();
        TrailService trailService=new TrailService(trailRepository,imageRepository);
        Region region=new Region(1,"Făgăraș");
        Difficulty difficulty=new Difficulty(1,"Easy");


        Trail trail=new Trail("Dolomites",30,36000,region,difficulty);
        trailService.createTrail(trail);
        assertTrue(checkTrailExists(trail));
    }
    public boolean checkTrailExists(Trail testTrail){
        for(Trail trail: App.getContext().getTrails())
        {
            if(trail.equals(testTrail)) return true;
        }
        return false;
    }
}
