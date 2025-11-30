package com.gymrat.workouttracker.config;

import com.gymrat.workouttracker.entity.Exercise;
import com.gymrat.workouttracker.repository.ExerciseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final ExerciseRepository exerciseRepository;

    public DataLoader(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (exerciseRepository.count() == 0) {
            seedExercises();
        }
    }

    private void seedExercises() {
        List<Exercise> exercises = Arrays.asList(
                // Chest exercises
                createExercise("Bench Press", "Barbell", "Chest"),
                createExercise("Bench Press", "Dumbbell", "Chest"),
                createExercise("Incline Bench Press", "Barbell", "Chest"),
                createExercise("Incline Bench Press", "Dumbbell", "Chest"),
                createExercise("Cable Fly", "Cable", "Chest"),

                // Back exercises
                createExercise("Deadlift", "Barbell", "Back"),
                createExercise("Pull-up", "Bodyweight", "Back"),
                createExercise("Lat Pulldown", "Cable", "Back"),
                createExercise("Barbell Row", "Barbell", "Back"),
                createExercise("Dumbbell Row", "Dumbbell", "Back"),

                // Leg exercises
                createExercise("Squat", "Barbell", "Legs"),
                createExercise("Squat", "Dumbbell", "Legs"),
                createExercise("Leg Press", "Machine", "Legs"),
                createExercise("Romanian Deadlift", "Barbell", "Legs"),
                createExercise("Leg Curl", "Machine", "Legs"),
                createExercise("Leg Extension", "Machine", "Legs"),

                // Shoulder exercises
                createExercise("Overhead Press", "Barbell", "Shoulders"),
                createExercise("Overhead Press", "Dumbbell", "Shoulders"),
                createExercise("Lateral Raise", "Dumbbell", "Shoulders"),
                createExercise("Face Pull", "Cable", "Shoulders"),

                // Arm exercises
                createExercise("Barbell Curl", "Barbell", "Arms"),
                createExercise("Dumbbell Curl", "Dumbbell", "Arms"),
                createExercise("Tricep Pushdown", "Cable", "Arms"),
                createExercise("Skull Crusher", "Barbell", "Arms")
        );

        exerciseRepository.saveAll(exercises);
        System.out.println("Seeded " + exercises.size() + " exercises to the database");
    }

    private Exercise createExercise(String name, String variant, String category) {
        Exercise exercise = new Exercise();
        exercise.setName(name);
        exercise.setVariant(variant);
        exercise.setCategory(category);
        exercise.setIsCustom(false);
        exercise.setCreatedAt(LocalDateTime.now());
        return exercise;
    }
}
