package org.hotea.proiectjava.trekit.Services;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Controllers.TrailsController;
import org.hotea.proiectjava.trekit.DTO.ImageDB;
import org.hotea.proiectjava.trekit.Models.Region;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Repository.ImageRepository;
import org.hotea.proiectjava.trekit.Repository.TrailRepository;

import java.util.HashMap;
import java.util.List;

/**
 * Service pentru trail
 * Opereaza cu repositoriul aferent pentru logica aferenta lucrului cu trasee
 */
public class TrailService {
    private final TrailRepository trailRepository;
    private final ImageRepository imageRepository;
    public TrailService(TrailRepository trailRepository,ImageRepository imageRepository)
    {
        this.trailRepository=trailRepository;
        this.imageRepository=imageRepository;
    }

    /**
     * Returneaza toate traseele disponibile
     * @return
     */
    public List<Trail> getAllTrails()
    {
        return trailRepository.getAllTrails();
    }

    /**
     * Returneaza un traseu dupa un id
     * @param id
     * @return
     */
    public Trail getTrailById(int id){
        return trailRepository.getTrailById(id);
    }

    /**
     * Returneaza toate regiunile/locatiile din trasee
     * @return lista de entitatii de tip Region
     */
    public List<Region> getTrailRegions()
    {
        return trailRepository.getTrailRegions();
    }

    /**
     * Creeaza un traseu, apeleaza metoda de inserare din repository
     * @param trail
     * @return
     */
    public int createTrail(Trail trail)
    {
       int generatedId= trailRepository.insertTrail(trail);
        App.getContext().refreshTrails();
        return generatedId;
    }

    /**
     * Stergerea unui traseu dupa id
     * @param trailId - id ul traseului care urmeaza sa fie sters
     */
    public void deleteTrail(int trailId)
    {
        trailRepository.deleteTrail(trailId);
    }

    /**
     * Editarea unui traseu deja existent in BD
     * @param trail - traseul de editat
     */
    public void editTrail(Trail trail){
        trailRepository.editTrail(trail);
        App.getContext().refreshTrails();
        TrailsController.setTrails();
    }

    /**
     * Returneaza numarul de drumetii corespondente unui trail
     * @return
     */
    public HashMap<String,Integer> getHikesPerTrail(){
        return trailRepository.getHikesPerTrail();
    }

    /**
     * Returneaza o valoarea booleana corespondenta daca userul a explorat un trail anume
     * @param trailId id trailului
     * @return
     */
    public boolean checkUserExploredTrail(int trailId)
    {
        return trailRepository.checkUserExploredTrail(trailId);
    }

    /**
     * Retureneaza lista cu caile imaginilor aferente tuturor traseelor
     * @return
     */
    public  List<ImageDB> getAllTrailImages()
    {
        return trailRepository.getAllTrailImages();
    }

    /**
     * Returneaza lista cu caile imaginilor aferente unui traseu
     * @param trail_id - id ul traseului
     * @return
     */
    public List<ImageDB> getTrailImages(int trail_id){
        return trailRepository.getTrailImages(trail_id);
    }

    /**
     * Returneaza toate regiunile/locatiile aferente traseelor, doar numele acestora
     * @return
     */
    public List<String> getTrailLocations(){
        return trailRepository.getTrailsLocation();
    }

    /**
     * Returneaza lista tutoror traseelor corespunzatoare unei regiuni/locatii
     * @param location - locatia dupa care se cauta
     * @return
     */
    public List<Trail> getTrailsByLocation(String location)
    {
        return trailRepository.getTrailsByLocation(location);
    }

    /**
     * Returneaza lista de trasee care au lungimea intr un interval [dist1,dist2]
     * @param dist1
     * @param dist2
     * @return
     */
    public List<Trail> getTrailsByDistanceInterval(int dist1,int dist2)
    {
        return trailRepository.getTrailsByDistance(dist1,dist2);
    }

    /**
     * Creearea unei noi regiuni
     * @param region
     * @return
     */
    public int createRegion(String region)
    {
       return trailRepository.createRegion(region);
    }

    /**
     * Inserarea de imagini aferente unui traseu
     * @param imageDBS
     */
    public void insertImages(List<ImageDB> imageDBS) {
        System.out.println("INSERTING IMAGES AFTER HIKE WAS CREATED");
        for (ImageDB imageDB : imageDBS)
            System.out.println(imageDB);
        imageRepository.insertTrailImages(imageDBS);
    }

    /**
     * Sterge imaginile aferente unui traseu
     * @param imageDBS
     */
    public void deleteImages(List<ImageDB> imageDBS)
    {
        imageRepository.deleteTrailImages(imageDBS);
    }
}
