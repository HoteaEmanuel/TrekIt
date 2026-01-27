package org.hotea.proiectjava.trekit.Context;

import javafx.scene.web.WebView;
import org.hotea.proiectjava.trekit.Controllers.UserHikesController;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.Note;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Models.User;
import org.hotea.proiectjava.trekit.Repository.*;
import org.hotea.proiectjava.trekit.Services.*;

import java.awt.*;
import java.util.List;

/**
 * Clasă care se ocupă cu transmiterea contextului aplicației la cine are nevoie: services, repos, liste de entitatii, user
 * Inițializează services, repositories, lista de drumeții, de trails , userul curent
 */
public class Context {
    private final AuthService authService;
    private final TrailService trailService;
    private final HikeService hikeService;
    private final NoteService noteService;
    private final DashboardService dashboardService;
    private User currentUser;
    private List<Hike> allHikes;
    private List<Trail> trails;

    private List<Hike> recentHikes;

    private UserHikesController userHikesController;

    private final TrailRepository trailRepository;
    private final HikeRepository hikeRepository;
    private final NoteRepository noteRepository;
    private final AuthRepository authRepository;
    private final DifficultyRepository difficultyRepository;
    private final ImageRepository imageRepository;
    private final DashboardRepository dashboardRepository;

    /**
     * Creează contextul aplicației cu datele necesare
     */
    public Context() {

        trailRepository = new TrailRepository();
        hikeRepository = new HikeRepository();
        noteRepository = new NoteRepository();
        authRepository = new AuthRepository();
        difficultyRepository = new DifficultyRepository();
        imageRepository = new ImageRepository();
        dashboardRepository = new DashboardRepository();

        authService = new AuthService(authRepository);
        trailService = new TrailService(trailRepository, imageRepository);
        hikeService = new HikeService(hikeRepository, imageRepository);
        noteService = new NoteService(noteRepository);
        dashboardService = new DashboardService(dashboardRepository);
        if (currentUser != null)
            allHikes = hikeService.getUserHikes();

        trails = trailService.getAllTrails();

        userHikesController = new UserHikesController();


    }

    public ImageRepository getImageRepository() {
        return imageRepository;
    }

    public DifficultyRepository getDifficultyRepository() {
        return difficultyRepository;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public TrailService getTrailService() {
        return trailService;
    }

    public HikeService getHikeService() {
        return hikeService;
    }

    public NoteService getNoteService() {
        return noteService;
    }

    public AuthService getAuthService() {
        return authService;
    }

    public DashboardService getDashboardService() {
        return dashboardService;
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        if (user != null) {
            this.allHikes = hikeService.getUserHikes();
            this.recentHikes = hikeService.getRecentHikes();
        }
    }

    public List<Hike> getAllHikes() {
        return allHikes;
    }

    public List<Hike> getRecentHikes() {
        return recentHikes;
    }

    public List<Trail> getTrails() {
        return trails;
    }

    public UserHikesController userHikesController() {
        return userHikesController;
    }

    /**
     * Actualizarea listei de drumeții la creare, ștergere sau editare de drumeție
     */
    public void refreshHikes() {
        this.allHikes = hikeService.getUserHikes();
    }

    /**
     * Actualizarea listei listei de drumeții recente la creare, ștergere sau editare de drumeție
     */
    public void refreshRecentHikes() {
        this.recentHikes = hikeService.getRecentHikes();
    }

    public void refreshTrails() {
        this.trails = trailService.getAllTrails();
    }


}

