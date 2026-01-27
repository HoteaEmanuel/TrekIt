package org.hotea.proiectjava.trekit;

import javafx.application.Application;
import javafx.stage.Stage;
import org.hotea.proiectjava.trekit.Context.Context;
import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Views.ViewFactory;

public class App extends Application {
    private static Context context;

    @Override
    public void start(Stage stage) throws Exception {
        Database.connectToDatabase();
        context = new Context();

        ViewFactory.getInstance().setPrimaryStage(stage);
        stage.setResizable(false);
//        App.getContext().setCurrentUser(new User("admin@test","asdasdasd"));
//        App.getContext().getCurrentUser().setIsAdmin();
        ViewFactory.getInstance().changeScene("/Fxml/Login.fxml", "TrekIt");

    }

    public static Context getContext() {
        return context;
    }

    public static void setContext(Context contextt) {
        context = contextt;
    }
}
