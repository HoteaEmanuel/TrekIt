package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import org.hotea.proiectjava.trekit.Models.Session;

public class HomeController {
    @FXML
    private BorderPane mainContainer;
    @FXML
    private VBox content;
    @FXML
    private Label userNameLabel;
    @FXML
    public void initialize(){
      userNameLabel.setText(Session.getInstance().getCurrentUser().getFirstName());
    }
}
