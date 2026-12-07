package com.example.strongfit.repository;

import com.example.strongfit.model.WorkoutSet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutSetRepository extends JpaRepository<WorkoutSet, Long> {
    List<WorkoutSet> findByExerciseId(Long exerciseId);
    Page<WorkoutSet> findByExerciseId(Long exerciseId, Pageable pageable);
}
