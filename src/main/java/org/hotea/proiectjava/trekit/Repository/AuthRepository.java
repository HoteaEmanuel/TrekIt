package org.hotea.proiectjava.trekit.Repository;

import org.hotea.proiectjava.trekit.Database.Database;
import org.hotea.proiectjava.trekit.Models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AuthRepository {
    public void createUser(User user)
    {
        try{
            Connection connection=Database.getConnection();
            String sql="INSERT INTO users(firstName,lastName,password,email) VALUES (?,?,?,?)";
            PreparedStatement preparedStatement=connection.prepareStatement(sql);
            System.out.println(user.getEmail()+user.getFirstName()+user.getLastName()+user.getPassword());
            preparedStatement.setString(1,user.getFirstName());
            preparedStatement.setString(2,user.getLastName());
            preparedStatement.setString(3,user.getPassword());
            preparedStatement.setString(4,user.getEmail());


            System.out.println(preparedStatement);
            preparedStatement.executeUpdate();
            System.out.println("User created!");
        }
        catch(SQLException sqlException)
        {
            sqlException.printStackTrace();
        }
    }

}
