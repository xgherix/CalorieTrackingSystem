package com.ct.domain;

import java.time.LocalDate;

public class FoodEntry {
    private Integer entryId;
    private Integer userId;
    private LocalDate date;
    private String productName;
    private Integer calories;
    private Double price;

    // Getters dhe Setters
    public Integer getEntryId() { return entryId; }
    public void setEntryId(Integer entryId) { this.entryId = entryId; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Integer getCalories() { return calories; }
    public void setCalories(Integer calories) { this.calories = calories; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
