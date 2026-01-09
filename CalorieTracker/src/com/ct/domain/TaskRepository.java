package com.ct.domain;

import com.ct.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    public void insert(Task t) throws SQLException {
        String sql =
            "INSERT INTO tasks " +
            "(user_id, trainer_id, start_date, end_date, description) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, t.getUserId());
            ps.setInt(2, t.getTrainerId());
            ps.setDate(3, Date.valueOf(t.getStartDate()));
            ps.setDate(4, Date.valueOf(t.getEndDate()));
            ps.setString(5, t.getDescription());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    t.setTaskId(rs.getInt(1)); // package-private
                }
            }
        }
    }

    public List<Task> findByUser(int userId) throws SQLException {
        String sql =
            "SELECT * FROM tasks WHERE user_id = ?";

        List<Task> result = new ArrayList<>();

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        }
        return result;
    }

    public void delete(int taskId) throws SQLException {
        String sql = "DELETE FROM tasks WHERE task_id = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, taskId);
            ps.executeUpdate();
        }
    }

    // ---------------- Mapping ----------------

    private Task mapRow(ResultSet rs) throws SQLException {

        Task t = new Task(
                rs.getInt("user_id"),
                rs.getInt("trainer_id"),
                rs.getDate("start_date").toLocalDate(),
                rs.getDate("end_date").toLocalDate(),
                rs.getString("description")
        );

        t.setTaskId(rs.getInt("task_id")); // package-private
        return t;
    }
}
