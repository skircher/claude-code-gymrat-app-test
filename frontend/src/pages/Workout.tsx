import { useState, useEffect } from 'react';
import type { WorkoutDetail, Exercise } from '../types';
import { workoutApi, exerciseApi, setApi } from '../services/api';

export default function Workout() {
  const [activeWorkout, setActiveWorkout] = useState<WorkoutDetail | null>(null);
  const [exercises, setExercises] = useState<Exercise[]>([]);
  const [showExerciseSelector, setShowExerciseSelector] = useState(false);
  const [elapsedTime, setElapsedTime] = useState(0);
  const [restTimer, setRestTimer] = useState<number>(0);
  const [restTimerActive, setRestTimerActive] = useState(false);

  useEffect(() => {
    loadExercises();
  }, []);

  useEffect(() => {
    if (activeWorkout) {
      const interval = setInterval(() => {
        const start = new Date(activeWorkout.startTime).getTime();
        const now = new Date().getTime();
        setElapsedTime(Math.floor((now - start) / 1000));
      }, 1000);
      return () => clearInterval(interval);
    }
  }, [activeWorkout]);

  useEffect(() => {
    if (restTimerActive && restTimer > 0) {
      const interval = setInterval(() => {
        setRestTimer(prev => {
          if (prev <= 1) {
            setRestTimerActive(false);
            return 0;
          }
          return prev - 1;
        });
      }, 1000);
      return () => clearInterval(interval);
    }
  }, [restTimerActive, restTimer]);

  const loadExercises = async () => {
    try {
      const data = await exerciseApi.getAll();
      setExercises(data);
    } catch (err) {
      console.error('Failed to load exercises');
    }
  };

  const handleCreateWorkout = async () => {
    const name = prompt('Enter workout name:');
    if (!name) return;

    try {
      const workout = await workoutApi.create({ name });
      setActiveWorkout(workout);
    } catch (err) {
      alert('Failed to create workout');
    }
  };

  const handleAddExercise = async (exercise: Exercise) => {
    if (!activeWorkout) return;

    const setsStr = prompt(`How many sets for ${exercise.name}?`, '3');
    if (!setsStr) return;

    try {
      await workoutApi.addExercise(activeWorkout.id, {
        exerciseId: exercise.id,
        plannedSets: parseInt(setsStr),
      });
      const updated = await workoutApi.getById(activeWorkout.id);
      setActiveWorkout(updated);
      setShowExerciseSelector(false);
    } catch (err) {
      alert('Failed to add exercise');
    }
  };

  const handleLogSet = async (workoutExerciseId: number) => {
    const reps = prompt('Enter reps:', '10');
    if (!reps) return;
    const weight = prompt('Enter weight (lbs):', '0');
    if (!weight) return;

    try {
      await setApi.create(workoutExerciseId, {
        reps: parseInt(reps),
        weight: parseFloat(weight),
      });
      const updated = await workoutApi.getById(activeWorkout!.id);
      setActiveWorkout(updated);

      setRestTimer(90);
      setRestTimerActive(true);
    } catch (err) {
      alert('Failed to log set');
    }
  };

  const handleCompleteWorkout = async () => {
    if (!activeWorkout) return;
    if (!confirm('Complete this workout?')) return;

    try {
      await workoutApi.complete(activeWorkout.id);
      setActiveWorkout(null);
      alert('Workout completed!');
    } catch (err) {
      alert('Failed to complete workout');
    }
  };

  const formatTime = (seconds: number) => {
    const mins = Math.floor(seconds / 60);
    const secs = seconds % 60;
    return `${mins}:${secs.toString().padStart(2, '0')}`;
  };

  if (!activeWorkout) {
    return (
      <div>
        <h1>Start a Workout</h1>
        <p>No active workout. Create a new workout to begin.</p>
        <button onClick={handleCreateWorkout}>Create New Workout</button>
      </div>
    );
  }

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '2rem' }}>
        <div>
          <h1>{activeWorkout.name}</h1>
          <div style={{ fontSize: '1.5rem', color: '#646cff' }}>
            {formatTime(elapsedTime)}
          </div>
        </div>
        <button onClick={handleCompleteWorkout} style={{ backgroundColor: '#4caf50' }}>
          Complete Workout
        </button>
      </div>

      {restTimerActive && (
        <div style={{
          padding: '1rem',
          background: '#ff6b6b',
          borderRadius: '4px',
          marginBottom: '1rem',
          textAlign: 'center',
          fontSize: '1.5rem'
        }}>
          Rest: {formatTime(restTimer)}
        </div>
      )}

      <button onClick={() => setShowExerciseSelector(!showExerciseSelector)} style={{ marginBottom: '1rem' }}>
        {showExerciseSelector ? 'Cancel' : 'Add Exercise'}
      </button>

      {showExerciseSelector && (
        <div style={{ marginBottom: '2rem', maxHeight: '300px', overflow: 'auto', background: '#1a1a1a', padding: '1rem', borderRadius: '4px' }}>
          {exercises.map(ex => (
            <div key={ex.id}
                 onClick={() => handleAddExercise(ex)}
                 style={{ padding: '0.5rem', cursor: 'pointer', borderBottom: '1px solid #333' }}>
              {ex.name} ({ex.variant})
            </div>
          ))}
        </div>
      )}

      {activeWorkout.exercises.length === 0 ? (
        <p>No exercises added yet. Click "Add Exercise" to begin.</p>
      ) : (
        activeWorkout.exercises.map((we) => (
          <div key={we.id} style={{ marginBottom: '2rem', padding: '1rem', background: '#1a1a1a', borderRadius: '4px' }}>
            <h3>{we.exercise.name} ({we.exercise.variant})</h3>
            <p>Planned Sets: {we.plannedSets} | Completed: {we.sets.length}</p>

            {we.sets.map((set) => (
              <div key={set.id} style={{ padding: '0.5rem', marginBottom: '0.5rem', background: '#2a2a2a', borderRadius: '4px' }}>
                Set {set.setNumber}: {set.reps} reps @ {set.weight} lbs
              </div>
            ))}

            <button onClick={() => handleLogSet(we.id)}>Log Set</button>
          </div>
        ))
      )}
    </div>
  );
}
