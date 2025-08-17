package com.wipro.catalog.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;

public class ConnectionHandler {

    public static Connection getConnection() {
        Connection connection = null;

        try {
            Properties props = new Properties();

            InputStream input = ConnectionHandler.class.getClassLoader()
                    .getResourceAsStream("connection.properties");

            if (input == null) {
                throw new RuntimeException("connection.properties file not found in classpath.");
            }

            props.load(input);

            String driver = props.getProperty("driver");
            String url = props.getProperty("url");
            String username = props.getProperty("user");
            String password = props.getProperty("password");

            Class.forName(driver);
            connection = DriverManager.getConnection(url, username, password);

            if (connection == null) {
                throw new RuntimeException("Failed to establish connection to the database.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Database connection error: " + e.getMessage());
        }

        return connection;
    }
}