package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.ImageDB;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Services.HikeService;
import org.hotea.proiectjava.trekit.Utils.TimeFormat;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Controller pentru o drumeție dintr-o listă
 */
public class HikeItemController {
    @FXML
    private Label hikeTitle;
    @FXML
    private Label hikeLocation;
    @FXML
    private Label hikeDuration;
    @FXML
    private Label hikeDate;
    @FXML
    private Label hikeDistance;
    @FXML
    private ImageView hikeImage;
    @FXML
    private Button btnAddNote;

    @FXML
    private Label difficultyLevel;

    @FXML
    private Button btnDeleteHike;

    @FXML
    private Label completedLevel;
    @FXML
    private ProgressBar trailProgress;
    @FXML
    private Button editHike;

    private Hike hike;
    private HikeService hikeService;

    public void initialize() {
        this.hikeService = App.getContext().getHikeService();
    }

    /**
     * Initializeaza elementul de hike cu valorile necesare
     *
     * @param title
     * @param location
     * @param startDate
     * @param endDate
     * @param difficulty
     */
    public void initialize(String title, String location, String startDate, String endDate, String difficulty) {
        this.hikeService = App.getContext().getHikeService();
        System.out.println("CONTROLLLLLLLLER");
        hikeTitle.setText(title);
        hikeLocation.setText(location);
        hikeDate.setText(startDate + " - " + endDate);
        difficultyLevel.setText(difficulty);
        completedLevel.setManaged(false);
        completedLevel.setVisible(false);
        trailProgress.setManaged(false);
        trailProgress.setVisible(false);
    }

    /**
     * Gestioneaza evenimentul pentru stergerea unui hike
     */
    public void deleteHike() {
        Alert alertDelete = new Alert(Alert.AlertType.CONFIRMATION);
        alertDelete.setTitle("DELETE THIS?");
        alertDelete.setHeaderText("ARE YOU SURE THAT YOU WANT TO DELETE?");
        Optional<ButtonType> result = alertDelete.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            hikeService.deleteHike(hike.getHikeId());
            App.getContext().refreshHikes();
            App.getContext().refreshHikes();
            App.getContext().userHikesController().refreshHikes();
            System.out.println("HIKE DELETED");
        }
    }

    /**
     * Actualizeaza datele, modificând UI ul
     *
     * @param hike
     */
    public void setHikeInfo(Hike hike) {
        completedLevel.setVisible(false);
        trailProgress.setManaged(false);
        trailProgress.setVisible(false);
        System.out.println("HIKEE : " + hike);
        System.out.println("HIKE DIFF: " + hike.getDifficulty());
        hikeTitle.setText(hike.getTitle());
        hikeLocation.setText(hike.getLocation());
        hikeDate.setText(hike.getStartDate() + " - " + hike.getEndDate());
        hikeDistance.setText("Distance: " + hike.getDistance() + " Km");
        System.out.println("HIKE IN LINE 86: " + hike.getMainImagePath());
        if (hike.getMainImagePath() != "")
            hikeImage.setImage(new Image(hike.getMainImagePath()));
        difficultyLevel.setText(hike.getDifficulty());
        String difficulty = difficultyLevel.getText();

        hikeDuration.setText("Duration: " + TimeFormat.fromSecondsToDuration(hike.getDuration()));
        if (difficulty.equals("Easy")) difficultyLevel.setStyle("-fx-text-fill: green");
        else if (difficulty.equals("Medium")) difficultyLevel.setStyle("-fx-text-fill: #c6c600");
        else if (difficulty.equals("Challenging")) difficultyLevel.setStyle("-fx-text-fill: orange");
        else if (difficulty.equals("Hard")) difficultyLevel.setStyle("-fx-text-fill: red");
        this.hike = hike;
        if (hike.getTrailId() != 0) {
            completedLevel.setVisible(true);
            Trail trail = App.getContext().getTrailService().getTrailById(hike.getTrailId());
            System.out.println("TRAIL GASIT :  " + trail + hike.getTrailId());
            if (trail != null) {
                System.out.println("TRAIL VALID : " + trail);
                trailProgress.setManaged(true);
                trailProgress.setVisible(true);
                trailProgress.setProgress((double) hike.getDistance() / trail.getLength());
                System.out.println("TRAIL PROGRESS: " + trailProgress.getProgress());
            }
        }


    }

    /**
     * Metoda care schimba scena la scena aferenta adaugarii unei notite
     */
    public void toAddNote() {
        try {
            ContentAreaController.getInstance().changeContent("/Fxml/AddNoteForm.fxml");
            AddNoteFormController.setHikeId(hike.getHikeId());
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Metoda care schimba scena la cea aferenta listei de notite a unei drumetii
     */
    public void toViewNotes() {
        try {
            HikeNotesController.setHikeID(hike.getHikeId());

            ContentAreaController.getInstance().changeContent("/Fxml/HikeNotes.fxml");

        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Schimba scena la form ul de editate a unei drumetii
     */
    public void toEditHike() {
        try {
            HikeFormController.setEditHike(hike);
            System.out.println("HIKE TO EDIT: " + hike);
            HikeFormController.setTrail(App.getContext().getTrailService().getTrailById(hike.getTrailId()));
            getHikeImages();
            ContentAreaController.getInstance().changeContent("/Fxml/HikeForm.fxml");
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    public void getHikeImages(){
        List<ImageDB> imagePaths= hikeService.imagePaths(hike.getHikeId());
         HikeFormController.setHikeImages(imagePaths);

    }

}
