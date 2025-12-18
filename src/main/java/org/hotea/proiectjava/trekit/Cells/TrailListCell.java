package org.hotea.proiectjava.trekit.Cells;

import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;
import javafx.scene.layout.AnchorPane;
import org.hotea.proiectjava.trekit.Controllers.NoteItemController;
import org.hotea.proiectjava.trekit.Controllers.TrailItemController;
import org.hotea.proiectjava.trekit.Models.Note;
import org.hotea.proiectjava.trekit.Models.Trail;

import java.io.IOException;
/**
 * Reprezintă o celulă care afișează informații despre un traseu dintr o listă folosită pentru UI
 */
public class TrailListCell extends ListCell<Trail> {
    private TrailItemController trailItemController;
    private AnchorPane content;

    public TrailListCell() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Fxml/TrailItem.fxml"));
            AnchorPane parent = fxmlLoader.load();
            content = parent;
            trailItemController = fxmlLoader.getController();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    @Override
    protected void updateItem(Trail trail, boolean empty) {
        super.updateItem(trail, empty);
        if (empty || trail == null) {
            setText(null);
            setGraphic(null);
        } else {
            trailItemController.setTrailInfo(trail);
            setGraphic(content);
        }

    }
}
