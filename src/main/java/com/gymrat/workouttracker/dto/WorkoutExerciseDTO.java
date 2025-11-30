package com.gymrat.workouttracker.dto;

import com.gymrat.workouttracker.entity.WorkoutExercise;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class WorkoutExerciseDTO {

    private Long id;
    private ExerciseDTO exercise;
    private Integer orderIndex;
    private Integer plannedSets;
    private List<ExerciseSetDTO> sets;
    private LocalDateTime createdAt;

    public WorkoutExerciseDTO() {
    }

    public WorkoutExerciseDTO(Long id, ExerciseDTO exercise, Integer orderIndex, Integer plannedSets, List<ExerciseSetDTO> sets, LocalDateTime createdAt) {
        this.id = id;
        this.exercise = exercise;
        this.orderIndex = orderIndex;
        this.plannedSets = plannedSets;
        this.sets = sets;
        this.createdAt = createdAt;
    }

    public static WorkoutExerciseDTO fromEntity(WorkoutExercise workoutExercise) {
        return new WorkoutExerciseDTO(
                workoutExercise.getId(),
                ExerciseDTO.fromEntity(workoutExercise.getExercise()),
                workoutExercise.getOrderIndex(),
                workoutExercise.getPlannedSets(),
                workoutExercise.getSets().stream()
                        .map(ExerciseSetDTO::fromEntity)
                        .collect(Collectors.toList()),
                workoutExercise.getCreatedAt()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ExerciseDTO getExercise() {
        return exercise;
    }

    public void setExercise(ExerciseDTO exercise) {
        this.exercise = exercise;
    }

    public Integer getOrderIndex() {
        return orderIndex;
    }

    public void setOrderIndex(Integer orderIndex) {
        this.orderIndex = orderIndex;
    }

    public Integer getPlannedSets() {
        return plannedSets;
    }

    public void setPlannedSets(Integer plannedSets) {
        this.plannedSets = plannedSets;
    }

    public List<ExerciseSetDTO> getSets() {
        return sets;
    }

    public void setSets(List<ExerciseSetDTO> sets) {
        this.sets = sets;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
