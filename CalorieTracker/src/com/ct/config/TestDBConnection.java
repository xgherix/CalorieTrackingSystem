package com.ct.config;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public final class TestDBConnection {

    private TestDBConnection() {
        // utility class
    }

    public static void main(String[] args) {

        System.out.println("🔍 Testing database connection...");

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT 1")) {

            if (rs.next()) {
                System.out.println("✅ Database connection OK");
                System.out.println("➡ Connected to: " + conn.getMetaData().getURL());
                System.out.println("➡ User: " + conn.getMetaData().getUserName());
            } else {
                throw new IllegalStateException("Validation query returned no result");
            }

        } catch (Exception e) {
            System.err.println("❌ Database connection FAILED");
            System.err.println("Reason: " + e.getMessage());
            System.exit(1);
        }
    }
}