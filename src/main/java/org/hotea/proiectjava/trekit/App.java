package org.hotea.proiectjava.trekit;

import javafx.application.Application;
import javafx.stage.Stage;
import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Repository.AuthRepository;
import org.hotea.proiectjava.trekit.Repository.UserRepository;
import org.hotea.proiectjava.trekit.Services.AuthService;
import org.hotea.proiectjava.trekit.Services.UserService;
import org.hotea.proiectjava.trekit.Views.ViewFactory;

import javax.swing.text.View;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Database.connectToDatabase();
        UserRepository userRepository=new UserRepository();
        UserService userService=new UserService(userRepository);

        AuthRepository authRepository=new AuthRepository();
        AuthService authService=new AuthService(authRepository);

        ViewFactory.getInstance().setPrimaryStage(stage);
        ViewFactory.getInstance().showLogin();

    }
}
