package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Services.DashboardService;
import java.util.HashMap;

/**
 * Controller pentru dashboard
 */
public class DashboardController {
    @FXML
    private Label totalUsers;
    @FXML
    private Label totalHikes;
    @FXML
    private Label totalTrails;
    @FXML
    private AreaChart hikesChart;
    @FXML
    private AreaChart hikesByTrail;
    private DashboardService dashboardService;

    /**
     * Initializare UI
     * Se actualizeaza datele despre numar total de users, hikes, trails
     * Se afiseaza charts cu datele despre numarul de drumetii per ani si de numar de drumetii aferente traseelor
     */
    public void initialize() {
        this.dashboardService = App.getContext().getDashboardService();
        System.out.println("TOTAL USERS: " + dashboardService.getUsersCount());
        totalUsers.setText(Integer.toString(dashboardService.getUsersCount()));
        totalHikes.setText(Integer.toString(dashboardService.getTotalHikesCount()));
        totalTrails.setText(Integer.toString(dashboardService.getTotalTrailsCount()));

        HashMap<Integer, Integer> hikesByYears = App.getContext().getHikeService().getTotalHikesByYears();
        System.out.println("HASH MAP");

        XYChart.Series<String, Integer> series = new XYChart.Series<>();
        series.setName("Hikes Count Per Year");

        hikesByYears.forEach((year, count) -> {
            series.getData().add(new XYChart.Data<>(year.toString(), count));
        });

        hikesChart.getData().add(series);

        HashMap<String, Integer> hikesPerTrail = App.getContext().getTrailService().getHikesPerTrail();
        XYChart.Series<String, Integer> series1 = new XYChart.Series<>();

        hikesPerTrail.forEach((trail,count)-> {
            String trailName = truncateText(trail, 15);
            series1.getData().add(new XYChart.Data<>(trailName, count));
        });
        series1.setName("Hikes Count Per Trail");
        System.out.println("HIKES PER TRAIL");
        System.out.println(hikesPerTrail);
        hikesByTrail.getData().add(series1);
    }

    /**
     * Truncheaza un string
     * @param text string ul care trebuie trunchiar
     * @param maxLength lungimea maxima pe care o poate avea
     * @return truncheaza stringul daca depaseste limita
     */
    private String truncateText(String text, int maxLength) {
        if (text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength) + "...";
    }

}
