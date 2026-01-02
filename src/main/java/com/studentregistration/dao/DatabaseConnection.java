package com.studentregistration.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple Database connection helper.
 * Reads DB credentials from environment variables if present.
 */
public class DatabaseConnection {
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "lidet1623"; // update for your environment

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Driver not found
            System.err.println("MySQL JDBC Driver not found. Include the connector JAR in the classpath.");
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String pass = System.getenv("DB_PASSWORD");

        if (url == null || url.isEmpty()) url = DEFAULT_URL;
        if (user == null) user = DEFAULT_USER;
        if (pass == null) pass = DEFAULT_PASSWORD;

        return DriverManager.getConnection(url, user, pass);
    }
}