package com.example.strongfit.dto;

import com.example.strongfit.model.WorkoutSet;

import java.util.List;

public class ExerciseProgressDTO {

    private String exerciseName;
    private int totalSets;
    private double maxWeightKg;
    private double totalVolumeKg;
    private double estimated1Rm;
    private List<WorkoutSet> history;

    public ExerciseProgressDTO(String exerciseName, int totalSets, double maxWeightKg, double totalVolumeKg, double estimated1Rm, List<WorkoutSet> history) {
        this.exerciseName = exerciseName;
        this.totalSets = totalSets;
        this.maxWeightKg = maxWeightKg;
        this.totalVolumeKg = totalVolumeKg;
        this.estimated1Rm = estimated1Rm;
        this.history = history;
    }

    public String getExerciseName() { return exerciseName; }
    public int getTotalSets() { return totalSets; }
    public double getMaxWeightKg() { return maxWeightKg; }
    public double getTotalVolumeKg() { return totalVolumeKg; }
    public double getEstimated1Rm() { return estimated1Rm; }
    public List<WorkoutSet> getHistory() { return history; }
}
