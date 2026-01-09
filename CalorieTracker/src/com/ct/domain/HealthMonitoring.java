package com.ct.domain;

import java.time.LocalDate;
import java.util.Objects;

public class HealthMonitoring {

    private Integer monitorId; // DB-generated
    private final int userId;
    private final LocalDate date;
    private final BloodPressure bloodPressure;
    private final int heartRate;
    private final String notes;

    // ---------------- Constructor ----------------

    public HealthMonitoring(
            int userId,
            LocalDate date,
            BloodPressure bloodPressure,
            int heartRate,
            String notes
    ) {
        if (userId <= 0) {
            throw new IllegalArgumentException("Invalid userId");
        }
        this.userId = userId;

        this.date = Objects.requireNonNull(date, "date cannot be null");
        this.bloodPressure = Objects.requireNonNull(bloodPressure, "bloodPressure cannot be null");

        if (heartRate < 30 || heartRate > 250) {
            throw new IllegalArgumentException("Invalid heart rate");
        }
        this.heartRate = heartRate;

        this.notes = notes; // optional
    }

    // ---------------- Getters ----------------

    public Integer getMonitorId() {
        return monitorId;
    }

    public int getUserId() {
        return userId;
    }

    public LocalDate getDate() {
        return date;
    }

    public BloodPressure getBloodPressure() {
        return bloodPressure;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public String getNotes() {
        return notes;
    }

    // ---------------- Package-private setter ----------------
    // ONLY repository should set this

    void setMonitorId(Integer monitorId) {
        this.monitorId = monitorId;
    }
}
