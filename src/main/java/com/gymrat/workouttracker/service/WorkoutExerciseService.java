package com.gymrat.workouttracker.service;

import com.gymrat.workouttracker.dto.AddExerciseToWorkoutRequest;
import com.gymrat.workouttracker.dto.WorkoutExerciseDTO;
import com.gymrat.workouttracker.entity.Exercise;
import com.gymrat.workouttracker.entity.Workout;
import com.gymrat.workouttracker.entity.WorkoutExercise;
import com.gymrat.workouttracker.repository.ExerciseRepository;
import com.gymrat.workouttracker.repository.WorkoutExerciseRepository;
import com.gymrat.workouttracker.repository.WorkoutRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class WorkoutExerciseService {

    private final WorkoutRepository workoutRepository;
    private final ExerciseRepository exerciseRepository;
    private final WorkoutExerciseRepository workoutExerciseRepository;

    public WorkoutExerciseService(WorkoutRepository workoutRepository,
                                 ExerciseRepository exerciseRepository,
                                 WorkoutExerciseRepository workoutExerciseRepository) {
        this.workoutRepository = workoutRepository;
        this.exerciseRepository = exerciseRepository;
        this.workoutExerciseRepository = workoutExerciseRepository;
    }

    @Transactional
    public WorkoutExerciseDTO addExerciseToWorkout(Long workoutId, AddExerciseToWorkoutRequest request) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found with id: " + workoutId));

        if (workout.getStatus() == Workout.WorkoutStatus.COMPLETED) {
            throw new RuntimeException("Cannot add exercises to completed workout");
        }

        Exercise exercise = exerciseRepository.findById(request.getExerciseId())
                .orElseThrow(() -> new RuntimeException("Exercise not found with id: " + request.getExerciseId()));

        WorkoutExercise workoutExercise = new WorkoutExercise();
        workoutExercise.setWorkout(workout);
        workoutExercise.setExercise(exercise);
        workoutExercise.setPlannedSets(request.getPlannedSets());
        workoutExercise.setOrderIndex(workout.getWorkoutExercises().size());
        workoutExercise.setCreatedAt(LocalDateTime.now());

        WorkoutExercise saved = workoutExerciseRepository.save(workoutExercise);
        return WorkoutExerciseDTO.fromEntity(saved);
    }

    @Transactional
    public void removeExerciseFromWorkout(Long workoutId, Long workoutExerciseId) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found with id: " + workoutId));

        if (workout.getStatus() == Workout.WorkoutStatus.COMPLETED) {
            throw new RuntimeException("Cannot remove exercises from completed workout");
        }

        WorkoutExercise workoutExercise = workoutExerciseRepository.findById(workoutExerciseId)
                .orElseThrow(() -> new RuntimeException("Workout exercise not found with id: " + workoutExerciseId));

        if (!workoutExercise.getWorkout().getId().equals(workoutId)) {
            throw new RuntimeException("Workout exercise does not belong to this workout");
        }

        workoutExerciseRepository.delete(workoutExercise);
    }
}
