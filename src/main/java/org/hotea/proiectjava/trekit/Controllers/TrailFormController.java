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
import org.hotea.proiectjava.trekit.Models.*;
import org.hotea.proiectjava.trekit.Services.TrailService;
import org.hotea.proiectjava.trekit.Utils.ImageSaver;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller pentru formul de creare/editare traseu disponibil doar adminilor
 */
public class TrailFormController {
    @FXML
    private HBox trailFormContainer;
    @FXML
    private Label headingText;
    @FXML
    private TextField titleInput;
    @FXML
    private TextField locationInput;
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
    private ComboBox locationChooser;
    @FXML
    private Label distanceError;
    @FXML
    private Label durationError;
    @FXML
    private Label imagesError;
    @FXML
    private ChoiceBox diffChoiceBox;
    @FXML
    private Label trailDistance;
    @FXML
    private Button trailAction;
    @FXML
    private Button btnSelectImage;


    private ObservableList imagini;
    private static Trail trailRef;
    private TrailService trailService;
    private static List<ImageDB> trailImages;
    public List<ImageDB> deletedImages;
    private List<Image> addedImages;
    /**
     * Inițializează datele din UI, specific fiecărui caz: adăugare de trail, editare
     */
    public void initialize() {
        this.trailService = App.getContext().getTrailService();
        deletedImages = new ArrayList<>();
        addedImages = new ArrayList<>();
        imagesPane.getChildren().clear();
        if (trailRef == null) trailAction.setText("Add trail");
        else trailAction.setText("Save trail");
        days.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 365, 0));
        hours.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 0));
        minutes.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
        imagesPane.setManaged(false);
        titleError.setManaged(false);
        locationError.setManaged(false);
        imagesError.setManaged(false);
        durationError.setManaged(false);
        titleInput.setText("");
        locationInput.setText("");
        System.out.println("TRAIL REF: " + trailRef);
        locationChooser.setValue("Available Locations");
        locationChooser.getItems().setAll(trailService.getTrailLocations());
        locationChooser.setOnAction(e -> {
            locationInput.setText(locationChooser.getValue().toString());
        });
        diffChoiceBox.setValue("Difficulty level");
        diffChoiceBox.getItems().addAll("Easy", "Medium", "Challenging", "Hard");
        if (trailRef != null) {
            headingText.setText("Edit trail");
        } else headingText.setText("Create a new trail");
        imagini = FXCollections.observableArrayList();
        if (trailRef != null) {
            titleInput.setText(trailRef.getName());
            trailDistance.setManaged(true);
            System.out.println("NOT NULL");
            locationInput.setText(trailRef.getRegionString());
            locationInput.setEditable(false);
            locationChooser.setValue(trailRef.getRegionString());
//            trailDistance.setText("Total Distance: " + Double.toString(trailRef.getLength()) + " Km");
            distanceInput.setText(Double.toString(trailRef.getLength()));
            locationChooser.setValue(trailRef.getRegionString());
            days.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 365, trailRef.getDuration() / 3600 / 24));
            hours.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, trailRef.getDuration() % (3600 * 24) / 3600));
            minutes.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, trailRef.getDuration() % 3600 / 60));
            diffChoiceBox.setValue(trailRef.getDifficulty());

        }

        if (trailImages != null) {
            imagesPane.getChildren().clear();
            System.out.println("imagini: " + trailImages.size());
            for (ImageDB image : trailImages) {
                File imageFile=new File(image.getPath());
                ImageView imageView;

//                File imageFile = new File(dto.getPath());
                if (imageFile.exists()) {
                    Image imagee = new Image(imageFile.toURI().toString());
                    imageView=new ImageView();
                    imageView.setImage(imagee);
                } else {
                    imageView = null;
                    System.out.println("Imaginea nu există: " + imageFile.getPath());
                }
                imageView.setFitHeight(80);
                imageView.setFitWidth(80);
                imageView.setOnMouseClicked(e -> {
                    imagesPane.getChildren().remove(imageView);
                    deletedImages.add(image);
                    addedImages.remove(imageView.getImage());
                });
                imagesPane.getChildren().add(imageView);
            }
        }
    }

    /**
     * Acțiunea realizată la submiterea formului
     * Creare sau editare, se comportă dinamic
     *
     * @throws EmptyFieldException
     * @throws Exception
     */
    public void actionTrail() throws EmptyFieldException, Exception {
        try {
            resetErrors();
            if (titleInput.getText().trim().length() == 0) {
                System.out.println("EROARE TITLU");
                throw new EmptyFieldException("The title is required");
            }
            if (locationInput.getText().trim().length() == 0) throw new EmptyFieldException("The location is required");
            if (distanceInput.getText().trim().length() == 0) throw new EmptyFieldException("The distance is required");
            try {
                double d = Double.parseDouble(distanceInput.getText().trim());
            } catch (NumberFormatException e) {
                throw new NumberFormatException("Invalid distance");
            }
            if (days.getValue() == 0 && hours.getValue() == 0 && minutes.getValue() == 0)
                throw new EmptyFieldException("Enter a valid duration");

            if (diffChoiceBox.getSelectionModel().getSelectedItem().toString().equals("Difficulty level"))
                throw new EmptyFieldException("Difficulty was not chosen");

            try {
                int DAYS = days.getValue();
                int HOURS = hours.getValue();
                int MINUTES = minutes.getValue();

                int durationSeconds = DAYS * 3600 * 24 + HOURS * 3600 + MINUTES * 60;
                Trail trail = null;
                List<Region> regions = trailService.getTrailRegions();
                System.out.println("ALL REGIONS : " + regions);
                Region trailRegion = null;
                boolean regionExists = false;
                for (Region region : regions) {
                    if (region.getRegion().equals(locationInput.getText())) {
                        regionExists = true;
                        trailRegion = region;
                        break;
                    }
                }
                System.out.println("EXISTA REGIUNEA? " + regionExists);
                if (regionExists == false) {
                    trailRegion = new Region(trailService.createRegion(locationInput.getText()));
                    System.out.println("REGIUNE CREATA");
                }
                int difficulty = App.getContext().getDifficultyRepository().getDifficultyByName(diffChoiceBox.getValue().toString());

                System.out.println("ADIFFIC: " + difficulty);
                int newTrailId = 0;
                if (trailRef == null) {
                    trail = new Trail(titleInput.getText(), Double.parseDouble(distanceInput.getText()), durationSeconds, trailRegion, new Difficulty(difficulty));
                    newTrailId = trailService.createTrail(trail);
                } else {
                    System.out.println("TRAIL R: " + trailRef);
                    trail = new Trail(trailRef.getId(), titleInput.getText(), Double.parseDouble(distanceInput.getText()), durationSeconds, trailRegion, new Difficulty(difficulty));
                    System.out.println("TRAIL TO EDIT: " + trail + trail.getDiffculty().getId());
                    System.out.println("REGION : " + trailRegion);
                    trailService.editTrail(trail);
                }

                List<Image> uploadingImages = new ArrayList<>();
                for (Image image:addedImages) {
                    uploadingImages.add(image);
//                    if (trailRef != null)
//                        imageDBS.add(new ImageDB(imageView.getImage().getUrl(), trailRef.getId()));
//                    else
//                        imageDBS.add(new ImageDB(imageView.getImage().getUrl(), newTrailId));
                }
                List<String> imagePaths = ImageSaver.saveImagesToFolder(uploadingImages, "Trails");
                List<ImageDB> imageDBS=new ArrayList<>();
                for (String path : imagePaths)
                    if (trailRef != null)
                        imageDBS.add(new ImageDB(path, trailRef.getId()));
                    else imageDBS.add(new ImageDB(path, newTrailId));

                if (imageDBS.size() != 0)
                    trailService.insertImages(imageDBS);
                if (deletedImages.size() != 0)
                    trailService.deleteImages(deletedImages);
                System.out.println("INSERT IMAGES");
                ContentAreaController.getInstance().changeContent("/Fxml/Home.fxml");
            } catch (IOException ioException) {

//                if (ioException.getMessage()=="The location is required") titleError.setText(ioException.getMessage());
//                if (ioException.getMessage()=="The title is required") titleError.setText(ioException.getMessage());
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
            if (e.getMessage().equals("The distance is required")) {
                distanceError.setManaged(true);
                distanceError.setText(e.getMessage());
            }
            if (e.getMessage().equals("You need to add at least a image")) {
                imagesError.setManaged(true);
                imagesError.setText(e.getMessage());
            }

            if (e.getMessage().equals("Enter a valid duration")) {
                durationError.setManaged(true);
                durationError.setText(e.getMessage());
            }
        }
    }

    /**
     * Deschide fereastra care permite selectarea unei imagini
     */
    public void openFileUpload() {
        imagesPane.setManaged(true);
        imagesPane.setHgap(10);
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image files", "*.jpg", "*.png", "*.jpeg"));
        File file = fileChooser.showOpenDialog(this.trailFormContainer.getScene().getWindow());
        if (file != null) {
            Image newImage = new Image(file.toURI().toString());
            ImageView imageView = new ImageView(newImage);
            imageView.setFitHeight(80);
            imageView.setFitWidth(80);
            addedImages.add(newImage);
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
        imagesError.setManaged(false);
        durationError.setManaged(false);
    }

    public static void setTrail(Trail trail) {
        trailRef = trail;
    }
    public static void setTrailImages(List<ImageDB> images)
    {
        trailImages=images;
    }

}
