package org.hotea.proiectjava.trekit.Services;

import javafx.scene.image.Image;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Models.Difficulty;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.ImageDB;
import org.hotea.proiectjava.trekit.Repository.DifficultyRepository;
import org.hotea.proiectjava.trekit.Repository.HikeRepository;
import org.hotea.proiectjava.trekit.Repository.ImageRepository;

import java.util.List;

/**
 * Service pentru hike
 */
public class  HikeService {
    private final HikeRepository hikeRepository;
    public HikeService(HikeRepository hikeRepository) {
        this.hikeRepository = hikeRepository;
    }


    public List<Hike> getUserHikes() {
        return hikeRepository.getHikes();
    }

    public List<Hike> getHikesWithoutImages(){
        return hikeRepository.getHikesWithoutImages();
    }

    public List<Hike> getRecentHikes() {
        return hikeRepository.getRecentHikes();
    }

    /**
     * Creeaza un hike
     * @param hike
     * @return
     */
    public int createHike(Hike hike) {
        System.out.println("CREATING HIKE SERVICE");
        int diffId= DifficultyRepository.getDifficultyByName(hike.getDifficulty());
        hike.setDifficulty(new Difficulty(diffId,hike.getDifficulty()));
        int id= hikeRepository.insertHike(hike);
        App.getContext().refreshHikes();
        App.getContext().refreshRecentHikes();
        return id;
    }

    /**
     * Editeaza un hike
     * @param hike
     */
    public void editHike(Hike hike)
    {
        hikeRepository.editHike(hike);
        App.getContext().refreshHikes();
        App.getContext().refreshHikes();
    }

    /**
     * Sterge un hike
     * @param hikeId
     */
    public void deleteHike(int hikeId) {
        hikeRepository.deleteHike(hikeId);
        App.getContext().refreshHikes();
        App.getContext().refreshHikes();
    }
    public Hike getHikeById(int hikeId)
    {
        return hikeRepository.getHikeById(hikeId);
    }
    public void insertImages(List<ImageDB> imageDBS) {
        System.out.println("INSERTING IMAGES AFTER HIKE WAS CREATED");
        for (ImageDB imageDB : imageDBS)
            System.out.println(imageDB);
//        imag.insertImages(imageDBS);
    }
    public List<ImageDB> imagePaths(int hikeId)
    {
       return ImageRepository.getHikeImagePaths(hikeId);
    }
    public void deleteImages(List<ImageDB> images)
    {
        ImageRepository.deleteHikeImages(images);
    }

}
