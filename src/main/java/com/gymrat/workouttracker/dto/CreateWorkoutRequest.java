package com.gymrat.workouttracker.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateWorkoutRequest {

    @NotBlank(message = "Workout name is required")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
