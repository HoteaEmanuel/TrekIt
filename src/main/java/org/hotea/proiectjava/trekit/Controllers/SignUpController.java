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
import org.kordamp.ikonli.javafx.FontIcon;

/**
 * Controller pentru inregistrarea utilizatorului
 */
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
    private TextField passwordVisible;
    @FXML
    private Label error;
    @FXML
    private Button signUpBtn;
    @FXML
    private FontIcon eyeIcon;
    private AuthService authService;

    /**
     * Initializare
     */
    public void initialize() {
        authService= App.getContext().getAuthService();
        sideBar.prefWidthProperty().bind(root.widthProperty().multiply(0.33));
        mainContent.prefWidthProperty().bind(root.widthProperty().multiply(0.66));
        verticalAuthContainer.prefWidthProperty().bind(root.widthProperty().multiply(0.4));
        error.setText("");
        passwordInput.textProperty().bindBidirectional(passwordVisible.textProperty());
        passwordInput.prefWidthProperty().bindBidirectional(passwordVisible.prefWidthProperty());
        passwordInput.prefHeightProperty().bindBidirectional(passwordVisible.prefHeightProperty());


        passwordVisible.setManaged(false);
        passwordVisible.setVisible(false);
        eyeIcon.setIconLiteral("far-eye");
        eyeIcon.setOnMouseClicked(e->{
            if(eyeIcon.getIconLiteral().equals("far-eye")) {
                eyeIcon.setIconLiteral("far-eye-slash");
                passwordInput.setVisible(false);
//                passwordInput.setManaged(false);
                passwordVisible.setManaged(true);
                passwordVisible.setVisible(true);

            }
            else {
                eyeIcon.setIconLiteral("far-eye");
                passwordVisible.setManaged(true);
                passwordInput.setVisible(true);
//                passwordVisible.setManaged(false);
                passwordVisible.setVisible(false);

            }
        });

    }

    /**
     * La apasarea "Login" navigheaza la pagina de logare
     * @param event
     */
    public void handleLoginLink(ActionEvent event) {
        ViewFactory.getInstance().changeScene("/Fxml/Login.fxml", "TrekIt");
    }

    /**
     * Valideaza input urile pentru inregistrare
     * Apeleaza serviciul de autentificare pentru verificarea finala
     */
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
            ViewFactory.getInstance().changeScene("/Fxml/Login.fxml", "TrekIt");
        }
    }
}
