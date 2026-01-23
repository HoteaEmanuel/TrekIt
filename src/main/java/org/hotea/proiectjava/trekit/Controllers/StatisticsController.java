package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Services.HikeService;
import org.hotea.proiectjava.trekit.Utils.HikesUtils;

import java.util.List;

/**
 * Controller pentru pagina de statistici
 */
public class StatisticsController {
    @FXML
    private BarChart chartDistances;
    @FXML
    private BarChart chartDifficulty;
    @FXML
    private Label totalHikes;
    @FXML
    private Label distanceCompleted;
    @FXML
    private CategoryAxis Xaxis;
    @FXML
    private NumberAxis distanceAxis;
    @FXML
    private CategoryAxis Xaxis1;
    @FXML
    private NumberAxis difficultyAxis;
    private HikeService hikeService;

    public void initialize() {
        this.hikeService = App.getContext().getHikeService();
        Xaxis.setLabel("Hikes");
        Xaxis.setTickLabelRotation(-30);
        Xaxis.setStyle("-fx-tick-label-font-size: 8px;");

        Xaxis1.setTickLabelRotation(-30);
        Xaxis1.setStyle("-fx-tick-label-font-size: 8px;");
        distanceAxis.setLabel("Distance (KM)");
        this.hikeService = hikeService;
        XYChart.Series<String, Number> series = new XYChart.Series<>();

//        series.setName("Produse");

//        series.setName("Grafic distante hike uri");
//        series.getData().add(new XYChart.Data<>("A", 10));
//        series.getData().add(new XYChart.Data<>("B", 25));
        List<Hike> hikesList = hikeService.getUserHikes();
        totalHikes.setText(Integer.toString(hikesList.size()));
        double totalDistance = 0;
        for (Hike hike : hikesList) {
            totalDistance += hike.getDistance();
        }
        distanceCompleted.setText(Double.toString(totalDistance) + " Km");
        for (Hike hike : hikesList) {
            series.getData().add(new XYChart.Data<>(hike.getTitle(), hike.getDistance()));
        }


        chartDistances.getData().add(series);
        XYChart.Series<String, Number> series1 = new XYChart.Series<>();
        series1.setName("Graphic Difficulty Level");

        for (Hike hike : hikesList) {
            series1.getData().add(new XYChart.Data<>(hike.getTitle(), HikesUtils.convertDifficultyToNumber(hike.getDifficulty())));

        }
        series1.setName("Grafic grad de dificultate hike uri");
        difficultyAxis.setLabel("Difficulty Level");
        Xaxis1.setLabel("Hike");
        chartDifficulty.getData().add(series1);

    }
}
