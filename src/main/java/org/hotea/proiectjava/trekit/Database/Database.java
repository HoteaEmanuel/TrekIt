package org.hotea.proiectjava.trekit.Database;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String url = "jdbc:postgresql://localhost:5432/trekitdb";
    private static final String userName="postgres";
    private static final String password="1234";
    private static Connection connection;

    public static Connection connectToDatabase() {
        try {
            connection = DriverManager.getConnection(url, userName, password);
            System.out.println("Connected to postgres");
        } catch (SQLException e) {
            System.out.println("Could not connect");
            throw new RuntimeException(e);
        }
        return connection;
    }
    public static Connection getConnection(){
        return connection;
    }

}
