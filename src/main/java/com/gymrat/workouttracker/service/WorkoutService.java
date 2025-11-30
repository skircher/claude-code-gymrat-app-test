package com.gymrat.workouttracker.service;

import com.gymrat.workouttracker.dto.CreateWorkoutRequest;
import com.gymrat.workouttracker.dto.WorkoutDetailDTO;
import com.gymrat.workouttracker.dto.WorkoutSummaryDTO;
import com.gymrat.workouttracker.entity.Workout;
import com.gymrat.workouttracker.repository.WorkoutRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkoutService {

    private final WorkoutRepository workoutRepository;

    public WorkoutService(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }

    public List<WorkoutSummaryDTO> getAllWorkouts() {
        return workoutRepository.findAllByOrderByStartTimeDesc().stream()
                .map(WorkoutSummaryDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public WorkoutDetailDTO getWorkoutById(Long id) {
        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workout not found with id: " + id));
        return WorkoutDetailDTO.fromEntity(workout);
    }

    @Transactional
    public WorkoutDetailDTO createWorkout(CreateWorkoutRequest request) {
        Workout workout = new Workout();
        workout.setName(request.getName());
        workout.setStartTime(LocalDateTime.now());
        workout.setStatus(Workout.WorkoutStatus.IN_PROGRESS);
        workout.setCreatedAt(LocalDateTime.now());

        Workout saved = workoutRepository.save(workout);
        return WorkoutDetailDTO.fromEntity(saved);
    }

    @Transactional
    public WorkoutDetailDTO updateWorkout(Long id, CreateWorkoutRequest request) {
        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workout not found with id: " + id));

        workout.setName(request.getName());

        Workout updated = workoutRepository.save(workout);
        return WorkoutDetailDTO.fromEntity(updated);
    }

    @Transactional
    public WorkoutDetailDTO completeWorkout(Long id) {
        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workout not found with id: " + id));

        if (workout.getStatus() == Workout.WorkoutStatus.COMPLETED) {
            throw new RuntimeException("Workout is already completed");
        }

        workout.complete();

        Workout updated = workoutRepository.save(workout);
        return WorkoutDetailDTO.fromEntity(updated);
    }

    @Transactional
    public void deleteWorkout(Long id) {
        Workout workout = workoutRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workout not found with id: " + id));

        workoutRepository.delete(workout);
    }
}
