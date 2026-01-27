package org.hotea.proiectjava.trekit.Services;

import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Controllers.UserHikesController;
import org.hotea.proiectjava.trekit.Models.Difficulty;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.DTO.ImageDB;
import org.hotea.proiectjava.trekit.Repository.DifficultyRepository;
import org.hotea.proiectjava.trekit.Repository.HikeRepository;
import org.hotea.proiectjava.trekit.Repository.ImageRepository;

import java.util.HashMap;
import java.util.List;

/**
 * Service pentru hike
 * Se ocupa cu logica de business a operatiilor cu drumetii
 */
public class HikeService {
    private final HikeRepository hikeRepository;
    private final ImageRepository imageRepository;

    public HikeService(HikeRepository hikeRepository,ImageRepository imageRepository) {
        this.hikeRepository = hikeRepository;
        this.imageRepository=imageRepository;
    }

    /**
     * Returneaza lista de drumetii a userului
     * Apeleaza metoda aferenta repositoryului
     * @return
     */
    public List<Hike> getUserHikes() {
        return hikeRepository.getHikes();
    }

    /**
     * Returneaza lista de drumetii fara caile spre imagini
     * Apeleaza metoda aferente din repository
     * @return
     */
    public List<Hike> getHikesWithoutImages() {
        return hikeRepository.getHikesWithoutImages();
    }

    /**
     * Returneaza lista de drumetii recente
     * Apeleaza metoda aferenta din repository
     * @return
     */
    public List<Hike> getRecentHikes() {
        return hikeRepository.getRecentHikes();
    }
    /**
     * Returneaza lista de drumetii din ultimii *years* ani
     * Apeleaza metoda aferenta din repository
     * @return
     */
    public List<Hike> getHikesInPeriodYears(int years) {
        return hikeRepository.getHikesInPeriodYears(years);
    }

    /**
     * Creeaza un hike
     *
     * @param hike
     * @return
     */
    public int createHike(Hike hike) {
        System.out.println("CREATING HIKE SERVICE");
        int diffId = DifficultyRepository.getDifficultyByName(hike.getDifficulty());
        hike.setDifficulty(new Difficulty(diffId, hike.getDifficulty()));
        int id = hikeRepository.insertHike(hike);
        App.getContext().refreshHikes();
        App.getContext().refreshRecentHikes();
        return id;
    }

    /**
     * Editeaza un hike apeland metoda din repository
     *
     * @param hike
     */
    public void editHike(Hike hike) {
        int diffId = DifficultyRepository.getDifficultyByName(hike.getDifficulty());
        hike.setDifficulty(new Difficulty(diffId, hike.getDifficulty()));
        hikeRepository.editHike(hike);
        App.getContext().refreshHikes();
        App.getContext().refreshHikes();
    }

    /**
     * Sterge un hike apeleand o metoda din repository
     *
     * @param hikeId
     */
    public void deleteHike(int hikeId) {
        hikeRepository.deleteHike(hikeId);
        UserHikesController.refreshHikes();
        App.getContext().refreshHikes();
        App.getContext().refreshHikes();
    }

    public Hike getHikeById(int hikeId) {
        return hikeRepository.getHikeById(hikeId);
    }

    /**
     * Apeleaza metoda de inserarea de imagini pentru o drumetie
     * @param imageDBS
     */
    public void insertImages(List<ImageDB> imageDBS) {
        System.out.println("INSERTING IMAGES AFTER HIKE WAS CREATED");
        for (ImageDB imageDB : imageDBS)
            System.out.println(imageDB);
        imageRepository.insertHikeImages(imageDBS);
    }

    /**
     * Returneaza cel mai vechi ani a tuturor drumetiilor corespunzatoare unui utilizator
     * Apeleaza metoda aferenta din repository
     * @return
     */
    public int getEarliestHikeYear()
    {
        return hikeRepository.getEarliestHikeYear();
    }

    /**
     * Returneaza lista de drumetii care s-au desfasurat intr un an anume
     * @param year
     * @return
     */
    public List<Hike> getHikesByYear(int year){
        return hikeRepository.getHikesByYear(year);
    }
    public HashMap<Integer,Integer> getTotalHikesByYears(){
        return hikeRepository.getTotalHikesByYears();
    }
    /**
     * Returneaza lista cu caile imaginilor aferente unei drumetii
     * @param hikeId - id ul drumetiei
     * @return
     */
    public List<ImageDB> imagePaths(int hikeId) {
        return imageRepository.getHikeImagePaths(hikeId);
    }

    /**
     * Sterge imaginile aferente unei drumetii transmise
     * @param images - caile imaginilor de sters
     */
    public void deleteImages(List<ImageDB> images) {
        imageRepository.deleteHikeImages(images);
    }

    /**
     * Returneaza cel mai vechi an, al primei drumetii inregistrate in baza de date
     * @return
     */
    public int getOldestHikeYear(){
        return hikeRepository.getOldestHikeYear();
    }

}
