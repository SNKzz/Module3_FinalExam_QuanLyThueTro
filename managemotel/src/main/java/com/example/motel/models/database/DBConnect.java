package com.example.motel.models.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    private static final String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/managemotel");
    private static final String user = System.getenv().getOrDefault("DB_USER", "root");
    private static final String password = System.getenv().getOrDefault("DB_PASSWORD", "root");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
