package com.parking.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class to obtain a JDBC connection to MySQL database.
 */
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/parkingdb";
    private static final String USER = "root";
    private static final String PASS = "root"; // change as needed

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new RuntimeException("Unable to connect to database", e);
        }
    }
}