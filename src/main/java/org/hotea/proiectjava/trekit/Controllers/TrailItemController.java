package org.hotea.proiectjava.trekit.Controllers;

import com.sun.tools.jconsole.JConsoleContext;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Paint;
import javafx.scene.web.WebView;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.DTO.Trail_ImageDTO;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.Location;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Services.TrailService;
import org.hotea.proiectjava.trekit.Utils.TimeFormat;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Map;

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
    private Button btnCreateHikeFromTrail;
    @FXML
    private Label hasHike;
    @FXML
    private FontIcon checked;
    @FXML
    private ImageView trailImage1;
    @FXML
    private ImageView trailImage2;
    @FXML
    private ImageView trailImage3;

    private static TrailService trailService;
    List<Trail_ImageDTO> trailImages;
    private Trail trail;

    public void initialize() {
        this.trailService = App.getContext().getTrailService();
        trailImages= trailService.getTrailImages();
        checked.setVisible(false);
    }

    public void toCreateHike() {
        try {
            HikeFormController.setTrail(trail);
            ContentAreaController.getInstance().changeContent("/Fxml/HikeForm.fxml");
            System.out.println("SENDING THE TRAIL : " + trail);

        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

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

        trailImage2.toFront();
        trailImage1.setImage(null);
        trailImage2.setImage(null);
        trailImage3.setImage(null);
//        Map<Long, List<Trail_ImageDTO>> imagesByTrail =
//                trailImages.stream().collect(Collectors.groupingBy(Trail_ImageDTO::getTrailId));
        System.out.println("TRAIL IMAGE: " + trailImages.size());
//        System.out.println("ALL TRAILS: " + trail);
        for (Trail_ImageDTO dto : trailImages) {
            if (dto.getTrailId() == trail.getId() || dto.getImagePath().contains(trail.getName())) {

                Image image = new Image(
                        getClass().getResourceAsStream(dto.getImagePath())
                );

                if (trailImage1.getImage() == null) {
                    trailImage1.setImage(image);
                } else if (trailImage2.getImage() == null) {
                    trailImage2.setImage(image);
                } else if (trailImage3.getImage() == null) {
                    trailImage3.setImage(image);
                    break;
                }
            }
        }

    }
}
