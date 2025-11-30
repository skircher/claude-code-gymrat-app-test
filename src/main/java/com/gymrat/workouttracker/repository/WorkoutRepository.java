package com.gymrat.workouttracker.repository;

import com.gymrat.workouttracker.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long> {

    List<Workout> findByStatusOrderByStartTimeDesc(Workout.WorkoutStatus status);

    List<Workout> findAllByOrderByStartTimeDesc();
}
