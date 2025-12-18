package org.hotea.proiectjava.trekit.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import org.hotea.proiectjava.trekit.Cells.NoteListCell;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.Note;
import org.hotea.proiectjava.trekit.Services.NoteService;

import java.io.IOException;
import java.util.List;

/**
 * Controller a notițelor
 */
public class HikeNotesController {
    @FXML
    private ListView notesList;
    @FXML
    private Button btnBack;
    private static int hike_id;
    private NoteService noteService;

    public static void setHikeID(int hikeID) {
        hike_id = hikeID;
    }

    /**
     * Initializeaza lista de notite
     */
    public void initialize() {
        List<Note> notes = noteService.getNotes(hike_id);
        ObservableList notesObs = FXCollections.observableArrayList(notes);

        notesObs.setAll(notes);

        notesList.setItems(notesObs);
        notesList.setCellFactory(param -> new NoteListCell());

//        List<Note> noteLists= FXCollections.observableArrayList;

        btnBack.setOnAction(e -> {
            try {
                ContentAreaController.getInstance().changeContent("/Fxml/UserHikes.fxml");
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        });
    }


}
