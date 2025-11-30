package com.gymrat.workouttracker.controller;

import com.gymrat.workouttracker.dto.CreateSetRequest;
import com.gymrat.workouttracker.dto.ExerciseSetDTO;
import com.gymrat.workouttracker.service.ExerciseSetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ExerciseSetController {

    private final ExerciseSetService exerciseSetService;

    public ExerciseSetController(ExerciseSetService exerciseSetService) {
        this.exerciseSetService = exerciseSetService;
    }

    @GetMapping("/workout-exercises/{workoutExerciseId}/sets")
    public ResponseEntity<List<ExerciseSetDTO>> getSetsForWorkoutExercise(@PathVariable Long workoutExerciseId) {
        List<ExerciseSetDTO> sets = exerciseSetService.getSetsForWorkoutExercise(workoutExerciseId);
        return ResponseEntity.ok(sets);
    }

    @PostMapping("/workout-exercises/{workoutExerciseId}/sets")
    public ResponseEntity<ExerciseSetDTO> createSet(
            @PathVariable Long workoutExerciseId,
            @Valid @RequestBody CreateSetRequest request) {
        ExerciseSetDTO set = exerciseSetService.createSet(workoutExerciseId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(set);
    }

    @PutMapping("/sets/{setId}")
    public ResponseEntity<ExerciseSetDTO> updateSet(
            @PathVariable Long setId,
            @Valid @RequestBody CreateSetRequest request) {
        ExerciseSetDTO set = exerciseSetService.updateSet(setId, request);
        return ResponseEntity.ok(set);
    }

    @PostMapping("/sets/{setId}/complete")
    public ResponseEntity<ExerciseSetDTO> completeSet(@PathVariable Long setId) {
        ExerciseSetDTO set = exerciseSetService.completeSet(setId);
        return ResponseEntity.ok(set);
    }

    @DeleteMapping("/sets/{setId}")
    public ResponseEntity<Void> deleteSet(@PathVariable Long setId) {
        exerciseSetService.deleteSet(setId);
        return ResponseEntity.noContent().build();
    }
}
