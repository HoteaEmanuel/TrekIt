package org.hotea.proiectjava.trekit.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Cells.HikeListCell;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Services.HikeService;
import org.hotea.proiectjava.trekit.Utils.SortingHikes;
import org.kordamp.ikonli.fontawesome5.FontAwesomeBrandsIkonHandler;
import org.kordamp.ikonli.javafx.FontIcon;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller pentru pagina unde apar drumetiile utilizatorului
 */
public class UserHikesController {
    @FXML
    private ListView<Hike> hikeListView;
    @FXML
    private ChoiceBox criteriiSortare;
    @FXML
    private TextField searchTerm;
    @FXML
    private Label noResults;
    @FXML
    private Button order;
    @FXML
    private FontIcon orderIcon;

    private static ObservableList<Hike> hikes;
    private boolean change = false;
    private HikeService hikeService;
    private static List<Hike> Hikes;

    /**
     * Initializare cu datele necesare, lista de drumetii etc
     * Defineste comportamentul pentru sortarea drumetiilor
     */
    public void initialize() {
        this.hikeService = App.getContext().getHikeService();
        noResults.setVisible(false);
        Hikes = App.getContext().getAllHikes();
        hikes = FXCollections.observableArrayList();
        hikes.setAll(Hikes);
        order.setText("Order");
        order.setDisable(true);
        orderIcon.setVisible(false);
        if(Hikes.size()==0) noResults.setVisible(true);
        criteriiSortare.setValue("Sort By");
        criteriiSortare.getItems().addAll("Name", "Date", "Distance", "Difficulty");
        criteriiSortare.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            if (change) return;
            orderIcon.setVisible(true);
            String valoare = newValue.toString();
            System.out.println("VALOARE VECHE: " + oldValue.toString());
            System.out.println("VALOARE NOUA: " + valoare);
            change = true;
            if (searchTerm.getText() != "") {
                Hikes.clear();
                for (Hike hike : hikes) {
                    Hikes.add(hike);
                }
            }
            if(criteriiSortare.getValue().equals("Sort by")==false) order.setDisable(false);
            String orderText = order.getText();
                if (order.getText().equals("Order")) {
                order.setText("Ascending");
                orderText=order.getText();
            }

            if (valoare.equals("Name")) {
                System.out.println("SORTARE NUME :" + orderText);
                SortingHikes.sortareNume(Hikes, orderText.equals("Ascending") ? 1 : -1);
            }

            if (valoare.equals("Date")) {
                SortingHikes.sortareData(Hikes, orderText.equals("Ascending") ? 1 : -1);
            }
            if (valoare.equals("Distance")) {
                SortingHikes.sortareDistanta(Hikes, orderText.equals("Ascending") ? 1 : -1);
            }
            if (valoare.equals("Difficulty")) {
                SortingHikes.sortareDificultate(Hikes, orderText.equals("Ascending") ? 1 : -1);
            }

//            System.out.println(Hikes);
            hikes.setAll(Hikes);


            change = false;

        });

        hikeListView.setItems(hikes);
        hikeListView.setCellFactory(param -> new HikeListCell()
        );


        searchTerm.setPadding(new Insets(0, 5, 0, 25));
        searchTerm.setPromptText("Search hike...");

    }

    /**
     * Metoda pentru cautarea drumetiilor
     */
    public void searchHike() {
        noResults.setVisible(false);

        List<Hike> Hikes = hikeService.getUserHikes();
        String searchedTerm = searchTerm.getText().toLowerCase();
        hikes.clear();
        for (Hike hike : Hikes) {

            if (hike.getTitle().toLowerCase().contains(searchedTerm)) {
                hikes.add(hike);
            }
        }
        if (hikes.size() == 0) noResults.setVisible(true);
        System.out.println("MATCHING SEARCHED HIKES: " + hikes);
        hikeListView.setItems(hikes);
        hikeListView.setCellFactory(param -> new HikeListCell()
        );
    }

    /**
     * Metoda care schimba ordinea sortarii
     * Daca ordinea era crescatoare -> descrecatoare si invers
     */
    public void toggleOrder() {
        List<Hike> Hikes = new ArrayList<>();
        for (Hike hike : hikes)
            Hikes.add(hike);
        int ordineSortate = order.getText().equals("Ascending") ? -1 : 1;
        if (order.getText().equals("Ascending")) {
            order.setText("Descending");
        } else order.setText("Ascending");

        String criteriu = criteriiSortare.getSelectionModel().selectedItemProperty().getValue().toString();
        System.out.println("CRITERIU SORTARE:");
        System.out.println(criteriu + " " + ordineSortate);
        if (criteriu.equals("Name")) SortingHikes.sortareNume(Hikes, ordineSortate);
        else if (criteriu.equals("Distance")) SortingHikes.sortareDistanta(Hikes, ordineSortate);
        else if (criteriu.equals("Date")) SortingHikes.sortareData(Hikes, ordineSortate);
        else if (criteriu.equals("Difficulty")) SortingHikes.sortareDificultate(Hikes, ordineSortate);
        hikes.setAll(Hikes);
        hikeListView.setItems(hikes);

        if (orderIcon.getIconLiteral().equals("fas-arrow-up")) orderIcon.setIconLiteral("fas-arrow-down");
        else orderIcon.setIconLiteral("fas-arrow-up");
    }

    public static  void refreshHikes() {
        Hikes = App.getContext().getAllHikes();
        hikes.setAll(Hikes);
//        hikeListView.refresh();
    }
}
