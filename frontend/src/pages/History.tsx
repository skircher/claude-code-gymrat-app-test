import { useEffect, useState } from 'react';
import type { WorkoutSummary, WorkoutDetail } from '../types';
import { workoutApi } from '../services/api';

export default function History() {
  const [workouts, setWorkouts] = useState<WorkoutSummary[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [selectedWorkout, setSelectedWorkout] = useState<WorkoutDetail | null>(null);
  const [loadingDetail, setLoadingDetail] = useState(false);

  useEffect(() => {
    loadWorkouts();
  }, []);

  const loadWorkouts = async () => {
    try {
      setLoading(true);
      const data = await workoutApi.getAll();
      setWorkouts(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to load workouts');
    } finally {
      setLoading(false);
    }
  };

  const handleViewDetails = async (workoutId: number) => {
    try {
      setLoadingDetail(true);
      const detail = await workoutApi.getById(workoutId);
      setSelectedWorkout(detail);
    } catch (err) {
      alert('Failed to load workout details');
    } finally {
      setLoadingDetail(false);
    }
  };

  const formatDuration = (seconds: number | null) => {
    if (!seconds) return 'N/A';
    const mins = Math.floor(seconds / 60);
    const secs = seconds % 60;
    return `${mins}m ${secs}s`;
  };

  const formatDate = (dateString: string) => {
    return new Date(dateString).toLocaleString();
  };

  if (loading) return <div>Loading workout history...</div>;
  if (error) return <div>Error: {error}</div>;

  if (selectedWorkout) {
    return (
      <div>
        <button onClick={() => setSelectedWorkout(null)} style={{ marginBottom: '1rem' }}>
          ← Back to History
        </button>

        <div style={{ marginBottom: '2rem' }}>
          <h1>{selectedWorkout.name}</h1>
          <div style={{ fontSize: '1.2rem', color: '#646cff', marginBottom: '1rem' }}>
            <div>Date: {formatDate(selectedWorkout.startTime)}</div>
            <div>Duration: {formatDuration(selectedWorkout.totalDuration)}</div>
            <div>Status: {selectedWorkout.status}</div>
          </div>
        </div>

        {selectedWorkout.exercises.length === 0 ? (
          <p>No exercises were logged in this workout.</p>
        ) : (
          <div>
            <h2>Exercises</h2>
            {selectedWorkout.exercises.map((we) => (
              <div key={we.id} style={{ marginBottom: '2rem', padding: '1rem', background: '#1a1a1a', borderRadius: '4px' }}>
                <h3>{we.exercise.name} ({we.exercise.variant})</h3>
                <p>Planned Sets: {we.plannedSets} | Completed: {we.sets.length}</p>

                {we.sets.length === 0 ? (
                  <p style={{ color: '#999' }}>No sets logged</p>
                ) : (
                  <div>
                    {we.sets.map((set) => (
                      <div key={set.id} style={{
                        padding: '0.75rem',
                        marginBottom: '0.5rem',
                        background: '#2a2a2a',
                        borderRadius: '4px',
                        display: 'flex',
                        justifyContent: 'space-between',
                        alignItems: 'center'
                      }}>
                        <div>
                          <strong>Set {set.setNumber}:</strong> {set.reps} reps @ {set.weight} lbs
                        </div>
                        {set.duration && (
                          <div style={{ fontSize: '0.9rem', color: '#999' }}>
                            Duration: {formatDuration(set.duration)}
                          </div>
                        )}
                      </div>
                    ))}
                  </div>
                )}
              </div>
            ))}
          </div>
        )}
      </div>
    );
  }

  return (
    <div>
      <h1>Workout History</h1>
      {workouts.length === 0 ? (
        <p>No workouts yet. Start your first workout!</p>
      ) : (
        <ul>
          {workouts.map((workout) => (
            <li
              key={workout.id}
              onClick={() => handleViewDetails(workout.id)}
              style={{
                marginBottom: '1rem',
                cursor: 'pointer',
                transition: 'transform 0.2s, background-color 0.2s'
              }}
              onMouseEnter={(e) => {
                e.currentTarget.style.transform = 'translateX(4px)';
                e.currentTarget.style.backgroundColor = '#2a2a2a';
              }}
              onMouseLeave={(e) => {
                e.currentTarget.style.transform = 'translateX(0)';
                e.currentTarget.style.backgroundColor = '#1a1a1a';
              }}
            >
              <strong>{workout.name}</strong>
              <div>Date: {formatDate(workout.startTime)}</div>
              <div>Duration: {formatDuration(workout.totalDuration)}</div>
              <div>Exercises: {workout.exerciseCount}</div>
              <div>Status: {workout.status}</div>
              <div style={{ marginTop: '0.5rem', fontSize: '0.9rem', color: '#646cff' }}>
                Click to view details →
              </div>
            </li>
          ))}
        </ul>
      )}
      {loadingDetail && (
        <div style={{ textAlign: 'center', padding: '2rem' }}>
          Loading workout details...
        </div>
      )}
    </div>
  );
}
