package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Paint;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.DTO.Trail_ImageDTO;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.ImageDB;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Services.TrailService;
import org.hotea.proiectjava.trekit.Utils.TimeFormat;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Controller pentru un traseu
 */
public class TrailItemController {
    @FXML
    private Label trailTitle;
    @FXML
    private Label trailRegion;
    @FXML
    private Label trailLength;
    @FXML
    private Label duration;
    @FXML
    private Label difficultyLevel;
    @FXML
    private Label hasHike;
    @FXML
    private FontIcon checked;
    @FXML
    private ImageView trailImage1;
    @FXML
    private Button deleteTrailBtn;
    @FXML
    private Button btnEditTrail;

    private static TrailService trailService;
    List<ImageDB> trailImages;
    private Trail trail;

    public void initialize() {
        this.trailService = App.getContext().getTrailService();
        trailImages = trailService.getAllTrailImages();
//        trailService.getTrailImages(trail.getId());
        if (App.getContext().getCurrentUser().isAdmin() == false) {
            deleteTrailBtn.setManaged(false);
            btnEditTrail.setManaged(false);
        }
        checked.setVisible(false);
    }

    /**
     * Apeleaza serviciul de stergere a unui traseu
     */
    public void deleteTrail() {
        trailService.deleteTrail(trail.getId());
        App.getContext().refreshTrails();
    }

    /**
     * Navigheaza la formul de editare a unui traseu
     */
    public void toEditTrail() {
        try {
            System.out.println("TRAIL HERE: " + trail);
            TrailFormController.setTrail(trail);
            TrailFormController.setTrailImages(trailService.getTrailImages(trail.getId()));
            ContentAreaController.getInstance().changeContent("/Fxml/TrailForm.fxml");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Navigheaza la formul de crearea a unei drumetii corespunzatoare acestui traseu
     */
    public void toCreateHike() {
        try {
            HikeFormController.setTrail(trail);
            ContentAreaController.getInstance().changeContent("/Fxml/HikeForm.fxml");
            System.out.println("SENDING THE TRAIL : " + trail);

        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Seteaza informatiile in UI ale unui traseu
     * @param trail
     */
    public void setTrailInfo(Trail trail) {
        this.trail = trail;
        System.out.println("TRAIL DIN TRAIL INFO : " + trail);
        trailTitle.setText(trail.getName());
        trailRegion.setText("Location: " + trail.getRegion().getRegion());
        String difficulty = trail.getDifficulty();
        if (difficulty.equals("Easy")) difficultyLevel.setStyle("-fx-text-fill: green");
        else if (difficulty.equals("Medium")) difficultyLevel.setStyle("-fx-text-fill: #c6c600");
        else if (difficulty.equals("Challenging")) difficultyLevel.setStyle("-fx-text-fill: orange");
        else if (difficulty.equals("Hard")) difficultyLevel.setStyle("-fx-text-fill: red");
        difficultyLevel.setText(difficulty);
        duration.setText("Duration: " + TimeFormat.fromSecondsToDuration(trail.getDuration()));
        trailLength.setText("Length: " + Double.toString(trail.getLength()) + " Km");
        for (Hike hike : App.getContext().getAllHikes()) {
            if (hike.getTrailId() == trail.getId()) {
                checked.setVisible(true);
                checked.setIconColor(Paint.valueOf("Green"));
                hasHike.setVisible(true);
                hasHike.setText("Explored");
                hasHike.setStyle("-fx-text-fill: green");
            }
        }

        trailImage1.setImage(null);
//        Map<Long, List<Trail_ImageDTO>> imagesByTrail =
//                trailImages.stream().collect(Collectors.groupingBy(Trail_ImageDTO::getTrailId));
        System.out.println("TRAIL IMAGE: " + trailImages.size());
//        System.out.println("ALL TRAILS: " + trail);
        System.out.println("TRAIL IMAGES: " + trailImages);
        for (ImageDB dto : trailImages) {
            if (dto.getEntityId() == trail.getId() || dto.getPath().contains(trail.getName())) {

                File imageFile = new File(dto.getPath());
                if (imageFile.exists()) {
                    Image image = new Image(imageFile.toURI().toString());
                    if (trailImage1.getImage() == null) {
                        trailImage1.setImage(image);
                    }
                } else {
                    System.out.println("Imaginea nu există: " + dto.getPath());
                }


            }
        }

    }
}
