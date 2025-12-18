package org.hotea.proiectjava.trekit.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Exceptii.SignUpException;
import org.hotea.proiectjava.trekit.Services.AuthService;
import org.hotea.proiectjava.trekit.Views.ViewFactory;

public class SignUpController {
    @FXML
    private VBox sideBar;
    @FXML
    private HBox mainContent;
    @FXML
    private BorderPane root;
    @FXML
    private VBox verticalAuthContainer;
    @FXML
    private TextField emailInput;
    @FXML
    private TextField firsNameInput;
    @FXML
    private TextField lastNameInput;
    @FXML
    private PasswordField passwordInput;
    @FXML
    private Label error;
    @FXML
    private Button signUpBtn;

    private AuthService authService;
    public void initialize() {
        authService= App.getContext().getAuthService();
        sideBar.prefWidthProperty().bind(root.widthProperty().multiply(0.33));
        mainContent.prefWidthProperty().bind(root.widthProperty().multiply(0.66));
        verticalAuthContainer.prefWidthProperty().bind(root.widthProperty().multiply(0.4));
        error.setText("");

    }

    public void handleLoginLink(ActionEvent event) {
        ViewFactory.getInstance().changeScene("/Fxml/Login.fxml", "TrekIt");
    }

    public void handleSignUp() {
        signUpBtn.setText("Creating the account...");
        if(emailInput.getText().trim().equals("") || firsNameInput.getText().trim().equals("") || lastNameInput.getText().trim().equals("") || passwordInput.getText().trim().equals(""))
        {
            error.setText("Empty fields - please enter your information");
            signUpBtn.setText("Sign up");
            return;
        }
        try{
            authService.signUp(emailInput.getText(), firsNameInput.getText(), lastNameInput.getText(), passwordInput.getText());
        }
        catch (SignUpException signUpException)
        {
            signUpException.printStackTrace();
            error.setText(signUpException.getMessage());
            signUpBtn.setText("Sign Up");
        }
        if (App.getContext().getCurrentUser() != null) {
            ViewFactory.getInstance().changeScene("/Fxml/Home.fxml", "TrekIt");
        }
    }
}
