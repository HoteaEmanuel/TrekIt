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

import java.util.ArrayList;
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
    private static List<Trail> trails;
    private static ObservableList trailsObs;

    /**
     * Initializarea datelor din UI
     */
    public void initialize() {
        this.trailService = App.getContext().getTrailService();
        areaFilter.setValue("Location");
        List<String> locations=trailService.getTrailLocations();
        for(String location:locations)
            areaFilter.getItems().add(location);
        /**
         * Filtreaza traseele dupa regiunea lor
         * Daca s-a filtrat dupa distanta aceasta va tine cont, filtrand dupa ambele conditii
         */
        areaFilter.setOnAction(e->{
            trails=trailService.getTrailsByLocation((String) areaFilter.getValue());

            if(distanceFilter.getValue().toString().equals("Distance ( KM )")==false)
            {
                int limit1=0,limit2=0;
                String value=distanceFilter.getValue().toString();
                if(value.equals("0-5")) {
                    limit1 = 0;
                    limit2 = 5;
                }
                else if(value.equals("6-10"))
                {
                    limit1=6;
                    limit2=10;
                }
                else if(value.equals("11-20"))
                {
                    limit1=11;
                    limit2=20;
                }
                else if(value.equals("21-40"))
                {
                    limit1=21;
                    limit2=40;
                }
                else {
                    limit1=41;
                    limit2=1000;
                }


                List<Trail> filteredTrails=new ArrayList<>();
                System.out.println(distanceFilter.getValue().toString() + ' ' + limit1 + ' ' + limit2);
                for(Trail trail:trails)
                {
                    if(trail.getLength()>=limit1 && trail.getLength()<=limit2)
                    {
                        filteredTrails.add(trail);
                    }
                }
                trails=filteredTrails;
            }
            System.out.println("TRAILS HERE?- -" + trails);
            trailsObs.clear();
            if(trails!=null) {
                trailsObs.setAll(trails);
                noResults.setManaged(false);
                noResults.setVisible(false);
            }
            else {
                trailsObs.clear();
                noResults.setManaged(true);
                noResults.setVisible(true);
            }

            trailsList.refresh();
        });
        distanceFilter.setValue("Distance ( KM )");
        distanceFilter.getItems().add("0-5");
        distanceFilter.getItems().add("6-10");
        distanceFilter.getItems().add("11-20");
        distanceFilter.getItems().add("21-40");
        distanceFilter.getItems().add("41+");
        /**
         * Filtreaza trasele dupa distanta
         * Daca deja este filtrat dupa locatie se filtreaza tinand cont de ambele conditii
         */
        distanceFilter.setOnAction(e->{
            String distance=(String) distanceFilter.getValue();
            if(distance.equals("0-5")) trails=trailService.getTrailsByDistanceInterval(0,5);
            else if(distance.equals("6-10")) trails=trailService.getTrailsByDistanceInterval(6,11);
            else if(distance.equals("11-20")) trails=trailService.getTrailsByDistanceInterval(11,20);
            else if(distance.equals("21-40")) trails=trailService.getTrailsByDistanceInterval(21,40);
            else trails=trailService.getTrailsByDistanceInterval(41,1000);
            if(areaFilter.getValue().equals("Location")==false)
            {
                String area=areaFilter.getValue().toString();
                List<Trail> filteredTrails=new ArrayList<>();
                for(Trail trail:trails)
                    if(trail.getRegion().getRegion().equals(area))
                        filteredTrails.add(trail);
                trails=filteredTrails;
            }
            trailsObs.clear();
            trailsObs.setAll(trails);
            trailsList.refresh();
            if(trails.isEmpty()) {
                noResults.setManaged(true);
                noResults.setVisible(true);
            }
            else {
                noResults.setManaged(false);
                noResults.setVisible(false);
            }
        });
        noResults.setManaged(false);
        searchTerm.setPadding(new Insets(0, 5, 0, 20));
        searchTerm.setPromptText("Search Trail...");
        trails = App.getContext().getTrails();
        trailsObs = FXCollections.observableArrayList(trails);
        trailsObs.setAll(trails);
        trailsList.setItems(trailsObs);
        trailsList.setCellFactory(cell -> new TrailListCell());
        trailsList.setCellFactory(cell->new TrailListCell());


    }

    /**
     * Cautarea unui traseu dupa nume
     * Actualizeaza UI cu lista de trasee gasite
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
