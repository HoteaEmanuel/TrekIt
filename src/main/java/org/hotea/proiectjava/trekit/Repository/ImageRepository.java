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
}
