package org.hotea.proiectjava.trekit.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Cells.HikeListCell;
import org.hotea.proiectjava.trekit.Cells.TrailListCell;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.Location;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Services.GeocodingService;
import org.hotea.proiectjava.trekit.Services.TrailService;

import java.util.List;

public class TrailsController {
    @FXML
    private ListView trailsList;
    @FXML
    private TextField searchTerm;
    @FXML
    private Label noResults;
    private TrailService trailService;
    //    private GeocodingService geoCode;
    private List<Trail> trails;
    private ObservableList trailsObs;

    public void initialize() {
        this.trailService = App.getContext().getTrailService();
        System.out.println("TRAILS: " + trails);
//        this.geoCode=App.getContext().getGeocodingService();
        noResults.setManaged(false);
        searchTerm.setPadding(new Insets(0, 5, 0, 20));
        searchTerm.setPromptText("Search Trail...");
        trails = App.getContext().getTrails();
        System.out.println("TRAILS IN INIT: " + trails.size());
        trailsObs = FXCollections.observableArrayList(trails);
        trailsObs.setAll(trails);
        trailsList.setItems(trailsObs);
        trailsList.setCellFactory(cell -> new TrailListCell());
        trailsList.setCellFactory(cell->new TrailListCell());


    }

    public void searchTrail() {
//        noResults.setVisible(false);

        String searchedTerm = searchTerm.getText().toLowerCase();
        trailsObs.clear();
        for (Trail trail : trails) {

            if (trail.getName().toLowerCase().contains(searchedTerm)) {
                trailsObs.add(trail);
            } else if (trail.getRegionString().toLowerCase().contains(searchedTerm)) {
                trailsObs.add(trail);
            }
        }
        if (trailsObs.size() == 0) noResults.setManaged(true);
        else noResults.setVisible(false);
        trailsList.setItems(trailsObs);

    }
}
