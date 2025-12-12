package com.ct.service;

import com.ct.domain.Exercise;
import com.ct.repository.ExerciseRepository;

public class ExerciseService {
    private final ExerciseRepository exerciseRepo;

    public ExerciseService(ExerciseRepository exerciseRepo) {
        this.exerciseRepo = exerciseRepo;
    }

    public void addExercise(Exercise e) throws Exception {
        if (e.getCaloriesBurned() == null || e.getCaloriesBurned() <= 0)
            throw new IllegalArgumentException("Kaloritë e djegura duhet të jenë > 0");
        exerciseRepo.insert(e);
    }
}
