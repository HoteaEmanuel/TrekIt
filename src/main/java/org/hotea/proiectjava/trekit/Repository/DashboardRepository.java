package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.Database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Repository pentru dashboaard
 */
public class DashboardRepository {
    /**
     * Returneaza numarul total de utilizatori
     * @return numar total utilizatori
     */
    public int getUsersCount(){
            Connection connection = Database.connectToDatabase();
            try {
                String sql = "SELECT COUNT(DISTINCT id) FROM users";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery();
                int count = 0;
                while (resultSet.next()) {
                    count = resultSet.getInt(1);
                }
                resultSet.close();
                preparedStatement.close();
                connection.close();
                return count;
            } catch (SQLException sqlException) {
                sqlException.printStackTrace();
            }
            return 0;

    }

    /**
     * Returneaza numar total de drumetii gasite
     * @return numar total drumetii
     */
    public int getTotalHikesCount(){
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT COUNT(DISTINCT hike_id) FROM hikes";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            int count = 0;
            while (resultSet.next()) {
                count = resultSet.getInt(1);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return count;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return 0;
    }

    /**
     * Returneaza numarul total de trasee
     * @return numar total trasee
     */
    public int getTotalTrails(){
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT COUNT(DISTINCT trail_id) FROM trails";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            int count = 0;
            while (resultSet.next()) {
                count = resultSet.getInt(1);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return count;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return 0;
    }
}
