package org.hotea.proiectjava.trekit.Services;

import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Repository.TrailRepository;

import java.util.List;

/**
 * Service pentru trail
 */
public class TrailService {
    private final TrailRepository trailRepository;
    public TrailService(TrailRepository trailRepository)
    {
        this.trailRepository=trailRepository;
    }
    public List<Trail> getAllTrails()
    {
        return trailRepository.getAllTrails();
    }
    public Trail getTrailById(int id){
        return trailRepository.getTrailById(id);
    }
    public void createTrail(Trail trail)
    {
        trailRepository.insertTrail(trail);
    }
}
