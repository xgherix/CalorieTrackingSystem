package com.ct.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Exercise {

    private Integer exerciseId; // DB-generated
    private final int userId;
    private final LocalDate date;
    private final ExerciseType type;
    private final int durationMinutes;
    private final int caloriesBurned;

    // ---------------- Constructor ----------------

    public Exercise(
            int userId,
            LocalDate date,
            ExerciseType type,
            int durationMinutes,
            int caloriesBurned
    ) {
        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid userId");
        }
        this.userId = userId;
        this.date = Objects.requireNonNull(date, "date cannot be null");
        this.type = Objects.requireNonNull(type, "type cannot be null");

        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("durationMinutes must be > 0");
        }
        if (caloriesBurned <= 0) {
            throw new IllegalArgumentException("caloriesBurned must be > 0");
        }

        this.durationMinutes = durationMinutes;
        this.caloriesBurned = caloriesBurned;
    }

    // ---------------- Getters ----------------

    public Integer getExerciseId() {
        return exerciseId;
    }

    public int getUserId() {
        return userId;
    }

    public LocalDate getDate() {
        return date;
    }

    public ExerciseType getType() {
        return type;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    // ---------------- Package-private setter ----------------
    // ONLY repository should call this

    void setExerciseId(Integer exerciseId) {
        this.exerciseId = exerciseId;
    }
}
