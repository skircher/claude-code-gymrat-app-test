package com.gymrat.workouttracker.controller;

import com.gymrat.workouttracker.dto.AddExerciseToWorkoutRequest;
import com.gymrat.workouttracker.dto.CreateWorkoutRequest;
import com.gymrat.workouttracker.dto.WorkoutDetailDTO;
import com.gymrat.workouttracker.dto.WorkoutExerciseDTO;
import com.gymrat.workouttracker.dto.WorkoutSummaryDTO;
import com.gymrat.workouttracker.service.WorkoutExerciseService;
import com.gymrat.workouttracker.service.WorkoutService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workouts")
public class WorkoutController {

    private final WorkoutService workoutService;
    private final WorkoutExerciseService workoutExerciseService;

    public WorkoutController(WorkoutService workoutService, WorkoutExerciseService workoutExerciseService) {
        this.workoutService = workoutService;
        this.workoutExerciseService = workoutExerciseService;
    }

    @GetMapping
    public ResponseEntity<List<WorkoutSummaryDTO>> getAllWorkouts() {
        List<WorkoutSummaryDTO> workouts = workoutService.getAllWorkouts();
        return ResponseEntity.ok(workouts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutDetailDTO> getWorkoutById(@PathVariable Long id) {
        WorkoutDetailDTO workout = workoutService.getWorkoutById(id);
        return ResponseEntity.ok(workout);
    }

    @PostMapping
    public ResponseEntity<WorkoutDetailDTO> createWorkout(@Valid @RequestBody CreateWorkoutRequest request) {
        WorkoutDetailDTO workout = workoutService.createWorkout(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(workout);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkoutDetailDTO> updateWorkout(@PathVariable Long id, @Valid @RequestBody CreateWorkoutRequest request) {
        WorkoutDetailDTO workout = workoutService.updateWorkout(id, request);
        return ResponseEntity.ok(workout);
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<WorkoutDetailDTO> completeWorkout(@PathVariable Long id) {
        WorkoutDetailDTO workout = workoutService.completeWorkout(id);
        return ResponseEntity.ok(workout);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkout(@PathVariable Long id) {
        workoutService.deleteWorkout(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{workoutId}/exercises")
    public ResponseEntity<WorkoutExerciseDTO> addExerciseToWorkout(
            @PathVariable Long workoutId,
            @Valid @RequestBody AddExerciseToWorkoutRequest request) {
        WorkoutExerciseDTO workoutExercise = workoutExerciseService.addExerciseToWorkout(workoutId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(workoutExercise);
    }

    @DeleteMapping("/{workoutId}/exercises/{workoutExerciseId}")
    public ResponseEntity<Void> removeExerciseFromWorkout(
            @PathVariable Long workoutId,
            @PathVariable Long workoutExerciseId) {
        workoutExerciseService.removeExerciseFromWorkout(workoutId, workoutExerciseId);
        return ResponseEntity.noContent().build();
    }
}
