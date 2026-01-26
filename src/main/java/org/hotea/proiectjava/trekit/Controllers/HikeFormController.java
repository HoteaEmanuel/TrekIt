package org.hotea.proiectjava.trekit.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Exceptii.EmptyFieldException;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.ImageDB;
import org.hotea.proiectjava.trekit.Models.Trail;
import org.hotea.proiectjava.trekit.Services.HikeService;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller care se ocupă cu adăugarea sau editarea unei drumeții
 */
public class HikeFormController {
    @FXML
    private Label headingText;
    @FXML
    private HBox addHikeForm;
    @FXML
    private Button btnAction;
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
    private FlowPane imagesPane;
    @FXML
    private Label titleError;
    @FXML
    private Label locationError;
    @FXML
    private Label distanceError;
    @FXML
    private Label durationError;
    @FXML
    private Label dateError;
    @FXML
    private Label difficultyError;
    @FXML
    private Label imagesError;
    @FXML
    private ChoiceBox diffChoiceBox;
    @FXML
    private Label trailDistance;

    private ObservableList imagini;
    private static Trail trailRef;
    private HikeService hikeService;
    private static Hike editHike=null;
    private static List<ImageDB> hikeImages;
    public List<ImageDB> deleteImages;

    /**
     * Inițializează datele din UI, specific fiecărui caz: adăugare de hike, editare, hike din trail
     */
    public void initialize() {
        this.hikeService = App.getContext().getHikeService();
        deleteImages=new ArrayList<>();
        imagesPane.getChildren().clear();
        days.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 365, 0));
        hours.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 0));
        minutes.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
        imagesPane.setManaged(false);
        titleError.setManaged(false);
        locationError.setManaged(false);
        distanceError.setManaged(false);
        dateError.setManaged(false);
        imagesError.setManaged(false);
        durationError.setManaged(false);
        difficultyError.setManaged(false);
        titleInput.setText("");
        trailDistance.setText("");
        locationInput.setText("");
        imagini = FXCollections.observableArrayList();
        trailDistance.setManaged(false);
        if (trailRef != null) {
            titleInput.setText(trailRef.getName());
            trailDistance.setManaged(true);
            System.out.println("NOT NULL");
            locationInput.setText(trailRef.getRegionString());
            locationInput.setEditable(false);
            trailDistance.setText("Total Distance: " + Double.toString(trailRef.getLength()) + " Km");


        }
        diffChoiceBox.setValue("Difficulty level");
        diffChoiceBox.getItems().addAll("Easy", "Medium", "Challenging", "Hard");

        if (editHike != null) {
            headingText.setText("Edit the hike");
            titleInput.setText(editHike.getTitle());
            locationInput.setText(editHike.getLocation());
            if (editHike.getTrailId() != 0) locationInput.setEditable(false);
            diffChoiceBox.setValue(editHike.getDifficulty());
            distanceInput.setText(Double.toString(editHike.getDistance()));
            startDateInput.setValue(editHike.getStartDate());
            endDateInput.setValue(editHike.getEndDate());
            System.out.println(editHike.getDuration());
            days.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 365, editHike.getDuration() / 3600 / 24));
            hours.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, editHike.getDuration() % (3600 * 24) / 3600));
            minutes.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, editHike.getDuration() % 3600 / 60));
            btnAction.setText("Edit");
        } else {
            headingText.setText("Add a new hike");
            btnAction.setText("Add");
        }
        System.out.println("HIKE IMAGES MAI : " + hikeImages);
        if(hikeImages!=null)
        {
            imagesPane.getChildren().clear();
            System.out.println("imagini: " + hikeImages.size());
            for(ImageDB image:hikeImages)
            {
                ImageView imageView = new ImageView(image.getPath());
                imageView.setFitHeight(80);
                imageView.setFitWidth(80);
                imageView.setOnMouseClicked(e->{
                    imagesPane.getChildren().remove(imageView);
                    deleteImages.add(image);
                });
                imagesPane.getChildren().add(imageView);
            }
        }
    }

    /**
     * Acțiunea realizată la submiterea formului
     * Creare sau editare, se comportă dinamic
     * Apeleaza serviciul de creare sau editare a unei drumetii
     * @throws EmptyFieldException
     * @throws Exception
     */
    public void actionHike() throws EmptyFieldException, Exception {
        try {
            resetErrors();
            if (titleInput.getText().trim().length() == 0) {
                System.out.println("EROARE TITLU");
                throw new EmptyFieldException("The title is required");
            }
            if (locationInput.getText().trim().length() == 0) throw new EmptyFieldException("The location is required");
            if (startDateInput.getValue() == null || endDateInput.getValue() == null)
                throw new EmptyFieldException("The date is required");
            if (startDateInput.getValue().isAfter(endDateInput.getValue())) {
                throw new Exception("The end date is before the start date");
            }
            if (distanceInput.getText().trim().length() == 0) throw new EmptyFieldException("The distance is required");
            try {
                double d = Double.parseDouble(distanceInput.getText().trim());
            } catch (NumberFormatException e) {
                throw new NumberFormatException("Invalid distance");
            }
            if (days.getValue() == 0 && hours.getValue() == 0 && minutes.getValue() == 0)
                throw new EmptyFieldException("Enter a valid duration");

            if (trailDistance.isManaged()) {
                double distanceCompleted = Double.parseDouble(distanceInput.getText());
                if (distanceCompleted < 0 || distanceCompleted > trailRef.getLength())
                    throw new Exception("The distance completed needs to pe positive and lower than the total distance");
            }
            if (diffChoiceBox.getSelectionModel().getSelectedItem().toString().equals("Difficulty level"))
                throw new EmptyFieldException("Difficulty was not chosen");

            try {
                int DAYS = days.getValue();
                int HOURS = hours.getValue();
                int MINUTES = minutes.getValue();

                int durationSeconds = DAYS * 3600 * 24 + HOURS * 3600 + MINUTES * 60;
                System.out.println("AICI LA CREAREA HIKE ULUI");
                Hike newHike = null;
                if (trailRef != null) {
                    System.out.println("DEBUG");
                    newHike = new Hike(titleInput.getText(), locationInput.getText(), Double.valueOf(distanceInput.getText()), durationSeconds, startDateInput.getValue(), endDateInput.getValue(), diffChoiceBox.getSelectionModel().getSelectedItem().toString(), trailRef.getId());
                } else {
                    System.out.println("DEB");
                    newHike = new Hike(titleInput.getText(), locationInput.getText(), Double.valueOf(distanceInput.getText()), durationSeconds, startDateInput.getValue(), endDateInput.getValue(), diffChoiceBox.getSelectionModel().getSelectedItem().toString(), 0);
                }
                System.out.println("NEW HIKE :  " + newHike);
                int newHikeId = 0;
                if (editHike == null) {System.out.println("DEBUG");
                    newHikeId = hikeService.createHike(newHike);

                } else {
                    System.out.println("EDITED HIKE ID : " + editHike.getHikeId());
                    newHike.setHikeId(editHike.getHikeId());
                    hikeService.editHike(newHike);
                    newHikeId = editHike.getHikeId();
                }
                System.out.println("NEW HIKE ID: " + newHikeId);
                System.out.println("AICICICICICI?");
                List<ImageDB> imageDBS = new ArrayList<>();
                List<Image> uploadingImages = new ArrayList<>();
                for (Node node : imagesPane.getChildren()) {
                    ImageView imageView = (ImageView) node;
                    uploadingImages.add(imageView.getImage());
                    imageDBS.add(new ImageDB(imageView.getImage().getUrl(), newHikeId));
                }

                if (imageDBS.size() != 0)
                    hikeService.insertImages(imageDBS);

                if(deleteImages.size()!=0)
                    hikeService.deleteImages(deleteImages);
                System.out.println("INSERT IMAGES");
                ContentAreaController.getInstance().changeContent("/Fxml/Home.fxml");
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        } catch (Exception e) {
            if (e.getMessage().equals("The title is required")) {
                titleError.setVisible(true);
                titleError.setManaged(true);
                titleError.setText(e.getMessage());
            }
            if (e.getMessage().equals("The location is required")) {
                locationError.setManaged(true);
                locationError.setText(e.getMessage());
            }
            if (e.getMessage().equals("The date is required")) {
                dateError.setManaged(true);
                dateError.setText(e.getMessage());
            }
            if (e.getMessage().equals("The distance is required")) {
                distanceError.setManaged(true);
                distanceError.setText(e.getMessage());
            }
            if (e.getMessage().equals("The distance completed needs to pe positive and lower than the total distance")) {
                distanceError.setManaged(true);
                distanceError.setText(e.getMessage());
            }
            if (e.getMessage().equals("You need to add at least a image")) {
                imagesError.setManaged(true);
                imagesError.setText(e.getMessage());
            }
            if (e.getMessage().equals("The end date is before the start date")) {
                dateError.setManaged(true);
                dateError.setText(e.getMessage());
            }
            if (e.getMessage().equals("Enter a valid duration")) {
                durationError.setManaged(true);
                durationError.setText(e.getMessage());
            }
            if (e.getMessage().equals("Difficulty was not chosen")) {
                difficultyError.setManaged(true);
                difficultyError.setText(e.getMessage());
            }
        }
    }

    /**
     * Deschide fereastra care permite alegerea unei imagini
     */
    public void openFileUpload() {
        imagesPane.setManaged(true);
        imagesPane.setHgap(10);
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image files", "*.jpg", "*.png", "*.jpeg"));
        File file = fileChooser.showOpenDialog(this.addHikeForm.getScene().getWindow());
        if (file != null) {
            Image newImage = new Image(file.toURI().toString());
            ImageView imageView = new ImageView(newImage);
            imageView.setFitHeight(80);
            imageView.setFitWidth(80);
            imagesPane.getChildren().add(imageView);
        }

    }

    /**
     * Reseteză elementele care afisează erorile
     */
    public void resetErrors() {
        titleError.setManaged(false);
        locationError.setManaged(false);
        distanceError.setManaged(false);
        dateError.setManaged(false);
        imagesError.setManaged(false);
        durationError.setManaged(false);
        difficultyError.setManaged(false);
    }

    /**
     * Seteaza trail ul aferent
     * @param trail
     */
    public static void setTrail(Trail trail) {
        trailRef = trail;

    }

    /**
     * Metoda folosita pentru a seta imaginile unei drumetii
     * Folosita pentru ca imaginile sa apara in form ul de editare
     * @param images
     */
    public static void setHikeImages(List<ImageDB> images)
    {
        hikeImages=images;
    }

    /**
     * Seteaza drumetia de editat
     * @param hike
     */
    public static void setEditHike(Hike hike) {
        editHike = hike;
    }
}
