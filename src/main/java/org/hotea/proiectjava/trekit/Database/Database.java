package org.hotea.proiectjava.trekit.Database;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clasa care se ocupa cu conectarea la baza de date
 */
public class Database {
    private static final String url = "jdbc:postgresql://localhost:5432/trekitdb";
    private static final String userName="postgres";
    private static final String password="1234";

    public static Connection connectToDatabase() {
        Connection connection;
        try {
             connection = DriverManager.getConnection(url, userName, password);
        } catch (SQLException e) {
            System.out.println("Could not connect");
            throw new RuntimeException(e);
        }
        return connection;
    }

}
