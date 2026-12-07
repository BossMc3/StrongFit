package com.example.strongfit.service;

import com.example.strongfit.dto.ExerciseProgressDTO;
import com.example.strongfit.exception.ResourceNotFoundException;
import com.example.strongfit.model.Exercise;
import com.example.strongfit.model.WorkoutSet;
import com.example.strongfit.repository.ExerciseRepository;
import com.example.strongfit.repository.WorkoutSetRepository;
import static org.junit.jupiter.api.Assertions.assertEquals;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.springframework.test.util.AssertionErrors.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ProgressServiceTest {

    @Mock
    private ExerciseRepository exerciseRepository;

    @Mock
    private WorkoutSetRepository workoutSetRepository;

    @InjectMocks
    private ProgressService progressService;

    @Test
    void shouldCalculateProgressCorrectly(){
        Exercise bench = new Exercise();
        bench.setId(1L);
        bench.setName("Bench Press");
        bench.setMuscleGroup("CHEST");

        List<WorkoutSet> sets = List.of(
                new WorkoutSet(1L, 80.0, 8, LocalDate.now(), bench),
                new WorkoutSet(2L, 100.0, 5, LocalDate.now(), bench)
        );

        when(exerciseRepository.findById(1L)).thenReturn(Optional.of(bench));
        when(workoutSetRepository.findByExerciseId(1L)).thenReturn(sets);

        ExerciseProgressDTO result = progressService.calculateProgress(1L);

        assertEquals("Bench Press", result.getExerciseName());
        assertEquals(2, result.getTotalSets());
        assertEquals(100.0, result.getMaxWeightKg());
        assertEquals(1140.0, result.getTotalVolumeKg());
        assertEquals(116.67, result.getEstimated1Rm());
    }

    @Test
    void shouldThrowExceptionWhenExerciseNotFound(){
        when(exerciseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->{
            progressService.calculateProgress(99L);
        });
    }
}
