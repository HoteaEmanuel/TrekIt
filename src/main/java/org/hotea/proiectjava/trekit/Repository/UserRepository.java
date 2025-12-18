package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.User;

import java.io.IOException;
import java.sql.*;

/**
 * Repository pentru trail
 */
public class UserRepository {
    /**
     * Cauta si returneaza un user dupa un email
     * @param email
     * @return
     */
    public static User getUserByEmail(String email) {
        try {
            System.out.println("EMAIL: " + email);
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT firstName,lastName,password,email,id from users WHERE email = ?";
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
                int id=resultSet.getInt(5);
                User user = new User(id,userEmail, firstName, lastName, password);

                resultSet.close();
                statement.close();
                connection.close();
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public int getUserId(String email)
    {
        try{
            Connection connection = Database.connectToDatabase();
            String sql = "SELECT id from users WHERE email = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();
            System.out.println(resultSet);
            if (resultSet.next()) {
                System.out.println("QUERY REUSIT");
                return resultSet.getInt(1);
            }
        }catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return 0;
    }

    public static void createUser(User user) {

    }


}
