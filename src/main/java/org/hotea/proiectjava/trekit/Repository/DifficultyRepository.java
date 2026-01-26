package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.Database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Repository aferent lucrului cu dificultatile
 */
public class DifficultyRepository {
    /**
     * Extrage o dificultate dupa nume
     * @param name - numele dificultatii
     * @return id aferent acestei dificultati
     */
    public static int getDifficultyByName(String name) {
        Connection connection = Database.connectToDatabase();
        try {
            String sql = "SELECT * FROM difficulty WHERE name= ? ";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, name);
            ResultSet resultSet = preparedStatement.executeQuery();
            int id = 0;
            while (resultSet.next()) {
                id = resultSet.getInt(1);
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return id;
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return 0;
    }
}
