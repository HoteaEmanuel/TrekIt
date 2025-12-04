package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import org.hotea.proiectjava.trekit.Views.ViewFactory;

import java.io.IOException;

public class SideBarController {

    @FXML
    private AnchorPane sideBar;
    public void toHome(){
        try{
            ContentAreaController.getInstance().changeContent("/Fxml/Home.fxml");
        }
        catch(IOException ioException)
        {
            ioException.printStackTrace();
        }
    }
    public void toAddHikePage() {
        try {
            System.out.println("HERE");
            ContentAreaController.getInstance().changeContent("/Fxml/AddHikeForm.fxml");
        } catch (IOException io) {
            io.printStackTrace();
        }
    }
    public void toUserHikesPage(){
        try{
            ContentAreaController.getInstance().changeContent("/Fxml/UserHikes.fxml");
        }
        catch(IOException ioException)
        {
            ioException.printStackTrace();
        }
    }

    public void handleLogOut() {
        ViewFactory.getInstance().changeScene("/Fxml/Login.fxml", "TrekIt");
    }
    public void initialize(){

    }
}
