package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Exceptii.LoginException;
import org.hotea.proiectjava.trekit.Services.AuthService;
import org.hotea.proiectjava.trekit.Views.ViewFactory;

/**
 * Controller pentru pagina de login
 */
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
    private AuthService authService;

    public void initialize() {
        this.authService= App.getContext().getAuthService();
        sideBar.prefWidthProperty().bind(root.widthProperty().multiply(0.33));
        mainContent.prefWidthProperty().bind(root.widthProperty().multiply(0.66));
        verticalAuthContainer.prefWidthProperty().bind(root.widthProperty().multiply(0.4));

//        if(App.getContext().getCurrentUser()!=null)
//        {
//            System.out.println("Logged user");
//            ViewFactory.getInstance().changeScene("/Fxml/Home.fxml","Dashboard");
//        }
    }

    /**
     * Metoda care redirectioneaza la pagina de signUp
     */
    public void handleSignUpLink() {
        ViewFactory.getInstance().changeScene("/Fxml/SignUp.fxml", "Sign up");
    }

    /**
     * Metoda care valideaza datele in UI pentru logare si logheaza userul
     */
    public void handleLogin() {
        logInBtn.setText("Loggin...");
        if(emailInput.getText().trim().equals("") || passwordInput.getText().trim().equals(""))
        {
            error.setText("Empty fields - please provide the valid information");
            logInBtn.setText("Log in");
            return;
        }
        try {
            authService.logIn(emailInput.getText(), passwordInput.getText());
            if (App.getContext().getCurrentUser() == null) {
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
    }
