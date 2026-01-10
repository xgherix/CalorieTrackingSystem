package com.ct.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        try {
            // Explicit driver load (defensive)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found", e);
        }

        URL = getEnv("DB_URL",
                "jdbc:mysql://localhost:3306/calorie_tracker?useSSL=false&serverTimezone=UTC");
        USER = getEnv("DB_USER", "root");
        PASSWORD = getEnv("DB_PASSWORD", "");
    }

    private DBConnection() {
        // prevent instantiation
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to connect to database. URL=" + URL + ", USER=" + USER,
                    e
            );
        }
    }

    // ---------------- Helper ----------------

    private static String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);
        return (value == null || value.isBlank()) ? defaultValue : value;
    }
}