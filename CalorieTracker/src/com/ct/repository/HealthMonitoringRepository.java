package com.ct.repository;

import com.ct.config.DBConnection;
import com.ct.domain.HealthMonitoring;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HealthMonitoringRepository {

    // INSERT një regjistrim të ri të monitorimit shëndetësor
    public void insert(HealthMonitoring h) throws SQLException {
        String sql = "INSERT INTO health_monitoring(user_id,date,blood_pressure,heart_rate,notes) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, h.getUserId());
            ps.setDate(2, Date.valueOf(h.getDate()));
            ps.setString(3, h.getBloodPressure());
            ps.setObject(4, h.getHeartRate());
            ps.setString(5, h.getNotes());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) h.setMonitorId(rs.getInt(1));
            }
        }
    }

    // SELECT të gjitha regjistrimet për një përdorues
    public List<HealthMonitoring> findByUser(int userId) throws SQLException {
        String sql = "SELECT * FROM health_monitoring WHERE user_id=? ORDER BY date DESC";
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

    // SELECT regjistrimet sipas intervalit kohor
    public List<HealthMonitoring> findByDateRange(int userId, LocalDate from, LocalDate to) throws SQLException {
        String sql = "SELECT * FROM health_monitoring WHERE user_id=? AND date BETWEEN ? AND ? ORDER BY date";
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

    // UPDATE një regjistrim ekzistues
    public void update(HealthMonitoring h) throws SQLException {
        String sql = "UPDATE health_monitoring SET date=?, blood_pressure=?, heart_rate=?, notes=? WHERE monitor_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(h.getDate()));
            ps.setString(2, h.getBloodPressure());
            ps.setObject(3, h.getHeartRate());
            ps.setString(4, h.getNotes());
            ps.setInt(5, h.getMonitorId());
            ps.executeUpdate();
        }
    }

    // DELETE një regjistrim
    public void delete(int monitorId) throws SQLException {
        String sql = "DELETE FROM health_monitoring WHERE monitor_id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, monitorId);
            ps.executeUpdate();
        }
    }

    // Metodë ndihmëse për të mapuar një rresht nga ResultSet në objektin HealthMonitoring
    private HealthMonitoring mapRow(ResultSet rs) throws SQLException {
        HealthMonitoring h = new HealthMonitoring();
        h.setMonitorId(rs.getInt("monitor_id"));
        h.setUserId(rs.getInt("user_id"));
        h.setDate(rs.getDate("date").toLocalDate());
        h.setBloodPressure(rs.getString("blood_pressure"));
        h.setHeartRate(rs.getInt("heart_rate"));
        h.setNotes(rs.getString("notes"));
        return h;
    }
}
