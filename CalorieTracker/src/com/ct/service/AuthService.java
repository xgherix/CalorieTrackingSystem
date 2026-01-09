package com.ct.service;

import com.ct.domain.User;
import com.ct.domain.UserRepository;
import com.ct.util.PasswordHasher;

import java.sql.SQLException;

public class AuthService {

    private final UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User login(String username, String passwordPlain) {
        try {
            User u = userRepo.findByUsername(username);
            if (u == null) return null;

            boolean ok = PasswordHasher.verify(passwordPlain, u.getPasswordHash());
            return ok ? u : null;

        } catch (SQLException e) {
            throw new RuntimeException("Error during login", e);
        }
    }

    public void register(String username, String email, String passwordPlain) {
        try {
            String hash = PasswordHasher.hash(passwordPlain);

            User u = new User(
                    username,
                    email,
                    hash,
                    2500
            );

            userRepo.insert(u);

        } catch (SQLException e) {
            throw new RuntimeException("Error during registration", e);
        }
    }

    public void updateDailyLimit(int userId, int newLimit) {
        if (newLimit <= 0) {
            throw new IllegalArgumentException("Daily limit must be positive");
        }
        try {
            userRepo.updateDailyLimit(userId, newLimit);
        } catch (SQLException e) {
            throw new RuntimeException("Error updating daily limit", e);
        }
    }
}
