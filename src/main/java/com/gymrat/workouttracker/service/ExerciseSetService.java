package com.gymrat.workouttracker.service;

import com.gymrat.workouttracker.dto.CreateSetRequest;
import com.gymrat.workouttracker.dto.ExerciseSetDTO;
import com.gymrat.workouttracker.entity.ExerciseSet;
import com.gymrat.workouttracker.entity.WorkoutExercise;
import com.gymrat.workouttracker.repository.ExerciseSetRepository;
import com.gymrat.workouttracker.repository.WorkoutExerciseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExerciseSetService {

    private final ExerciseSetRepository exerciseSetRepository;
    private final WorkoutExerciseRepository workoutExerciseRepository;

    public ExerciseSetService(ExerciseSetRepository exerciseSetRepository,
                             WorkoutExerciseRepository workoutExerciseRepository) {
        this.exerciseSetRepository = exerciseSetRepository;
        this.workoutExerciseRepository = workoutExerciseRepository;
    }

    public List<ExerciseSetDTO> getSetsForWorkoutExercise(Long workoutExerciseId) {
        return exerciseSetRepository.findByWorkoutExerciseIdOrderBySetNumber(workoutExerciseId).stream()
                .map(ExerciseSetDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public ExerciseSetDTO createSet(Long workoutExerciseId, CreateSetRequest request) {
        WorkoutExercise workoutExercise = workoutExerciseRepository.findById(workoutExerciseId)
                .orElseThrow(() -> new RuntimeException("Workout exercise not found with id: " + workoutExerciseId));

        int nextSetNumber = workoutExercise.getSets().size() + 1;

        ExerciseSet exerciseSet = new ExerciseSet();
        exerciseSet.setWorkoutExercise(workoutExercise);
        exerciseSet.setSetNumber(nextSetNumber);
        exerciseSet.setReps(request.getReps());
        exerciseSet.setWeight(request.getWeight());
        exerciseSet.setDuration(request.getDuration());
        exerciseSet.setRestDuration(request.getRestDuration());
        exerciseSet.setCompleted(false);
        exerciseSet.setCreatedAt(LocalDateTime.now());

        ExerciseSet saved = exerciseSetRepository.save(exerciseSet);
        return ExerciseSetDTO.fromEntity(saved);
    }

    @Transactional
    public ExerciseSetDTO updateSet(Long setId, CreateSetRequest request) {
        ExerciseSet exerciseSet = exerciseSetRepository.findById(setId)
                .orElseThrow(() -> new RuntimeException("Exercise set not found with id: " + setId));

        exerciseSet.setReps(request.getReps());
        exerciseSet.setWeight(request.getWeight());
        exerciseSet.setDuration(request.getDuration());
        exerciseSet.setRestDuration(request.getRestDuration());

        ExerciseSet updated = exerciseSetRepository.save(exerciseSet);
        return ExerciseSetDTO.fromEntity(updated);
    }

    @Transactional
    public ExerciseSetDTO completeSet(Long setId) {
        ExerciseSet exerciseSet = exerciseSetRepository.findById(setId)
                .orElseThrow(() -> new RuntimeException("Exercise set not found with id: " + setId));

        exerciseSet.setCompleted(true);

        ExerciseSet updated = exerciseSetRepository.save(exerciseSet);
        return ExerciseSetDTO.fromEntity(updated);
    }

    @Transactional
    public void deleteSet(Long setId) {
        ExerciseSet exerciseSet = exerciseSetRepository.findById(setId)
                .orElseThrow(() -> new RuntimeException("Exercise set not found with id: " + setId));

        exerciseSetRepository.delete(exerciseSet);
    }
}
