package com.mandiri.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Config {
    private String url = "jdbc:postgresql://localhost:5434/tokonyadia";
    private String username = "wahyujatirestu";
    private String password = "11225123";

    public Connection startConnection() {

        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connected successfully");
        } catch (
        SQLException e) {
            System.out.println("Postgresql Driver not found");
            throw new RuntimeException(e);
        }
        return connection;
    }
}
