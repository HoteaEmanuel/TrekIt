package org.hotea.proiectjava.trekit.Controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Cells.NoteListCell;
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
    @FXML
    private Label noNotesMessage;
    @FXML
    private Label noNotesMessage1;
    private static int hike_id;
    private NoteService noteService;

    public static void setHikeID(int hikeID) {
        hike_id = hikeID;
    }

    /**
     * Initializeaza lista de notite
     * Daca nu exista notite afiseaza mesaj corespunzator
     */
    public void initialize() {
        this.noteService = App.getContext().getNoteService();
        List<Note> notes = noteService.getNotes(hike_id);
        if(notes.size()!=0) {
            ObservableList notesObs = FXCollections.observableArrayList(notes);

            notesObs.setAll(notes);

            notesList.setItems(notesObs);
            notesList.setCellFactory(param -> new NoteListCell());
            notesList.setOnMouseClicked(e -> handleNoteClick(notesList.getSelectionModel().getSelectedItem()));
        }
        else   {
            noNotesMessage.setText("No notes for now!");
            noNotesMessage1.setText("Create one");
            notesList.setVisible(false);
        }

        btnBack.setOnAction(e -> {
            try {
                ContentAreaController.getInstance().changeContent("/Fxml/UserHikes.fxml");
            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        });
    }

    /**
     * Afiseaza detaliile unei notite cand aceasta este apasata
     * @param selectedItem
     */
    public void handleNoteClick(Object selectedItem) {
        try {
            NoteDetailsController.setNote((Note) selectedItem);
            ContentAreaController.getInstance().changeContent("/Fxml/NoteDetails.fxml");
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }


}
