package com.ct.repository;

import com.ct.config.DBConnection;
import com.ct.domain.FoodEntry;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FoodEntryRepository {

    // Metoda për të futur një FoodEntry në DB
    public void insert(FoodEntry e) throws SQLException {
        String sql = "INSERT INTO food_entries(user_id,date,product_name,calories,price) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, e.getUserId());
            ps.setDate(2, Date.valueOf(e.getDate()));
            ps.setString(3, e.getProductName());
            ps.setInt(4, e.getCalories());
            ps.setDouble(5, e.getPrice());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) e.setEntryId(rs.getInt(1));
            }
        }
    }

    // Metodë ndihmëse për testet (thërret insert)
    public void save(FoodEntry e) throws SQLException {
        insert(e);
    }

    public List<FoodEntry> findByDateRange(int userId, LocalDate from, LocalDate to) throws SQLException {
        String sql = "SELECT * FROM food_entries WHERE user_id=? AND date BETWEEN ? AND ? ORDER BY date";
        List<FoodEntry> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setDate(2, Date.valueOf(from));
            ps.setDate(3, Date.valueOf(to));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    FoodEntry e = new FoodEntry();
                    e.setEntryId(rs.getInt("entry_id"));
                    e.setUserId(rs.getInt("user_id"));
                    e.setDate(rs.getDate("date").toLocalDate());
                    e.setProductName(rs.getString("product_name"));
                    e.setCalories(rs.getInt("calories"));
                    e.setPrice(rs.getDouble("price"));
                    list.add(e);
                }
            }
        }
        return list;
    }

    public int sumDailyCalories(int userId, LocalDate date) throws SQLException {
        String sql = "SELECT COALESCE(SUM(calories),0) FROM food_entries WHERE user_id=? AND date=?";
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

    public double sumMonthlyExpenses(int userId, int year, int month) throws SQLException {
        String sql = "SELECT COALESCE(SUM(price),0) FROM food_entries WHERE user_id=? AND YEAR(date)=? AND MONTH(date)=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, year);
            ps.setInt(3, month);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getDouble(1);
            }
        }
    }
}
