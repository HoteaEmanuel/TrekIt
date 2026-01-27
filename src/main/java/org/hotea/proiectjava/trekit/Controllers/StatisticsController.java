package org.hotea.proiectjava.trekit.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.*;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Services.HikeService;
import org.hotea.proiectjava.trekit.Utils.HikesUtils;

import java.time.Year;
import java.util.Collection;
import java.util.List;

/**
 * Controller pentru pagina de statistici
 * Afiseaza charts cu statistici despre drumetii
 */
public class StatisticsController {
    @FXML
    private BarChart chartDistances;
    @FXML
    private BarChart chartDifficulty;
    @FXML
    private Label hikesCount;
    @FXML
    private Label hikesLabel;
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
    @FXML
    private ChoiceBox periodPicker;
    @FXML
    private ComboBox yearPicker;
    private HikeService hikeService;
    private List<Hike> hikesList;

    /**
     * Initilizarea UI cu date
     */
    public void initialize() {
        this.hikeService = App.getContext().getHikeService();
        int currentYear=Year.now().getValue();
        int year=hikeService.getEarliestHikeYear();
        System.out.println("EARLIEST YEAR: " + year);
        for(int i = currentYear;i>=year;i--)
            yearPicker.getItems().add(i);
        yearPicker.setValue("By year");


        periodPicker.setValue("All time");
        periodPicker.getItems().addAll( "In the last year", "In the last 2 years", "In the last 5 years", "In the last 10 years", "All time");
        Xaxis.setLabel("Hike    ");
        Xaxis.setTickLabelRotation(-30);
        Xaxis.setStyle("-fx-tick-label-font-size: 8px;");

        Xaxis1.setTickLabelRotation(-30);
        Xaxis1.setStyle("-fx-tick-label-font-size: 8px;");
        distanceAxis.setLabel("Distance (KM)");
        this.hikeService = hikeService;

        double totalDistance = 0;
        XYChart.Series<String, Number> seriesDistance = new XYChart.Series<>();
        XYChart.Series<String, Number> seriesDifficulty = new XYChart.Series<>();
        hikesList = hikeService.getUserHikes();
        for (Hike hike : hikesList) {
            totalDistance += hike.getDistance();
        }
        hikesCount.setText(Integer.toString(hikesList.size()));

        // Alegerea anului

        yearPicker.setOnAction(e->{
            hikesList=hikeService.getHikesByYear((Integer) yearPicker.getValue());
            hikesLabel.setText("Hikes in " + yearPicker.getValue() + ": ");
            hikesCount.setText(Integer.toString(hikesList.size()));
            recalc(seriesDistance,seriesDifficulty);
        });

        // Alegerea unei perioade

        periodPicker.setOnAction(e -> {
            int years = 0;
            Object picked=periodPicker.getValue();
            if (picked.equals("All time")) {
                System.out.println("TEST AICI?");
                hikesLabel.setText("Total hikes: ");
            }
            if (picked.equals("All time")) {
                hikesList = hikeService.getUserHikes();
            } else if (picked.equals("In the last year")) {
                hikesLabel.setText("Hikes in the last year: ");
                years = 1;
            } else if (picked.equals("In the last 2 years")) {
                hikesLabel.setText("Hikes in the last 2 years: ");
                years = 2;
            } else if (picked.equals("In the last 5 years")) {
                hikesLabel.setText("Hikes in the last 5 years: ");
                years = 5;
            } else if (picked.equals("In the last 10 years")) {
                hikesLabel.setText("Hikes in the last 10 years: ");
                years = 10;
            }

            if (years != 0) {
                hikesList = hikeService.getHikesInPeriodYears(years);
            } else {
                hikesList = hikeService.getUserHikes();
            }
            hikesCount.setText(Integer.toString(hikesList.size()));
            recalc(seriesDistance,seriesDifficulty);


            System.out.println("HIKES BASED ON PERIOD: " + years + "YEARS : " + "HIKES COUNT:  " + hikesList.size() + hikesList);
        });
        distanceCompleted.setText(Double.toString(totalDistance) + " Km");
        for (Hike hike : hikesList) {
            seriesDistance.getData().add(new XYChart.Data<>(hike.getTitle(), hike.getDistance()));
        }


        chartDistances.getData().setAll(seriesDistance);

        seriesDifficulty.setName("Graphic Difficulty Level");

        for (Hike hike : hikesList) {
            seriesDifficulty.getData().add(new XYChart.Data<>(hike.getTitle(), HikesUtils.convertDifficultyToNumber(hike.getDifficulty())));

        }
        seriesDifficulty.setName("Grafic grad de dificultate hike uri");
        difficultyAxis.setLabel("Difficulty Level");
        Xaxis1.setLabel("Hike");
        chartDifficulty.getData().setAll(seriesDifficulty);

    }

    /**
     * Reface chart urile cu datele filtrare
     * Actualizare date din charts
     * @param seriesDistance
     * @param seriesDifficulty
     */
    public void recalc(XYChart.Series<String, Number> seriesDistance, XYChart.Series<String, Number> seriesDifficulty)
    {
        seriesDistance.getData().clear();
        seriesDifficulty.getData().clear();
        chartDifficulty.getData().clear();
        chartDistances.getData().clear();
        ObservableList<XYChart.Data<String, Number>> data = FXCollections.observableArrayList();
        ObservableList<XYChart.Data<String, Number>> data1 = FXCollections.observableArrayList();
        double distance = 0;
        for (Hike hike : hikesList) {
            data.add(new XYChart.Data<>(hike.getTitle(), hike.getDistance()));
            data1.add(new XYChart.Data<>(hike.getTitle(), HikesUtils.convertDifficultyToNumber(hike.getDifficulty())));
            distance += hike.getDistance();
        }
        distanceCompleted.setText(Double.toString(distance) + " Km");
        seriesDistance.getData().setAll(data);
        seriesDifficulty.getData().setAll(data1);

        chartDistances.getData().setAll(seriesDistance);
        chartDifficulty.getData().setAll(seriesDifficulty);
    }
}
