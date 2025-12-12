package com.ct.config;

import java.sql.Connection;

public class TestDBConnection {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn != null) {
                System.out.println("Lidhja me databazen u realizua me sukses!");
            } else {
                System.out.println("Lidhja deshtoi!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
