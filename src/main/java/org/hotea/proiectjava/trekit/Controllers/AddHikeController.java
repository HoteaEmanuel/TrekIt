package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.hotea.proiectjava.trekit.Exceptii.EmptyFieldException;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Services.HikeService;
import org.postgresql.util.PGInterval;

import java.io.IOException;

public class AddHikeController {
    @FXML
    private Button addHike;
    @FXML
    private TextField titleInput;
    @FXML
    private TextField locationInput;
    @FXML
    private DatePicker startDateInput;
    @FXML
    private DatePicker endDateInput;
    @FXML
    private TextField distanceInput;
    @FXML
    private Spinner<Integer> days;
    @FXML
    private Spinner<Integer> hours;
    @FXML
    private Spinner<Integer> minutes;
    @FXML
    private Label titleError;
    @FXML
    private Label locationError;
    @FXML
    private Label distanceError;
    @FXML
    private Label dateError;
    @FXML
    private Label imagesError;


    public void initialize() {
        titleError.setManaged(false);
        locationError.setManaged(false);
        distanceError.setManaged(false);
        dateError.setManaged(false);
        imagesError.setManaged(false);
        days.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 365, 0));
        hours.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 0));
        minutes.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
    }

    public void createHike() {
        try {
            resetErrors();

            if (titleInput.getText().trim().length() == 0) {
                throw new EmptyFieldException("The title is required");
            }
            if (locationInput.getText().trim().length() == 0) throw new EmptyFieldException("The location is required");
            if (startDateInput.getValue() == null) throw new EmptyFieldException("The date is required");
            if (distanceInput.getText().trim().length() == 0) throw new EmptyFieldException("The distance is required");
//            if(imageI)

            try {
                int DAYS = days.getValue();
                int HOURS = hours.getValue();
                int MINUTES = minutes.getValue();
                System.out.println("AICI");
                HikeService.getInstance().createHike(new Hike(titleInput.getText(), locationInput.getText(), Double.valueOf(distanceInput.getText()), new PGInterval(0, 0, DAYS, HOURS, MINUTES, 0), startDateInput.getValue(), endDateInput.getValue()));
                ContentAreaController.getInstance().changeContent("/Fxml/Home.fxml");
            } catch (IOException ioException) {

//                if (ioException.getMessage()=="The location is required") titleError.setText(ioException.getMessage());
//                if (ioException.getMessage()=="The title is required") titleError.setText(ioException.getMessage());
                ioException.printStackTrace();
            }
        } catch (EmptyFieldException e) {
            if (e.getMessage() == "The title is required") {
                titleError.setManaged(true);
                titleError.setText(e.getMessage());
            }
            if (e.getMessage() == "The location is required") {
                locationError.setManaged(true);
                locationError.setText(e.getMessage());
            }
            if (e.getMessage() == "The date is required") {
                dateError.setManaged(true);
                dateError.setText(e.getMessage());
            }
            if (e.getMessage() == "The distance is required") {
                distanceError.setManaged(true);
                distanceError.setText(e.getMessage());
            }
            if (e.getMessage() == "You need to add at least a image") {
                imagesError.setManaged(true);
                imagesError.setText(e.getMessage());
            }
        }
    }

    public void resetErrors() {
        titleError.setManaged(false);
        locationError.setManaged(false);
        distanceError.setManaged(false);
        dateError.setManaged(false);
        imagesError.setManaged(false);
    }
}
