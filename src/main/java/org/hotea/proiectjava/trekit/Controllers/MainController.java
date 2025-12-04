package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import org.hotea.proiectjava.trekit.Models.Session;
import org.hotea.proiectjava.trekit.Models.User;
import org.hotea.proiectjava.trekit.Views.ViewFactory;

public class MainController {
    @FXML
    private VBox content;
    @FXML
    private BorderPane root;
    @FXML
    private Button logOut;

//    @FXML
//    private Label welcomeLabel;
    @FXML
    private Label userNameLabel;
    public void initialize(){
//        sideBar.prefWidthProperty().bind(root.widthProperty().multiply(0.20));
//        content.prefWidthProperty().bind(root.widthProperty().multiply(0.80));
//        User currentUser=Session.getInstance().getCurrentUser();
//        System.out.println(currentUser.getEmail()+currentUser.getPassword());
//        userNameLabel.setText(currentUser.getFirstName());
    }

}
