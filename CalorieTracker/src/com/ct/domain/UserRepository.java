package com.ct.domain;

import com.ct.config.DBConnection;

import java.sql.*;

public class UserRepository {

    public void insert(User u) throws SQLException {
        String sql = """
            INSERT INTO users(
                username, email, password_hash,
                age, weight, height,
                subscription_date, daily_calorie_limit, role
            )
            VALUES (?,?,?,?,?,?,?,?,?)
            """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getPasswordHash());
            ps.setObject(4, u.getAge());
            ps.setObject(5, u.getWeight());
            ps.setObject(6, u.getHeight());
            ps.setDate(7, Date.valueOf(u.getSubscriptionDate()));
            ps.setInt(8, u.getDailyCalorieLimit());
            ps.setString(9, u.getRole().name());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    u.setUserId(rs.getInt(1)); // OK (package-private)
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
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public User findById(int userId) throws SQLException {
        String sql = "SELECT * FROM users WHERE user_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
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

    // ---------------- Mapping ----------------

    private User mapRow(ResultSet rs) throws SQLException {

        return new User(
                rs.getInt("user_id"),
                rs.getString("username"),
                rs.getString("email"),
                rs.getString("password_hash"),
                rs.getDate("subscription_date").toLocalDate(),
                rs.getInt("daily_calorie_limit"),
                UserRole.valueOf(rs.getString("role")),
                rs.getObject("age", Integer.class),
                rs.getObject("weight", Double.class),
                rs.getObject("height", Double.class)
        );
    }

}
