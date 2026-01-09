package com.ct.test;

import com.ct.domain.User;
import com.ct.domain.UserRepository;

import java.util.HashMap;
import java.util.Map;

public class FakeUserRepository extends UserRepository {

    private final Map<String, User> usersByUsername = new HashMap<>();
    private int idSequence = 1;

    @Override
    public void insert(User u) {
        u.setUserId(idSequence++);
        usersByUsername.put(u.getUsername(), u);
    }

    @Override
    public User findByUsername(String username) {
        return usersByUsername.get(username);
    }
}
