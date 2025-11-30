package com.gymrat.workouttracker.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CreateSetRequest {

    @NotNull(message = "Reps is required")
    @Min(value = 0, message = "Reps must be non-negative")
    private Integer reps;

    @NotNull(message = "Weight is required")
    @Min(value = 0, message = "Weight must be non-negative")
    private Double weight;

    private Long duration;

    private Long restDuration;

    public Integer getReps() {
        return reps;
    }

    public void setReps(Integer reps) {
        this.reps = reps;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Long getDuration() {
        return duration;
    }

    public void setDuration(Long duration) {
        this.duration = duration;
    }

    public Long getRestDuration() {
        return restDuration;
    }

    public void setRestDuration(Long restDuration) {
        this.restDuration = restDuration;
    }
}
