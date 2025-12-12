package com.ct.service;

import com.ct.domain.User;
import com.ct.repository.UserRepository;

public class RoleService {
    private final UserRepository userRepo;

    public RoleService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public boolean isAdmin(User u) {
        return u.getRole() != null && u.getRole().equalsIgnoreCase("ADMIN");
    }

    public boolean isTrainer(User u) {
        return u.getRole() != null && u.getRole().equalsIgnoreCase("TRAINER");
    }

    public boolean isDoctor(User u) {
        return u.getRole() != null && u.getRole().equalsIgnoreCase("DOCTOR");
    }

    public void assignRole(int userId, String role) throws Exception {
        User u = userRepo.findById(userId);
        if (u != null) {
            u.setRole(role.toUpperCase());
            // update në DB
            userRepo.updateDailyLimit(userId, u.getDailyCalorieLimit()); // shembull, mund të shtosh metodë updateRole
        }
    }
}
