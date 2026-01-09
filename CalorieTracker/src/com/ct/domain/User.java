package com.ct.domain;

import java.time.LocalDate;
import java.util.Objects;

public class User {

    // ---------------- Fields ----------------

    private Integer userId;              // DB-generated
    private final String username;
    private final String email;
    private final String passwordHash;
    private final LocalDate subscriptionDate;
    private final Integer dailyCalorieLimit;
    private UserRole role;            // USER, ADMIN, TRAINER, DOCTOR

    // Optional / future extensions
    private Integer age;
    private Double weight;
    private Double height;

    // ---------------- Constructors ----------------

    /**
     * Constructor for USER registration
     */
    public User(
            String username,
            String email,
            String passwordHash,
            int dailyCalorieLimit
    ) {
        if (dailyCalorieLimit <= 0) {
            throw new IllegalArgumentException("Daily calorie limit must be > 0");
        }

        this.username = Objects.requireNonNull(username, "username cannot be null");
        this.email = Objects.requireNonNull(email, "email cannot be null");
        this.passwordHash = Objects.requireNonNull(passwordHash, "passwordHash cannot be null");

        this.subscriptionDate = LocalDate.now();
        this.dailyCalorieLimit = dailyCalorieLimit;
        this.role = UserRole.USER;
    }

    /**
     * Constructor used by repository when loading from DB
     */
    User(
            Integer userId,
            String username,
            String email,
            String passwordHash,
            LocalDate subscriptionDate,
            Integer dailyCalorieLimit,
            UserRole role,
            Integer age,
            Double weight,
            Double height
    ) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.subscriptionDate = subscriptionDate;
        this.dailyCalorieLimit = dailyCalorieLimit;
        this.role = role;
        this.age = age;
        this.weight = weight;
        this.height = height;
    }

    // ---------------- Getters ----------------

    public Integer getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public LocalDate getSubscriptionDate() {
        return subscriptionDate;
    }

    public Integer getDailyCalorieLimit() {
        return dailyCalorieLimit;
    }

    public UserRole getRole() {
        return role;
    }

    public Integer getAge() {
        return age;
    }

    public Double getWeight() {
        return weight;
    }

    public Double getHeight() {
        return height;
    }

    // ---------------- Package-private setters ----------------
    // ONLY repository should call these

    void setUserId(Integer userId) {
        this.userId = userId;
    }

    void setAge(Integer age) {
        this.age = age;
    }

    void setWeight(Double weight) {
        this.weight = weight;
    }

    void setHeight(Double height) {
        this.height = height;
    }
    
    void setRole(UserRole role) {
        this.role = role;
    }

    // ---------------- Utility ----------------

    @Override
    public String toString() {
        return "User{" +
                "id=" + userId +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", subscriptionDate=" + subscriptionDate +
                '}';
    }
}
