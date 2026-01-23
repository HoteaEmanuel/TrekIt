package org.hotea.proiectjava.trekit.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.text.Text;
import org.hotea.proiectjava.trekit.Models.Note;

import java.time.format.DateTimeFormatter;

/**
 * Controller pentru un note item dintr-o listă vizuală
 */
public class NoteItemController {
    @FXML
    private Label noteTitle;

    @FXML
    private Label noteDescription;

    @FXML
    private Label createdAt;

    /**
     * Actualizeaza informatiile despre o notiță
     *
     * @param note
     */
    public void setNoteInfo(Note note) {
        System.out.println("NOTE: " + note);
        noteTitle.setText(note.getTitle());
        noteDescription.setText(note.getDescription());
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        String createdAtTime = note.getCreatedAt().format(formatter);
        createdAt.setText(createdAtTime);
    }
}
