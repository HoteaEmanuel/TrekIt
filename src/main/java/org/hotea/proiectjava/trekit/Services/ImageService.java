package org.hotea.proiectjava.trekit.Services;

import javafx.scene.image.Image;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;

import javax.imageio.ImageIO;
import java.io.File;
import java.util.UUID;

import javafx.embed.swing.SwingFXUtils;

public class ImageService {
    private static ImageService instance;

    public static ImageService getInstance() {
        if (instance == null) instance = new ImageService();
        return instance;
    }

    public void saveImage(Image image) {

    }

    public void saveImages(List<Image> images) {
        for (Image image : images) {
            try {
                BufferedImage bufferedImage = SwingFXUtils.fromFXImage(image, null);

                String fileName = "image_" + UUID.randomUUID().toString() + ".png";
                System.out.println("SALVARE IMAGINE IN FOLDER");
                File file = new File("org/hotea/proiectjava/trekit/Uploads", fileName);
                ImageIO.write(bufferedImage, "png", file);

            } catch (IOException ioException) {
                ioException.printStackTrace();
            }
        }
    }

    public void getMainHikeImage(int hike_id) {

    }
}
