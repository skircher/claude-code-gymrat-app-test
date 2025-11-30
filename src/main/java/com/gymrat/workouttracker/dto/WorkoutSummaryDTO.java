package com.gymrat.workouttracker.dto;

import com.gymrat.workouttracker.entity.Workout;

import java.time.LocalDateTime;

public class WorkoutSummaryDTO {

    private Long id;
    private String name;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Long totalDuration;
    private String status;
    private Integer exerciseCount;
    private LocalDateTime createdAt;

    public WorkoutSummaryDTO() {
    }

    public WorkoutSummaryDTO(Long id, String name, LocalDateTime startTime, LocalDateTime endTime, Long totalDuration, String status, Integer exerciseCount, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.totalDuration = totalDuration;
        this.status = status;
        this.exerciseCount = exerciseCount;
        this.createdAt = createdAt;
    }

    public static WorkoutSummaryDTO fromEntity(Workout workout) {
        return new WorkoutSummaryDTO(
                workout.getId(),
                workout.getName(),
                workout.getStartTime(),
                workout.getEndTime(),
                workout.getTotalDuration(),
                workout.getStatus().name(),
                workout.getWorkoutExercises().size(),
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

    public Integer getExerciseCount() {
        return exerciseCount;
    }

    public void setExerciseCount(Integer exerciseCount) {
        this.exerciseCount = exerciseCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
