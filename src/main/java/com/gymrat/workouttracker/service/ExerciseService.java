package com.gymrat.workouttracker.service;

import com.gymrat.workouttracker.dto.CreateExerciseRequest;
import com.gymrat.workouttracker.dto.ExerciseDTO;
import com.gymrat.workouttracker.entity.Exercise;
import com.gymrat.workouttracker.repository.ExerciseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public ExerciseService(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    public List<ExerciseDTO> getAllExercises() {
        return exerciseRepository.findAll().stream()
                .map(ExerciseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public ExerciseDTO getExerciseById(Long id) {
        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercise not found with id: " + id));
        return ExerciseDTO.fromEntity(exercise);
    }

    @Transactional
    public ExerciseDTO createCustomExercise(CreateExerciseRequest request) {
        Exercise exercise = new Exercise();
        exercise.setName(request.getName());
        exercise.setVariant(request.getVariant());
        exercise.setCategory(request.getCategory());
        exercise.setIsCustom(true);
        exercise.setCreatedAt(LocalDateTime.now());

        Exercise saved = exerciseRepository.save(exercise);
        return ExerciseDTO.fromEntity(saved);
    }

    @Transactional
    public ExerciseDTO updateExercise(Long id, CreateExerciseRequest request) {
        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercise not found with id: " + id));

        if (!exercise.getIsCustom()) {
            throw new RuntimeException("Cannot update non-custom exercise");
        }

        exercise.setName(request.getName());
        exercise.setVariant(request.getVariant());
        exercise.setCategory(request.getCategory());

        Exercise updated = exerciseRepository.save(exercise);
        return ExerciseDTO.fromEntity(updated);
    }

    @Transactional
    public void deleteExercise(Long id) {
        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercise not found with id: " + id));

        if (!exercise.getIsCustom()) {
            throw new RuntimeException("Cannot delete non-custom exercise");
        }

        exerciseRepository.delete(exercise);
    }
}
