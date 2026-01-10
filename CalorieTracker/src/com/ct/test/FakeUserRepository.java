package com.ct.test;

import com.ct.domain.User;
import com.ct.domain.UserRepository;

import java.util.HashMap;
import java.util.Map;

public class FakeUserRepository extends UserRepository {

    private final Map<String, User> usersByUsername = new HashMap<>();
    private int nextUserId = 1;

    @Override
    public void insert(User user) {
        user.setUserId(nextUserId++);
        usersByUsername.put(user.getUsername(), user);
    }

    @Override
    public User findByUsername(String username) {
        return usersByUsername.get(username);
    }
}