package com.gymrat.workouttracker.dto;

import com.gymrat.workouttracker.entity.ExerciseSet;

import java.time.LocalDateTime;

public class ExerciseSetDTO {

    private Long id;
    private Integer setNumber;
    private Integer reps;
    private Double weight;
    private Long duration;
    private Long restDuration;
    private Boolean completed;
    private LocalDateTime createdAt;

    public ExerciseSetDTO() {
    }

    public ExerciseSetDTO(Long id, Integer setNumber, Integer reps, Double weight, Long duration, Long restDuration, Boolean completed, LocalDateTime createdAt) {
        this.id = id;
        this.setNumber = setNumber;
        this.reps = reps;
        this.weight = weight;
        this.duration = duration;
        this.restDuration = restDuration;
        this.completed = completed;
        this.createdAt = createdAt;
    }

    public static ExerciseSetDTO fromEntity(ExerciseSet set) {
        return new ExerciseSetDTO(
                set.getId(),
                set.getSetNumber(),
                set.getReps(),
                set.getWeight(),
                set.getDuration(),
                set.getRestDuration(),
                set.getCompleted(),
                set.getCreatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSetNumber() {
        return setNumber;
    }

    public void setSetNumber(Integer setNumber) {
        this.setNumber = setNumber;
    }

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

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
