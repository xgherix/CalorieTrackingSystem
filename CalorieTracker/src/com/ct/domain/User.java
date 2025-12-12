package com.ct.domain;

import java.time.LocalDate;

public class User {
    private Integer userId;
    private String username;
    private String email;
    private String passwordHash;
    private Integer age;
    private Double weight;
    private Double height;
    private LocalDate subscriptionDate;
    private Integer dailyCalorieLimit;
    private String role; // USER, ADMIN, TRAINER, DOCTOR

    // Getters dhe Setters
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public Double getHeight() { return height; }
    public void setHeight(Double height) { this.height = height; }

    public LocalDate getSubscriptionDate() { return subscriptionDate; }
    public void setSubscriptionDate(LocalDate subscriptionDate) { this.subscriptionDate = subscriptionDate; }

    public Integer getDailyCalorieLimit() { return dailyCalorieLimit; }
    public void setDailyCalorieLimit(Integer dailyCalorieLimit) { this.dailyCalorieLimit = dailyCalorieLimit; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
