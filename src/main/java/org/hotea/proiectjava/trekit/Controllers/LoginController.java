package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.hotea.proiectjava.trekit.Exceptii.LoginException;
import org.hotea.proiectjava.trekit.Models.Session;
import org.hotea.proiectjava.trekit.Services.AuthService;
import org.hotea.proiectjava.trekit.Views.ViewFactory;


public class LoginController {
    @FXML
    private VBox sideBar;
    @FXML
    private HBox mainContent;
    @FXML
    private BorderPane root;
    @FXML
    private VBox verticalAuthContainer;
    @FXML
    private Hyperlink signUp;
    @FXML
    private Button logInBtn;

    @FXML
    private TextField emailInput;
    @FXML
    private PasswordField passwordInput;
    @FXML
    private Label error;

    public void initialize() {
        sideBar.prefWidthProperty().bind(root.widthProperty().multiply(0.33));
        mainContent.prefWidthProperty().bind(root.widthProperty().multiply(0.66));
        verticalAuthContainer.prefWidthProperty().bind(root.widthProperty().multiply(0.4));

        if(Session.getInstance().getCurrentUser()!=null)
        {
            System.out.println("Logged user");
            ViewFactory.getInstance().changeScene("/Fxml/Home.fxml","Dashboard");
        }
    }

    public void handleSignUpLink() {
        ViewFactory.getInstance().changeScene("/Fxml/SignUp.fxml", "Sign up");
    }

    public void handleLogin() {
        logInBtn.setText("Loggin...");
        if(emailInput.getText().trim()=="" || passwordInput.getText().trim()=="")
        {
            error.setText("Empty fields - please provide the valid information");
            logInBtn.setText("Log in");
            return;
        }
        try {
            AuthService.getInstance().logIn(emailInput.getText(), passwordInput.getText());
            if (Session.getInstance().getCurrentUser() == null) {
                error.setText("Login failed - Check your credentials");
                return;
            }
            ViewFactory.getInstance().changeScene("/Fxml/Main.fxml", "TrekIt");
        } catch (LoginException loginException) {
            loginException.printStackTrace();
            error.setText(loginException.getMessage());
            logInBtn.setText("Log in");
        }
    }


//    public void initialize(URL url, ResourceBundle resourceBundle) {
//        sideBar.prefWidthProperty().bind(root.widthProperty().multiply(0.33));
//        mainContent.prefWidthProperty().bind(root.widthProperty().multiply(0.66));
//        verticalAuthContainer.prefWidthProperty().bind(root.widthProperty().multiply(0.4));
//    }
    }
