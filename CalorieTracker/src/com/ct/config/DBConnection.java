package com.ct.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // URL e databaz�s (ndrysho sipas setup-it t�nd)
    private static final String URL = "jdbc:mysql://localhost:3306/calorie_tracker?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";       // vendos user-in e MySQL
    private static final String PASSWORD = "Passw"; // vendos password-in e MySQL

    // Metode per te marre nje lidhje
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
