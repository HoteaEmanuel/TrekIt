package org.hotea.proiectjava.trekit.Repository;

import javafx.scene.image.Image;
import org.hotea.proiectjava.trekit.Database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
}
