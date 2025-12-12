package com.ct.repository;

import com.ct.config.DBConnection;
import com.ct.domain.Exercise;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExerciseRepository {

    public void insert(Exercise e) throws SQLException {
        String sql = "INSERT INTO exercises(user_id,date,type,duration_minutes,calories_burned) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, e.getUserId());
            ps.setDate(2, Date.valueOf(e.getDate()));
            ps.setString(3, e.getType());
            ps.setInt(4, e.getDurationMinutes());
            ps.setInt(5, e.getCaloriesBurned());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) e.setExerciseId(rs.getInt(1));
            }
        }
    }

    public List<Exercise> findByUser(int userId) throws SQLException {
        String sql = "SELECT * FROM exercises WHERE user_id=?";
        List<Exercise> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Exercise e = new Exercise();
                    e.setExerciseId(rs.getInt("exercise_id"));
                    e.setUserId(rs.getInt("user_id"));
                    e.setDate(rs.getDate("date").toLocalDate());
                    e.setType(rs.getString("type"));
                    e.setDurationMinutes(rs.getInt("duration_minutes"));
                    e.setCaloriesBurned(rs.getInt("calories_burned"));
                    list.add(e);
                }
            }
        }
        return list;
    }
}
