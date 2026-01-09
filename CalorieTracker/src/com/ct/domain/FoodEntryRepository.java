package com.ct.domain;

import com.ct.config.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FoodEntryRepository {

    public void insert(FoodEntry e) throws SQLException {
        String sql = """
            INSERT INTO food_entries
            (user_id, date, product_name, calories, price)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, e.getUserId());
            ps.setDate(2, Date.valueOf(e.getDate()));
            ps.setString(3, e.getProductName());
            ps.setInt(4, e.getCalories());
            ps.setDouble(5, e.getPrice());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    e.setEntryId(rs.getInt(1));
                }
            }
        }
    }

    public List<FoodEntry> findByDateRange(int userId, LocalDate from, LocalDate to) throws SQLException {
        String sql = """
            SELECT * FROM food_entries
            WHERE user_id = ?
              AND date BETWEEN ? AND ?
            ORDER BY date
            """;

        List<FoodEntry> result = new ArrayList<>();

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setDate(2, Date.valueOf(from));
            ps.setDate(3, Date.valueOf(to));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        }
        return result;
    }

    public int sumDailyCalories(int userId, LocalDate date) throws SQLException {
        String sql = """
            SELECT COALESCE(SUM(calories), 0)
            FROM food_entries
            WHERE user_id = ? AND date = ?
            """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setDate(2, Date.valueOf(date));

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    public double sumMonthlyExpenses(int userId, LocalDate from, LocalDate to) throws SQLException {
        String sql = """
            SELECT COALESCE(SUM(price), 0)
            FROM food_entries
            WHERE user_id = ?
              AND date BETWEEN ? AND ?
            """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setDate(2, Date.valueOf(from));
            ps.setDate(3, Date.valueOf(to));

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getDouble(1);
            }
        }
    }

    // ---------------- Mapping ----------------

    private FoodEntry mapRow(ResultSet rs) throws SQLException {

        FoodEntry e = new FoodEntry(
                rs.getInt("user_id"),
                rs.getDate("date").toLocalDate(),
                rs.getString("product_name"),
                rs.getInt("calories"),
                rs.getDouble("price")
        );

        e.setEntryId(rs.getInt("entry_id")); // package-private
        return e;
    }


}
