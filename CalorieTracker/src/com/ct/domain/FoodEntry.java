package com.ct.domain;

import java.time.LocalDate;
import java.util.Objects;

public class FoodEntry {

    private Integer entryId; // DB-generated
    private final int userId;
    private final LocalDate date;
    private final String productName;
    private final int calories;
    private final double price;

    // ---------------- Constructor ----------------

    public FoodEntry(
            int userId,
            LocalDate date,
            String productName,
            int calories,
            double price
    ) {
        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid userId");
        }
        this.userId = userId;

        this.date = Objects.requireNonNull(date, "date cannot be null");

        if (productName == null || productName.trim().isEmpty()) {
            throw new IllegalArgumentException("productName cannot be empty");
        }
        this.productName = productName;

        if (calories <= 0) {
            throw new IllegalArgumentException("calories must be > 0");
        }
        this.calories = calories;

        if (price < 0) {
            throw new IllegalArgumentException("price must be >= 0");
        }
        this.price = price;
    }

    // ---------------- Getters ----------------

    public Integer getEntryId() {
        return entryId;
    }

    public int getUserId() {
        return userId;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getProductName() {
        return productName;
    }

    public int getCalories() {
        return calories;
    }

    public double getPrice() {
        return price;
    }

    // ---------------- Package-private setter ----------------
    // ONLY repository should call this

    void setEntryId(Integer entryId) {
        this.entryId = entryId;
    }
}
