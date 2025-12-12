package com.ct.service;

import com.ct.domain.HealthMonitoring;
import com.ct.repository.HealthMonitoringRepository;

import java.util.List;

public class HealthMonitoringService {
    private final HealthMonitoringRepository healthRepo;

    public HealthMonitoringService(HealthMonitoringRepository healthRepo) {
        this.healthRepo = healthRepo;
    }

    public void recordHealthData(HealthMonitoring h) throws Exception {
        healthRepo.insert(h);
    }

    public List<HealthMonitoring> getUserHealthData(int userId) throws Exception {
        return healthRepo.findByUser(userId);
    }
}
