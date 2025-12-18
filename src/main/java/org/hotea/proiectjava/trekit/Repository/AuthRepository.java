package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Repository pentru autentificare
 */
public class AuthRepository {
    /**
     * Crearea unui nou user
     * @param user
     * @return id ul userului nou creat
     */
    public int createUser(User user)
    {
        try{
            Connection connection=Database.connectToDatabase();
            String sql="INSERT INTO users (firstName,lastName,password,email) VALUES (?,?,?,?) RETURNING id";
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            System.out.println(user.getEmail()+user.getFirstName()+user.getLastName()+user.getPassword());
            preparedStatement.setString(1,user.getFirstName());
            preparedStatement.setString(2,user.getLastName());
            preparedStatement.setString(3,user.getPassword());
            preparedStatement.setString(4,user.getEmail());


            System.out.println(preparedStatement);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next())
            {
                int id=resultSet.getInt("id");
                return id;

            }
            System.out.println("User created!");
            resultSet.close();
            preparedStatement.close();
            connection.close();
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
        return 0;
    }

}
