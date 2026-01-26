package org.hotea.proiectjava.trekit.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ViewFactory {
    private static ViewFactory viewFactory;
    private Stage primaryStage;

    public static synchronized ViewFactory getInstance() {
        if (viewFactory == null) {
            viewFactory = new ViewFactory();
        }
        return viewFactory;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void showLogin() {
        try {
            changeScene("/Fxml/Login.fxml","TrekIt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showTrails(){
        try {
            changeScene("/Fxml/Trails.fxml","TrekIt");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showSignUp() {
        try {
            changeScene("/Fxml/SignUp.fxml","Sign Up");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createStage(FXMLLoader loader, String title) {
        Stage stage = new Stage();
        Scene scene = null;
        System.out.println(loader);
        try {
            scene = new Scene(loader.load());
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println(scene);
        stage.setScene(scene);
        stage.setTitle(title);
        stage.show();
    }

    public void changeScene(String fxmlPath,String title) {
        try {

            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = fxmlLoader.load();
            Scene currentScene = primaryStage.getScene();
            if (currentScene != null) {
                root.prefHeight(currentScene.getHeight());
                root.prefWidth(currentScene.getWidth());
                currentScene.setRoot(root);
            } else {
                Scene scene = new Scene(root);
                primaryStage.setScene(scene);
                primaryStage.show();
            }
            primaryStage.setTitle(title);


        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
