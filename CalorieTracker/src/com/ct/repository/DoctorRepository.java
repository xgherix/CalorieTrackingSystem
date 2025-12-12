package com.ct.repository;

import com.ct.config.DBConnection;
import com.ct.domain.User; // ose krijo një klasë Doctor në domain nëse e ke veçuar

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorRepository {

    public void insert(User doctor) throws SQLException {
        String sql = "INSERT INTO users(username,email,password_hash,role) VALUES(?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, doctor.getUsername());
            ps.setString(2, doctor.getEmail());
            ps.setString(3, doctor.getPasswordHash());
            ps.setString(4, "DOCTOR");
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) doctor.setUserId(rs.getInt(1));
            }
        }
    }

    public List<User> findAll() throws SQLException {
        String sql = "SELECT * FROM users WHERE role='DOCTOR'";
        List<User> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                list.add(u);
            }
        }
        return list;
    }
}
