package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import org.hotea.proiectjava.trekit.Views.ViewFactory;

import java.io.IOException;

/**
 * Controller pentru sideBar, responsabil cu navigarea in aplicatie
 */
public class SideBarController {

    @FXML
    private AnchorPane sideBar;

    /**
     * Metoda care redirectioneaza la pagina de home
     */
    public void toHome() {
        try {
            ContentAreaController.getInstance().changeContent("/Fxml/Home.fxml");
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Metoda care redirectioneaza la pagina de add Hike
     */
    public void toAddHikePage() {
        try {
            System.out.println("HERE");
            HikeFormController.setTrail(null);
            HikeFormController.setEditHike(null);
            HikeFormController.setHikeImages(null);
            ContentAreaController.getInstance().changeContent("/Fxml/HikeForm.fxml");
        } catch (IOException io) {
            io.printStackTrace();
        }
    }

    /**
     * Metoda care redirectioneaza la pagina cu drumetiile unui utilizator
     */
    public void toUserHikesPage() {
        try {
            ContentAreaController.getInstance().changeContent("/Fxml/UserHikes.fxml");
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Metoda care redirectioneaza la pagina cu trasee
     */
    public void toTrailsPage() {
        try {
            ContentAreaController.getInstance().changeContent("/Fxml/Trails.fxml");

        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Metoda care redirectioneaza la pagina de start, de logare
     */
    public void handleLogOut() {
        ViewFactory.getInstance().changeScene("/Fxml/Login.fxml", "TrekIt");
    }

    /**
     * Metoda care redirectioneaza la pagina unde sunt statisticile
     */
    public void toStatistics() {
        try {
            ContentAreaController.getInstance().changeContent("/Fxml/Statistics.fxml");
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }

    }

    public void initialize() {

    }
}
