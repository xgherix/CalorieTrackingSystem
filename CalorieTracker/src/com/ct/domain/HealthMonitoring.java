package com.ct.domain;

import java.time.LocalDate;

public class HealthMonitoring {
    private Integer monitorId;
    private Integer userId;
    private LocalDate date;
    private String bloodPressure;
    private Integer heartRate;
    private String notes;

    // Getters dhe Setters
    public Integer getMonitorId() { return monitorId; }
    public void setMonitorId(Integer monitorId) { this.monitorId = monitorId; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getBloodPressure() { return bloodPressure; }
    public void setBloodPressure(String bloodPressure) { this.bloodPressure = bloodPressure; }

    public Integer getHeartRate() { return heartRate; }
    public void setHeartRate(Integer heartRate) { this.heartRate = heartRate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
