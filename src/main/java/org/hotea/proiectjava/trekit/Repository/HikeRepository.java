package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.Hike;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HikeRepository {
    public  void insertHike(Hike hike)
    {
        try{
            Connection connection= Database.getConnection();
            String sql="INSERT INTO hikes (title,location,distance,duration,start_date,end_date) VALUES (?,?,?,?,?,?)";
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            preparedStatement.setString(1,hike.getTitle());
            preparedStatement.setString(2,hike.getLocation());
            preparedStatement.setDouble(3,hike.getDistance());
            preparedStatement.setObject(4,hike.getDuration());
            preparedStatement.setObject(5,hike.getStartDate());
            preparedStatement.setObject(6,hike.getEndDate());

            preparedStatement.executeUpdate();
            System.out.println("HIKE INSERAT");

        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
    }
}
