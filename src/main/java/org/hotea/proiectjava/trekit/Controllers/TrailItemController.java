package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Paint;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Services.TrailService;
import org.hotea.proiectjava.trekit.Utils.TimeFormat;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.File;
import java.io.IOException;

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
    private ImageView trailImage;

    private static TrailService trailService;
    private Trail trail;

    public void initialize() {
        this.trailService = App.getContext().getTrailService();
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
        trailTitle.setText(trail.getName());
        trailRegion.setText("Location: " + trail.getRegion());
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
        File folder = new File("src/main/resources/Images/Project_resources");
        File[] files = folder.listFiles();
        for (File file : files) {
            String fileName = file.getName().split("\\.")[0];
//            System.out.println(fileName + " " + trail.getName());
            if (fileName.equals(trail.getName())) {
                System.out.println(fileName + " " + trail.getName());
                Image image = new Image(file.toURI().toString());
                trailImage.setImage(image);
                trailImage.setSmooth(true);

                continue;
            }
        }
    }
}
