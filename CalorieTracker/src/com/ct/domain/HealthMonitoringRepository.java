package com.ct.domain;

import com.ct.config.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HealthMonitoringRepository {

    // INSERT një regjistrim të ri
    public void insert(HealthMonitoring h) throws SQLException {
        String sql =
            "INSERT INTO health_monitoring " +
            "(user_id, date, blood_pressure, heart_rate, notes) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, h.getUserId());
            ps.setDate(2, Date.valueOf(h.getDate()));
            ps.setString(3, h.getBloodPressure().toString()); // "120/80"
            ps.setInt(4, h.getHeartRate());
            ps.setString(5, h.getNotes());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    h.setMonitorId(rs.getInt(1)); // package-private
                }
            }
        }
    }

    // SELECT sipas user
    public List<HealthMonitoring> findByUser(int userId) throws SQLException {
        String sql =
            "SELECT * FROM health_monitoring " +
            "WHERE user_id = ? " +
            "ORDER BY date DESC";

        List<HealthMonitoring> list = new ArrayList<>();

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    // SELECT sipas intervalit kohor
    public List<HealthMonitoring> findByDateRange(
            int userId, LocalDate from, LocalDate to) throws SQLException {

        String sql =
            "SELECT * FROM health_monitoring " +
            "WHERE user_id = ? AND date BETWEEN ? AND ? " +
            "ORDER BY date";

        List<HealthMonitoring> list = new ArrayList<>();

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setDate(2, Date.valueOf(from));
            ps.setDate(3, Date.valueOf(to));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    // DELETE
    public void delete(int monitorId) throws SQLException {
        String sql = "DELETE FROM health_monitoring WHERE monitor_id = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, monitorId);
            ps.executeUpdate();
        }
    }

    // ---------------- Mapping ----------------

    private HealthMonitoring mapRow(ResultSet rs) throws SQLException {

        String bp = rs.getString("blood_pressure");
        String[] parts = bp.split("/");

        BloodPressure bloodPressure = new BloodPressure(
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1])
        );

        HealthMonitoring h = new HealthMonitoring(
                rs.getInt("user_id"),
                rs.getDate("date").toLocalDate(),
                bloodPressure,
                rs.getInt("heart_rate"),
                rs.getString("notes")
        );

        h.setMonitorId(rs.getInt("monitor_id")); // package-private
        return h;
    }
}
