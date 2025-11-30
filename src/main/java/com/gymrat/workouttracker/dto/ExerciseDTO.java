package com.gymrat.workouttracker.dto;

import com.gymrat.workouttracker.entity.Exercise;

import java.time.LocalDateTime;

public class ExerciseDTO {

    private Long id;
    private String name;
    private String variant;
    private String category;
    private Boolean isCustom;
    private LocalDateTime createdAt;

    public ExerciseDTO() {
    }

    public ExerciseDTO(Long id, String name, String variant, String category, Boolean isCustom, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.variant = variant;
        this.category = category;
        this.isCustom = isCustom;
        this.createdAt = createdAt;
    }

    public static ExerciseDTO fromEntity(Exercise exercise) {
        return new ExerciseDTO(
                exercise.getId(),
                exercise.getName(),
                exercise.getVariant(),
                exercise.getCategory(),
                exercise.getIsCustom(),
                exercise.getCreatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Boolean getIsCustom() {
        return isCustom;
    }

    public void setIsCustom(Boolean isCustom) {
        this.isCustom = isCustom;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
