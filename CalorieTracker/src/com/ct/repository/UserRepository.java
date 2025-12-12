package com.ct.repository;

import com.ct.config.DBConnection;
import com.ct.domain.User;

import java.sql.*;
import java.time.LocalDate;

public class UserRepository {

    public void insert(User u) throws SQLException {
        String sql = "INSERT INTO users(username,email,password_hash,age,weight,height,subscription_date,daily_calorie_limit,role) VALUES(?,?,?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPasswordHash());
            ps.setObject(4, u.getAge());
            ps.setObject(5, u.getWeight());
            ps.setObject(6, u.getHeight());
            ps.setDate(7, u.getSubscriptionDate() == null ? Date.valueOf(LocalDate.now()) : Date.valueOf(u.getSubscriptionDate()));
            ps.setObject(8, u.getDailyCalorieLimit());
            ps.setString(9, u.getRole() == null ? "USER" : u.getRole());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    u.setUserId(rs.getInt(1));
                }
            }
        }
    }

    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE username=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE user_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public void updateDailyLimit(int userId, int limit) throws SQLException {
        String sql = "UPDATE users SET daily_calorie_limit=? WHERE user_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, limit);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }

    private User mapRow(ResultSet rs) throws SQLException {
        User u = new User();
        u.setUserId(rs.getInt("user_id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setAge(rs.getInt("age"));
        u.setWeight(rs.getDouble("weight"));
        u.setHeight(rs.getDouble("height"));
        u.setSubscriptionDate(rs.getDate("subscription_date").toLocalDate());
        u.setDailyCalorieLimit(rs.getInt("daily_calorie_limit"));
        u.setRole(rs.getString("role"));
        return u;
    }
}
