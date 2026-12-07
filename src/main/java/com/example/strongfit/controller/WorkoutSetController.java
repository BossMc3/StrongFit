package com.example.strongfit.controller;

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
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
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

    @GetMapping("/exercise/{exerciseId}")
    public List<WorkoutSet> getSetsByExercise(@PathVariable Long exerciseId) {
        return setRepository.findByExerciseId(exerciseId);
    }

    @GetMapping("/exercise/{exerciseId}/paged")
    public Page<WorkoutSet> getSetsByExercise(
            @PathVariable Long exerciseId,
            @PageableDefault(size = 10, sort = "date", direction = Sort.Direction.DESC) Pageable pageable) {
        return  setRepository.findByExerciseId(exerciseId, pageable);
    }

    @PostMapping("/exercise/{exerciseId}")
    public WorkoutSet addSet(@PathVariable Long exerciseId, @Valid @RequestBody WorkoutSet newSet) {
        Exercise exercise = exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new ResourceNotFoundException("Exercitiul cu ID-ul " + exerciseId + " nu exista!"));

        newSet.setId(null);
        newSet.setExercise(exercise);
        if (newSet.getDate() == null) {
            newSet.setDate(LocalDate.now());
        }
        return setRepository.save(newSet);
    }
}
