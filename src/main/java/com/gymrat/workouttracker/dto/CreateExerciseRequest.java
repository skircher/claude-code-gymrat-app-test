package com.gymrat.workouttracker.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateExerciseRequest {

    @NotBlank(message = "Exercise name is required")
    private String name;

    @NotBlank(message = "Variant is required")
    private String variant;

    @NotBlank(message = "Category is required")
    private String category;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVariant() {
        return variant;
    }

    public void setVariant(String variant) {
        this.variant = variant;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
