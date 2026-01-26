package org.hotea.proiectjava.trekit.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Cells.HikeListCell;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Services.HikeService;

import java.util.List;

/**
 * Controller pentru pagina principala, unde este redirectionat userul dupa autentificare
 */
public class HomeController {
    @FXML
    private BorderPane mainContainer;
    @FXML
    private VBox content;
    @FXML
    private Label userNameLabel;
    @FXML
    private ListView recentHikes;
    private HikeService hikeService;

    /**
     * Initializeaza o lista cu drumetiile recente
     */
    public void initialize() {
        this.hikeService = App.getContext().getHikeService();
        userNameLabel.setText(App.getContext().getCurrentUser().getFirstName());
        List<Hike> recentHikesList = App.getContext().getRecentHikes();
        ObservableList hikesViews = FXCollections.observableArrayList();
        hikesViews.setAll(recentHikesList);

        recentHikes.setItems(hikesViews);
        recentHikes.setCellFactory(cell -> new HikeListCell());

    }



}
