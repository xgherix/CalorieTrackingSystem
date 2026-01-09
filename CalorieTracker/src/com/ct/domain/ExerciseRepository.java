package com.ct.domain;

import com.ct.config.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExerciseRepository {

    public void insert(Exercise e) throws SQLException {
        String sql =
            "INSERT INTO exercises " +
            "(user_id, date, type, duration_minutes, calories_burned) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, e.getUserId());
            ps.setDate(2, Date.valueOf(e.getDate()));
            ps.setString(3, e.getType().name()); // enum → String
            ps.setInt(4, e.getDurationMinutes());
            ps.setInt(5, e.getCaloriesBurned());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    e.setExerciseId(rs.getInt(1)); // package-private
                }
            }
        }
    }

    public List<Exercise> findByUser(int userId) throws SQLException {
        String sql =
            "SELECT * FROM exercises WHERE user_id = ? ORDER BY date";

        List<Exercise> result = new ArrayList<>();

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

    // ---------------- Mapping ----------------

    private Exercise mapRow(ResultSet rs) throws SQLException {

        Exercise e = new Exercise(
                rs.getInt("user_id"),
                rs.getDate("date").toLocalDate(),
                ExerciseType.valueOf(rs.getString("type")),
                rs.getInt("duration_minutes"),
                rs.getInt("calories_burned")
        );

        e.setExerciseId(rs.getInt("exercise_id")); // package-private
        return e;
    }
}
