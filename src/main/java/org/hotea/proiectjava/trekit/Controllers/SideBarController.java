package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Views.ViewFactory;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;


/**
 * Controller pentru sideBar, responsabil cu navigarea in aplicatie
 * Sidebar ul se situeaza pe partea stanga si permite navigarea
 */
public class SideBarController {

    @FXML
    private AnchorPane sideBar;
    @FXML
    private Button trails;
    @FXML
    private Button home;
    @FXML
    private FontIcon homeIcon;
    @FXML
    private Button userHikes;
    @FXML
    private Button statistics;
    @FXML
    private FontIcon statisticsIcon;
    @FXML
    private Button addHike;
    @FXML
    private FontIcon addHikeIcon;
    @FXML
    private FontIcon userHikesIcon;
    @FXML
    private Button addTrail;
    @FXML
    private FontIcon addTrailIcon;
    @FXML
    private Button btnDashboard;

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

    public void toDashBoard(){
        try{
            ContentAreaController.getInstance().changeContent("/Fxml/Dashboard.fxml");
        }catch (IOException ioException)
        {
            ioException.printStackTrace();
        }
    }

    /**
     * Metoda care redirectioneaza la pagina de adaugare de drumetie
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
     * Metoda care redirectioneaza ADMIN ul la pagina de adaugare de trail
     */
    public void toAddTrailPage(){
        try {
            TrailFormController.setTrail(null);
            TrailFormController.setTrailImages(null);
            ContentAreaController.getInstance().changeContent("/Fxml/TrailForm.fxml");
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
        App.getContext().getAuthService().logOut();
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
        if(App.getContext().getCurrentUser().getEmail().equals("admin@test"))
        {
            userHikes.setManaged(false);
            userHikesIcon.setManaged(false);
            statistics.setManaged(false);
            statistics.setManaged(false);
            statisticsIcon.setManaged(false);
            addHike.setManaged(false);
            addHikeIcon.setManaged(false);
            addHikeIcon.setVisible(false);
            home.setManaged(false);
            homeIcon.setManaged(false);
            btnDashboard.setManaged(true);
            btnDashboard.setVisible(true);
        }
        else {
            addTrail.setManaged(false);
            addTrailIcon.setManaged(false);
            btnDashboard.setManaged(false);
            btnDashboard.setVisible(false);
        }
    }
}
