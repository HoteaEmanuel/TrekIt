package org.hotea.proiectjava.trekit.Repository;

import javafx.scene.image.Image;
import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.ImageDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository pentru imagini
 */
public class ImageRepository {
    /**
     * Selecteaza calea primei imagini dintre cele existente pentru o drumetie
     * @param hike_id
     * @return
     */
    public static String getMainImage(int hike_id){
        try{
            Connection connection= Database.connectToDatabase();
            String sql="SELECT path from images WHERE hike_id = ? LIMIT 1";
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            preparedStatement.setInt(1,hike_id);

            ResultSet resultSet=preparedStatement.executeQuery();
            String imagePath="";
            if(resultSet.next())
            {
                imagePath=resultSet.getString(1);
            }
            preparedStatement.close();
            connection.close();
            return imagePath;

        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Returneaza calea imaginilor aferente unei drumetii
     * @param hikeId id ul drumetiei
     * @return
     */
    public static List<ImageDB> getHikeImagePaths(int hikeId)
    {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT path,image_id,hike_id from images where hike_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, hikeId);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<ImageDB> hikeImages = new ArrayList<>();
            while (resultSet.next()) {
                hikeImages.add(new ImageDB(resultSet.getInt("image_id"),resultSet.getInt("hike_id"),resultSet.getString("path")));
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return hikeImages;

        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return null;
    }

    /**
     * Sterge imaginile aferente unei drumetii
     * @param imageDBS
     */
    public static void deleteHikeImages(List<ImageDB> imageDBS)
    {
        try {
            Connection connection = Database.connectToDatabase();
            String sql = "DELETE FROM images WHERE image_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            for (ImageDB imageDB : imageDBS) {
                preparedStatement.setInt(1, imageDB.getImageId());
                preparedStatement.addBatch();
            }
            preparedStatement.executeBatch();
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }
    /**
     * Insereaza imaginile respective unei drumetii
     *
     * @param imageDBS - lista de imagini de inserat
     */
    public void insertHikeImages(List<ImageDB> imageDBS) {
        try {
            Connection connection = Database.connectToDatabase();
            System.out.println("IMAGES: " + imageDBS.size() + imageDBS);
            String sql = "INSERT INTO images (path,hike_id) VALUES (?, ?) ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            System.out.println("IMAGES TO BE INSERTED : " + imageDBS.size());
            for (ImageDB imageDB : imageDBS) {
                preparedStatement.setString(1, imageDB.getPath());
                preparedStatement.setInt(2, imageDB.getEntityId());
                preparedStatement.addBatch();
            }
            preparedStatement.executeBatch();
            preparedStatement.close();
            connection.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }

    /**
     * Insereaza imaginile aferente unui traseu
     * @param imageDBS
     */
        public void insertTrailImages(List<ImageDB> imageDBS){
            try {
                System.out.println("INSERT TRAIL IMAG");
                Connection connection = Database.connectToDatabase();
                System.out.println("IMAGES: " + imageDBS.size() + imageDBS);
                String sql = "INSERT INTO trail_images (trail_id,path) VALUES (?, ?) ";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                System.out.println("IMAGES TO BE INSERTED : " + imageDBS.size());
                for (ImageDB imageDB : imageDBS) {
                    preparedStatement.setInt(1, imageDB.getEntityId());
                    preparedStatement.setString(2, imageDB.getPath());
                    preparedStatement.addBatch();
                }
                preparedStatement.executeBatch();
                preparedStatement.close();
                connection.close();
            } catch (SQLException sqlException) {
                sqlException.printStackTrace();
            }
        }

    /**
     * Sterge imaginile aferente unui traseu
     * @param imageDBS
     */
    public void deleteTrailImages(List<ImageDB> imageDBS)
        {
            try {
                Connection connection = Database.connectToDatabase();
                String sql = "DELETE FROM trail_images WHERE image_id = ?";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                for (ImageDB imageDB : imageDBS) {
                    preparedStatement.setInt(1, imageDB.getImageId());
                    preparedStatement.addBatch();
                }
                preparedStatement.executeBatch();
                preparedStatement.close();
                connection.close();
            } catch (SQLException sqlException) {
                sqlException.printStackTrace();
            }
        }
}
