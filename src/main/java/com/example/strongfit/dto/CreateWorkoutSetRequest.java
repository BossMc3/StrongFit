package com.example.strongfit.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public record CreateWorkoutSetRequest(
        @Positive(message = "Greutatea trebuie să fie pozitivă")
        double weightKg,

        @Min(value = 1, message = "Trebuie să faci cel puțin o repetare")
        int reps,

        LocalDate date
) {}