package com.example.strongfit.controller;

import com.example.strongfit.dto.CreateWorkoutSetRequest;
import com.example.strongfit.exception.ResourceNotFoundException;
import com.example.strongfit.model.Exercise;
import com.example.strongfit.model.WorkoutSet;
import com.example.strongfit.repository.ExerciseRepository;
import com.example.strongfit.repository.WorkoutSetRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sets")
public class WorkoutSetController {

    private final WorkoutSetRepository setRepository;
    private final ExerciseRepository exerciseRepository;

    public WorkoutSetController(WorkoutSetRepository setRepository, ExerciseRepository exerciseRepository) {
        this.setRepository = setRepository;
        this.exerciseRepository = exerciseRepository;
    }

    @GetMapping
    public List<WorkoutSet> getAllSets() {
        return setRepository.findAll();
    }

    @GetMapping("/exercise/{exerciseId}/paged")
    public Page<WorkoutSet> getSetsByExercise(
            @PathVariable Long exerciseId,
            @PageableDefault(size = 10, sort = "date", direction = Sort.Direction.DESC) Pageable pageable) {
        return  setRepository.findByExerciseId(exerciseId, pageable);
    }

    @GetMapping("/exercise/{exerciseId}")
    public Page<WorkoutSet> getSetsByExercise(
            @PathVariable Long exerciseId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate endDate,
            @PageableDefault(size = 10, sort = "date", direction = Sort.Direction.DESC)Pageable pageable) {

        if (startDate != null && endDate != null) {
            return setRepository.findByExerciseIdAndDateBetween(exerciseId, startDate, endDate, pageable);
        }
        return setRepository.findByExerciseId(exerciseId, pageable);
    }

    @PostMapping("/exercise/{exerciseId}")
    public WorkoutSet addSet(@PathVariable Long exerciseId, @Valid @RequestBody CreateWorkoutSetRequest request) {
        Exercise exercise = exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new ResourceNotFoundException("Exercitiul cu ID-ul " + exerciseId + " nu exista!"));

        WorkoutSet newSet = new WorkoutSet();
        newSet.setWeightKg(request.weightKg());
        newSet.setReps(request.reps());
        newSet.setDate(request.date() != null ? request.date() : LocalDate.now());
        newSet.setExercise(exercise);

        return setRepository.save(newSet);
    }
}
