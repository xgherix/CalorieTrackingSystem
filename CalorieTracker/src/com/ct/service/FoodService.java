package com.ct.service;

import com.ct.domain.FoodEntry;
import com.ct.domain.FoodEntryRepository;
import com.ct.domain.User;
import com.ct.domain.UserRepository;

import java.sql.SQLException;

public class FoodService {

    private final FoodEntryRepository foodRepo;
    private final UserRepository userRepo;

    public FoodService(FoodEntryRepository foodRepo, UserRepository userRepo) {
        this.foodRepo = foodRepo;
        this.userRepo = userRepo;
    }

    public AddFoodResult addFoodEntry(FoodEntry entry) {

        try {
            foodRepo.insert(entry);

            User user = userRepo.findById(entry.getUserId());
            if (user == null) {
                throw new IllegalStateException("User not found for food entry");
            }

            int totalToday = foodRepo.sumDailyCalories(
                    entry.getUserId(),
                    entry.getDate()
            );

            int dailyLimit = user.getDailyCalorieLimit();
            boolean exceeded = totalToday > dailyLimit;

            return new AddFoodResult(totalToday, dailyLimit, exceeded);

        } catch (SQLException e) {
            throw new RuntimeException("Error while adding food entry", e);
        }
    }

    // ---------------- Result type ----------------

    public record AddFoodResult(
            int totalCaloriesToday,
            int dailyLimit,
            boolean limitExceeded
    ) {}
}
