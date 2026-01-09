package com.ct.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Task {

    private Integer taskId; // DB-generated
    private final int userId;
    private final int trainerId;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String description;

    // ---------------- Constructor ----------------

    public Task(
            int userId,
            int trainerId,
            LocalDate startDate,
            LocalDate endDate,
            String description
    ) {
        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid userId");
        }
        if (trainerId <= 0) {
            throw new IllegalArgumentException("Invalid trainerId");
        }

        this.userId = userId;
        this.trainerId = trainerId;

        this.startDate = Objects.requireNonNull(startDate, "startDate cannot be null");
        this.endDate = Objects.requireNonNull(endDate, "endDate cannot be null");

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("endDate cannot be before startDate");
        }

        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("description cannot be empty");
        }
        this.description = description;
    }

    // ---------------- Getters ----------------

    public Integer getTaskId() {
        return taskId;
    }

    public int getUserId() {
        return userId;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getDescription() {
        return description;
    }

    // ---------------- Package-private setter ----------------
    // ONLY repository should call this

    void setTaskId(Integer taskId) {
        this.taskId = taskId;
    }
}
