package com.ct.service;

import com.ct.domain.FoodEntry;
import com.ct.domain.User;
import com.ct.repository.FoodEntryRepository;
import com.ct.repository.UserRepository;

import java.time.LocalDate;

public class FoodService {
    private final FoodEntryRepository foodRepo;
    private final UserRepository userRepo;

    public FoodService(FoodEntryRepository foodRepo, UserRepository userRepo) {
        this.foodRepo = foodRepo;
        this.userRepo = userRepo;
    }

    public boolean addFoodEntry(FoodEntry e) throws Exception {
        if (e.getCalories() == null || e.getCalories() <= 0)
            throw new IllegalArgumentException("Kaloritë duhet të jenë > 0");
        if (e.getDate() == null) e.setDate(LocalDate.now());

        foodRepo.insert(e);

        User u = userRepo.findById(e.getUserId());
        int totalToday = foodRepo.sumDailyCalories(e.getUserId(), e.getDate());
        return totalToday > (u.getDailyCalorieLimit() == null ? 2500 : u.getDailyCalorieLimit());
    }
}
