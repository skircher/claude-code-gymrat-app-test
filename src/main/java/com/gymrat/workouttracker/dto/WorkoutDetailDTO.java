package com.gymrat.workouttracker.dto;

import com.gymrat.workouttracker.entity.Workout;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class WorkoutDetailDTO {

    private Long id;
    private String name;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long totalDuration;
    private String status;
    private List<WorkoutExerciseDTO> exercises;
    private LocalDateTime createdAt;

    public WorkoutDetailDTO() {
    }

    public WorkoutDetailDTO(Long id, String name, LocalDateTime startTime, LocalDateTime endTime, Long totalDuration, String status, List<WorkoutExerciseDTO> exercises, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.totalDuration = totalDuration;
        this.status = status;
        this.exercises = exercises;
        this.createdAt = createdAt;
    }

    public static WorkoutDetailDTO fromEntity(Workout workout) {
        return new WorkoutDetailDTO(
                workout.getId(),
                workout.getName(),
                workout.getStartTime(),
                workout.getEndTime(),
                workout.getTotalDuration(),
                workout.getStatus().name(),
                workout.getWorkoutExercises().stream()
                        .map(WorkoutExerciseDTO::fromEntity)
                        .collect(Collectors.toList()),
                workout.getCreatedAt()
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

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Long getTotalDuration() {
        return totalDuration;
    }

    public void setTotalDuration(Long totalDuration) {
        this.totalDuration = totalDuration;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<WorkoutExerciseDTO> getExercises() {
        return exercises;
    }

    public void setExercises(List<WorkoutExerciseDTO> exercises) {
        this.exercises = exercises;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
