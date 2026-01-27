package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import org.hotea.proiectjava.trekit.App;

import java.io.IOException;

/**
 * Controller care se ocupă cu modificarea scenei
 */
public class ContentAreaController {
    @FXML
    private StackPane contentArea;
    private static ContentAreaController instance;
    public static ContentAreaController getInstance() {
        return instance;
    }

    public Parent loadPage(String fxml) throws IOException {
        return FXMLLoader.load(getClass().getResource(fxml));
    }

    /**
     * Schimbara ce se vede intr o scena
     * @param fxml
     * @throws IOException
     */
    public void changeContent(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Parent page = fxmlLoader.load();
        contentArea.getChildren().setAll(page);
        contentArea.getStylesheets().add(getClass().getResource("/Css/Styles.css").toExternalForm());
    }

    @FXML
    public void initialize() throws IOException {
        Parent page=null;
        if(App.getContext().getCurrentUser().isAdmin()) {
             page = loadPage("/Fxml/Dashboard.fxml");
        }
        else page=loadPage("/Fxml/Home.fxml");

        instance = this;
        System.out.println("AICI" + page);
        contentArea.getChildren().setAll(page);
    }
}
