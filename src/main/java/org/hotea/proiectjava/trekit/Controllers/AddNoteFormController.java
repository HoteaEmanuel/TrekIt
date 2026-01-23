package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Exceptii.EmptyFieldException;
import org.hotea.proiectjava.trekit.Models.Note;
import org.hotea.proiectjava.trekit.Services.NoteService;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * Controller care pentru adăugarea unei noi notițe la un hike
 */
public class AddNoteFormController {
    private static int hikeId;
    @FXML
    private Button btnBack;
    @FXML
    private Button btnCreateNote;
    @FXML
    private TextField titleField;
    @FXML
    private TextArea descriptionArea;
    private NoteService noteService;
    public static void setHikeId(int hike_id){
        hikeId=hike_id;
    }

    /**
     * Initializeaza datele din UI
     * @throws IOException
     */
    public void initialize() throws IOException {
        this.noteService= App.getContext().getNoteService();
        btnBack.setOnAction(e-> {
                    try {
                        ContentAreaController.getInstance().changeContent("/Fxml/UserHikes.fxml");
                        System.out.println("ADD NOTE FORM - HIKE ID: " + hikeId);
                    } catch (IOException ioException) {
                        ioException.printStackTrace();
                    }
                }
        );
    }

    /**
     * Metoda pentru crearea unei notițe, validarea datelor înainte de creere propriu-zisă
     * @throws EmptyFieldException
     * @throws Exception
     */
    public void createNote() throws  EmptyFieldException,Exception{
        if(titleField.getText().trim().length()==0)
            throw new EmptyFieldException("No title provided");
        if(descriptionArea.getText().trim().length()==0)
            throw new EmptyFieldException("No description provided");
        if(descriptionArea.getText().trim().length()>2000)
            throw new Exception("The description can be maximum 2000 characters long");
        System.out.println("HIKE ID FOR INSERTING NOTE: " + hikeId);
        noteService.createNote(new Note(titleField.getText(),descriptionArea.getText(),hikeId, LocalDateTime.now()));
        ContentAreaController.getInstance().changeContent("/Fxml/UserHikes.fxml");
    }

}