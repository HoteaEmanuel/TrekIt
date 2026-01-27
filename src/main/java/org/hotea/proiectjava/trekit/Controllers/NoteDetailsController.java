package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.hotea.proiectjava.trekit.App;
import org.hotea.proiectjava.trekit.Models.Note;
import org.hotea.proiectjava.trekit.Services.NoteService;

import java.io.IOException;

/**
 * Controller pentru detaliile unei notite
 */
public class NoteDetailsController {
    private NoteService noteService;
    @FXML
    private TextField noteTitle;
    @FXML
    private TextArea noteDescription;
    @FXML
    private Button backBtn;
    @FXML
    private Button deleteNoteBtn;
    @FXML
    private Button saveNoteBtn;
    @FXML
    private Label createdAt;
    private static Note note;

    public void initialize() {
        noteService = App.getContext().getNoteService();
        noteDescription.setText(note.getDescription());
        noteTitle.setText(note.getTitle());
        createdAt.setText(note.getCreatedAt().toLocalDate().toString());
        backBtn.setOnAction(e -> backBtnAction());
        deleteNoteBtn.setOnAction(e -> deleteBtnAction());
        saveNoteBtn.setOnAction(e -> saveBtnAction());
    }

    public static void setNote(Note notita) {
        note = notita;
    }

    /**
     * Navigheaza inapoi
     */
    public void backBtnAction() {
        try {
            ContentAreaController.getInstance().changeContent("/Fxml/UserHikes.fxml");
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    /**
     * Apeleaza serviciul de stergere a unei notite
     */
    public void deleteBtnAction() {
        noteService.deleteNote(note);
        backBtnAction();
    }

    /**
     * Apeleaza serviciul de salvarea a unei notite cu noile date
     */
    public void saveBtnAction() {
        System.out.println("SAVING NOTE : " + note);
        noteService.saveNote(new Note(note.getNoteId(), noteTitle.getText(), noteDescription.getText(), note.getCreatedAt()));
        backBtnAction();
    }
}
