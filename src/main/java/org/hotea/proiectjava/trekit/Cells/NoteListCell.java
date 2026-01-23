package org.hotea.proiectjava.trekit.Cells;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import javafx.scene.layout.AnchorPane;
import org.hotea.proiectjava.trekit.Controllers.ContentAreaController;
import org.hotea.proiectjava.trekit.Controllers.HikeItemController;
import org.hotea.proiectjava.trekit.Controllers.NoteItemController;
import org.hotea.proiectjava.trekit.Models.Hike;
import org.hotea.proiectjava.trekit.Models.Note;

import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Reprezintă o celulă care afișează informații despre o notiță dintr o listă de notite a unei drumetii
 */
public class NoteListCell extends ListCell<Note> {
    private NoteItemController noteItemController;
    private AnchorPane content;

    public NoteListCell() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Fxml/NoteItem.fxml"));
            AnchorPane parent = fxmlLoader.load();
            content = parent;
            noteItemController = fxmlLoader.getController();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    @Override
    protected void updateItem(Note note, boolean empty) {
        super.updateItem(note, empty);
        if (empty || note == null) {
            setText(null);
            setGraphic(null);
        } else {
            noteItemController.setNoteInfo(note);
            setGraphic(content);
        }

    }
    public void toNoteDetails()
    {
        try{
            ContentAreaController.getInstance().changeContent("/Fxml/NoteDetails.fxml");
            System.out.println("LOCATION CHAGNED");
        }
        catch (IOException fileNotFoundException)
        {

        }
    }
}
