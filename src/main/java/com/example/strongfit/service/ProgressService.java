package com.example.strongfit.service;

import com.example.strongfit.dto.ExerciseProgressDTO;
import com.example.strongfit.exception.ResourceNotFoundException;
import com.example.strongfit.model.Exercise;
import com.example.strongfit.model.WorkoutSet;
import com.example.strongfit.repository.ExerciseRepository;
import com.example.strongfit.repository.WorkoutSetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgressService {

    private final ExerciseRepository exerciseRepository;
    private final WorkoutSetRepository setRepository;

    public ProgressService(ExerciseRepository exerciseRepository, WorkoutSetRepository setRepository) {
        this.exerciseRepository = exerciseRepository;
        this.setRepository = setRepository;
    }

    public ExerciseProgressDTO calculateProgress(Long exerciseId) {
        Exercise exercise = exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new ResourceNotFoundException("Exercitiul cu ID-ul " + exerciseId + " nu exista!"));

        List<WorkoutSet> sets = setRepository.findByExerciseId(exerciseId);

        double maxWeight = 0.0;
        double totalVolume = 0.0;

        for (WorkoutSet s : sets) {
            if (s.getWeightKg() > maxWeight) {
                maxWeight = s.getWeightKg();
            }
            totalVolume += s.getWeightKg() * s.getReps();
        }

        return new ExerciseProgressDTO(
                exercise.getName(),
                sets.size(),
                maxWeight,
                totalVolume,
                sets
        );
    }
}