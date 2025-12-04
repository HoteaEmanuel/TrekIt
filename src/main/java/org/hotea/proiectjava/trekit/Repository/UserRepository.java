package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.User;

import java.io.IOException;
import java.sql.*;


public class UserRepository {
    public static User getUserByEmail(String email) {
        try {
            System.out.println("EMAIL: " + email);
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT firstName,lastName,password,email from users WHERE email = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            if (statement != null)
                System.out.println("STATEMENT" + statement);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            System.out.println(resultSet);
            if (resultSet.next()) {
                System.out.println("QUERY REUSIT");
                System.out.println(resultSet.getString(1) + ' ' + resultSet.getString(2) + ' ' + resultSet.getString(3) + ' ' + resultSet.getString(4));
                String firstName = resultSet.getString(1);
                String lastName = resultSet.getString(2);
                String password = resultSet.getString(3);
                String userEmail = resultSet.getString(4);
                User user = new User(userEmail, firstName, lastName, password);
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void createUser(User user) {

    }


}
