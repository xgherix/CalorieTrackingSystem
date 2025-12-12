package com.ct.service;

import com.ct.domain.User;
import com.ct.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {
    private final UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User login(String username, String passwordPlain) throws Exception {
        User u = userRepo.findByUsername(username);
        if (u == null) return null;
        boolean ok = BCrypt.checkpw(passwordPlain, u.getPasswordHash());
        return ok ? u : null;
    }

    public void register(User u, String passwordPlain) throws Exception {
        u.setPasswordHash(BCrypt.hashpw(passwordPlain, BCrypt.gensalt()));
        userRepo.insert(u);
    }
}
