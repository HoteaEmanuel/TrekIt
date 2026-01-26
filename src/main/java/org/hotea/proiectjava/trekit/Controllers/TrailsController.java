package org.hotea.proiectjava.trekit.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Cells.TrailListCell;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Services.TrailService;

import java.util.List;

/**
 * Controller pentru  trasee
 */
public class TrailsController {
    @FXML
    private ListView trailsList;
    @FXML
    private TextField searchTerm;
    @FXML
    private Label noResults;
    @FXML
    private ComboBox areaFilter;
    @FXML
    private ComboBox distanceFilter;
    private TrailService trailService;
    //    private GeocodingService geoCode;
    private static List<Trail> trails;
    private static ObservableList trailsObs;

    public void initialize() {
        this.trailService = App.getContext().getTrailService();
        areaFilter.setValue("Location");
        List<String> locations=trailService.getTrailLocations();
        for(String location:locations)
            areaFilter.getItems().add(location);
        areaFilter.setOnAction(e->{
            trails=trailService.getTrailsByLocation((String) areaFilter.getValue());
            trailsObs.clear();
            if(trails!=null)
            trailsObs.setAll(trails);
            else trailsObs.clear();

            trailsList.refresh();
        });
        distanceFilter.setValue("Distance ( KM )");
        distanceFilter.getItems().add("0-5");
        distanceFilter.getItems().add("6-10");
        distanceFilter.getItems().add("11-20");
        distanceFilter.getItems().add("21+");
        distanceFilter.setOnAction(e->{
            String distance=(String) distanceFilter.getValue();
            if(distance.equals("0-5")) trails=trailService.getTrailsByDistanceInterval(0,5);
            else if(distance.equals("6-10")) trails=trailService.getTrailsByDistanceInterval(6,11);
            else if(distance.equals("11-20")) trails=trailService.getTrailsByDistanceInterval(11,20);
            else trails=trailService.getTrailsByDistanceInterval(20,100000);

            trailsObs.clear();
            trailsObs.setAll(trails);
            trailsList.refresh();
        });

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

    /**
     * Cautarea unui traseu dupa nume
     */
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

    public static void setTrails()
    {
        trails=App.getContext().getTrails();
    }
    public static ObservableList getTrailsObs(){
        trailsObs.setAll(trails);
        return trailsObs;
    }
}
