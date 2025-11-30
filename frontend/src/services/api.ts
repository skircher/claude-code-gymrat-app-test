import type {
  Exercise,
  WorkoutSummary,
  WorkoutDetail,
  WorkoutExercise,
  ExerciseSet,
  CreateExerciseRequest,
  CreateWorkoutRequest,
  AddExerciseToWorkoutRequest,
  CreateSetRequest,
} from '../types';

const API_BASE_URL = 'http://localhost:8080/api';

async function fetchApi<T>(endpoint: string, options?: RequestInit): Promise<T> {
  const response = await fetch(`${API_BASE_URL}${endpoint}`, {
    headers: {
      'Content-Type': 'application/json',
      ...options?.headers,
    },
    ...options,
  });

  if (!response.ok) {
    const error = await response.json().catch(() => ({ message: 'An error occurred' }));
    throw new Error(error.message || `HTTP error! status: ${response.status}`);
  }

  if (response.status === 204) {
    return null as T;
  }

  return response.json();
}

export const exerciseApi = {
  getAll: () => fetchApi<Exercise[]>('/exercises'),

  getById: (id: number) => fetchApi<Exercise>(`/exercises/${id}`),

  create: (data: CreateExerciseRequest) =>
    fetchApi<Exercise>('/exercises', {
      method: 'POST',
      body: JSON.stringify(data),
    }),

  update: (id: number, data: CreateExerciseRequest) =>
    fetchApi<Exercise>(`/exercises/${id}`, {
      method: 'PUT',
      body: JSON.stringify(data),
    }),

  delete: (id: number) =>
    fetchApi<void>(`/exercises/${id}`, {
      method: 'DELETE',
    }),
};

export const workoutApi = {
  getAll: () => fetchApi<WorkoutSummary[]>('/workouts'),

  getById: (id: number) => fetchApi<WorkoutDetail>(`/workouts/${id}`),

  create: (data: CreateWorkoutRequest) =>
    fetchApi<WorkoutDetail>('/workouts', {
      method: 'POST',
      body: JSON.stringify(data),
    }),

  update: (id: number, data: CreateWorkoutRequest) =>
    fetchApi<WorkoutDetail>(`/workouts/${id}`, {
      method: 'PUT',
      body: JSON.stringify(data),
    }),

  complete: (id: number) =>
    fetchApi<WorkoutDetail>(`/workouts/${id}/complete`, {
      method: 'POST',
    }),

  delete: (id: number) =>
    fetchApi<void>(`/workouts/${id}`, {
      method: 'DELETE',
    }),

  addExercise: (workoutId: number, data: AddExerciseToWorkoutRequest) =>
    fetchApi<WorkoutExercise>(`/workouts/${workoutId}/exercises`, {
      method: 'POST',
      body: JSON.stringify(data),
    }),

  removeExercise: (workoutId: number, workoutExerciseId: number) =>
    fetchApi<void>(`/workouts/${workoutId}/exercises/${workoutExerciseId}`, {
      method: 'DELETE',
    }),
};

export const setApi = {
  getAllForExercise: (workoutExerciseId: number) =>
    fetchApi<ExerciseSet[]>(`/workout-exercises/${workoutExerciseId}/sets`),

  create: (workoutExerciseId: number, data: CreateSetRequest) =>
    fetchApi<ExerciseSet>(`/workout-exercises/${workoutExerciseId}/sets`, {
      method: 'POST',
      body: JSON.stringify(data),
    }),

  update: (setId: number, data: CreateSetRequest) =>
    fetchApi<ExerciseSet>(`/sets/${setId}`, {
      method: 'PUT',
      body: JSON.stringify(data),
    }),

  complete: (setId: number) =>
    fetchApi<ExerciseSet>(`/sets/${setId}/complete`, {
      method: 'POST',
    }),

  delete: (setId: number) =>
    fetchApi<void>(`/sets/${setId}`, {
      method: 'DELETE',
    }),
};
