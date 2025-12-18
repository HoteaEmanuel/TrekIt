package org.hotea.proiectjava.trekit.Cells;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ListCell;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import org.hotea.proiectjava.trekit.Controllers.HikeItemController;
import org.hotea.proiectjava.trekit.Models.Hike;

import java.io.IOException;

/**
 * Reprezintă o celulă care afișează informații despre o drumeție dintr o listă folosită pentru UI
 */
public class HikeListCell extends ListCell<Hike> {
    private HikeItemController hikeItemController;
    private AnchorPane content;

    public HikeListCell() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Fxml/HikeItem.fxml"));
            AnchorPane parent = fxmlLoader.load();
            content = parent;
            hikeItemController = fxmlLoader.getController();
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }

    @Override
    protected void updateItem(Hike hike, boolean empty) {
        System.out.println("UPDATE - " + hike);
        super.updateItem(hike, empty);
        if (empty || hike == null) {
            setText(null);
            setGraphic(null);
        } else {
            hikeItemController.setHikeInfo(hike);
            setGraphic(content);
        }

    }
}
