export interface Exercise {
  id: number;
  name: string;
  variant: string;
  category: string;
  isCustom: boolean;
  createdAt: string;
}

export interface ExerciseSet {
  id: number;
  setNumber: number;
  reps: number;
  weight: number;
  duration: number | null;
  restDuration: number | null;
  completed: boolean;
  createdAt: string;
}

export interface WorkoutExercise {
  id: number;
  exercise: Exercise;
  orderIndex: number;
  plannedSets: number;
  sets: ExerciseSet[];
  createdAt: string;
}

export interface WorkoutSummary {
  id: number;
  name: string;
  startTime: string;
  endTime: string | null;
  totalDuration: number | null;
  status: 'IN_PROGRESS' | 'COMPLETED';
  exerciseCount: number;
  createdAt: string;
}

export interface WorkoutDetail {
  id: number;
  name: string;
  startTime: string;
  endTime: string | null;
  totalDuration: number | null;
  status: 'IN_PROGRESS' | 'COMPLETED';
  exercises: WorkoutExercise[];
  createdAt: string;
}

export interface CreateExerciseRequest {
  name: string;
  variant: string;
  category: string;
}

export interface CreateWorkoutRequest {
  name: string;
}

export interface AddExerciseToWorkoutRequest {
  exerciseId: number;
  plannedSets: number;
}

export interface CreateSetRequest {
  reps: number;
  weight: number;
  duration?: number;
  restDuration?: number;
}
