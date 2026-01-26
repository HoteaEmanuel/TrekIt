package org.hotea.proiectjava.trekit.Utils;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clasa care salveaza o lista de imagini intr un folder transmis
 */
public class ImageSaver {
    /**
     * Salveaza imaginile in folderul transmis
     * @param uploadingImages lista de imagini care urmeaza sa fie salvate
     * @param folderPath calea folderului
     * @return o lista cu caile imaginilor salvata in folder
     */
    public static List<String> saveImagesToFolder(List<Image> uploadingImages, String folderPath) {
        File folder = new File(folderPath);
        List<String> paths=new ArrayList<>();
        if (!folder.exists()) {
            folder.mkdirs();
        }
        for (int i = 0; i < uploadingImages.size(); i++) {
            Image fxImage = uploadingImages.get(i);

            try {
                BufferedImage bufferedImage = SwingFXUtils.fromFXImage(fxImage, null);

                // Creează nume fișier
                String fileName = "image_" + System.currentTimeMillis() + "_" + i + ".png";

                paths.add("Trails/"+fileName);
                File outputFile = new File(folder, fileName);

                // Salvează imaginea
                ImageIO.write(bufferedImage, "png", outputFile);
                return paths;
            } catch (IOException e) {
                System.err.println("Eroare la salvarea imaginii " + i + ": " + e.getMessage());
            }

        }
        return null;
    }
}
