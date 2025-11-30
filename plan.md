# GymRat - Workout Tracking App Plan

## Overview
A web-based workout tracking application for lifters to log exercises, sets, reps, and track workout history. Single-user application running locally with an in-memory database.

## Technical Stack

### Backend
- **Language**: Java 17+
- **Framework**: Spring Boot 3.x
  - Spring Web (REST APIs)
  - Spring Data JPA (data persistence)
  - Spring Boot DevTools (development)
- **Database**: H2 (in-memory)
- **Build Tool**: Maven or Gradle
- **API Format**: RESTful JSON

### Frontend
- **Language**: TypeScript
- **Framework**: React 18+
- **Build Tool**: Vite
- **Styling**: CSS Modules or Tailwind CSS
- **HTTP Client**: Fetch API or Axios
- **State Management**: React Context or simple component state

### Development Environment
- Backend runs on `localhost:8080`
- Frontend dev server on `localhost:5173` (Vite default)
- CORS enabled for local development

## Data Model

### Exercise
Represents a predefined or custom exercise in the library.
```
Exercise {
  id: Long (PK)
  name: String (e.g., "Bench Press", "Squat (Barbell)")
  variant: String (e.g., "Barbell", "Dumbbell", "Machine")
  category: String (e.g., "Chest", "Legs", "Back", "Shoulders", "Arms")
  isCustom: Boolean (user-created vs seeded)
  createdAt: Timestamp
}
```

### Workout
Represents a single workout session.
```
Workout {
  id: Long (PK)
  name: String (e.g., "Morning Push Day")
  startTime: Timestamp
  endTime: Timestamp (nullable, set when completed)
  totalDuration: Long (calculated in seconds)
  status: String ("IN_PROGRESS", "COMPLETED")
  createdAt: Timestamp
}
```

### WorkoutExercise
Represents an exercise instance within a specific workout.
```
WorkoutExercise {
  id: Long (PK)
  workoutId: Long (FK -> Workout)
  exerciseId: Long (FK -> Exercise)
  orderIndex: Integer (order in the workout)
  plannedSets: Integer (can be customized per workout)
  createdAt: Timestamp
}
```

### ExerciseSet
Represents a single set performed within a workout exercise.
```
ExerciseSet {
  id: Long (PK)
  workoutExerciseId: Long (FK -> WorkoutExercise)
  setNumber: Integer (1, 2, 3, ...)
  reps: Integer
  weight: Double (in lbs or kg)
  duration: Long (time taken for the set in seconds, nullable)
  restDuration: Long (rest time after this set in seconds, nullable)
  completed: Boolean
  createdAt: Timestamp
}
```

### Entity Relationships
```
Exercise 1---* WorkoutExercise *---1 Workout
WorkoutExercise 1---* ExerciseSet
```

## API Endpoints

### Exercise Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/exercises` | Get all exercises (seeded + custom) |
| GET | `/api/exercises/{id}` | Get exercise by ID |
| POST | `/api/exercises` | Create custom exercise |
| PUT | `/api/exercises/{id}` | Update custom exercise |
| DELETE | `/api/exercises/{id}` | Delete custom exercise (only if custom) |

### Workout Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/workouts` | Get all workouts (with summary) |
| GET | `/api/workouts/{id}` | Get workout with all exercises and sets |
| POST | `/api/workouts` | Create new workout (auto-starts timer) |
| PUT | `/api/workouts/{id}` | Update workout (e.g., name) |
| POST | `/api/workouts/{id}/complete` | Mark workout as complete |
| DELETE | `/api/workouts/{id}` | Delete workout |

### Workout Exercise Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/workouts/{workoutId}/exercises` | Add exercise to workout |
| DELETE | `/api/workouts/{workoutId}/exercises/{exerciseId}` | Remove exercise from workout |
| PUT | `/api/workouts/{workoutId}/exercises/{exerciseId}/reorder` | Reorder exercises |

### Set Management
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/workout-exercises/{workoutExerciseId}/sets` | Get all sets for a workout exercise |
| POST | `/api/workout-exercises/{workoutExerciseId}/sets` | Log a new set |
| PUT | `/api/sets/{setId}` | Update set (reps, weight, duration) |
| DELETE | `/api/sets/{setId}` | Delete set |
| POST | `/api/sets/{setId}/complete` | Mark set as completed |

## Frontend Components

### Page Structure
```
App
├── ExerciseLibraryPage (view/add exercises)
├── WorkoutPage (active workout interface)
│   ├── WorkoutHeader (timer, workout name)
│   ├── ExerciseSelector (add exercises to workout)
│   ├── ActiveExerciseList
│   │   └── ExerciseCard (sets, rest timer)
│   └── CompleteWorkoutButton
└── HistoryPage (past workouts)
    ├── WorkoutList
    └── WorkoutDetailModal
```

### Key Components

#### WorkoutPage (Main Workout Interface)
- Display running timer (elapsed time)
- List of exercises in current workout
- Button to add exercises
- Button to complete workout
- Each exercise shows:
  - Exercise name and variant
  - Set counter (e.g., "Set 3 of 5")
  - Input fields for reps and weight
  - Timer for current set
  - Rest timer between sets
  - Button to log set

#### ExerciseLibraryPage
- Search/filter exercises
- List of predefined exercises
- Button to add custom exercise
- Form to create custom exercise with name, variant, category

#### HistoryPage
- List of completed workouts
- Each workout shows:
  - Date and time
  - Total duration
  - Exercise count
  - Click to expand and view details
- Workout detail view:
  - All exercises performed
  - Sets, reps, weight for each
  - Set durations and rest times

## Implementation Phases

### Phase 1: Backend Foundation
1. Set up Spring Boot project with dependencies
2. Configure H2 database (in-memory)
3. Create entity classes (Exercise, Workout, WorkoutExercise, ExerciseSet)
4. Create repositories (Spring Data JPA)
5. Seed initial exercise data (common lifts with variants)
6. Create DTOs for API responses

### Phase 2: Backend API
1. Implement Exercise endpoints
2. Implement Workout CRUD endpoints
3. Implement WorkoutExercise endpoints
4. Implement Set logging endpoints
5. Add validation and error handling
6. Configure CORS for frontend access

### Phase 3: Frontend Foundation
1. Set up React + TypeScript + Vite project
2. Create basic routing (exercise library, workout, history)
3. Set up API client/service layer
4. Create shared components (buttons, inputs, cards)
5. Implement basic styling

### Phase 4: Core Features
1. **Exercise Library**
   - Display seeded exercises
   - Add custom exercise form
   - Exercise filtering by category
2. **Active Workout**
   - Create new workout
   - Add exercises to workout
   - Log sets (reps, weight)
   - Set timer functionality
   - Rest timer between sets
   - Complete workout
3. **History**
   - List completed workouts
   - Workout detail view with all data

### Phase 5: Polish
1. Improve UI/UX (responsive design)
2. Add loading states
3. Error handling and user feedback
4. Form validation on frontend
5. Persist H2 data to file (optional, for demo persistence)

## Seeded Exercise Data
Initial exercises to populate the database:

**Chest**
- Bench Press (Barbell)
- Bench Press (Dumbbell)
- Incline Bench Press (Barbell)
- Incline Bench Press (Dumbbell)
- Cable Fly

**Back**
- Deadlift (Barbell)
- Pull-up
- Lat Pulldown
- Barbell Row
- Dumbbell Row

**Legs**
- Squat (Barbell)
- Squat (Dumbbell)
- Leg Press
- Romanian Deadlift
- Leg Curl
- Leg Extension

**Shoulders**
- Overhead Press (Barbell)
- Overhead Press (Dumbbell)
- Lateral Raise
- Face Pull

**Arms**
- Barbell Curl
- Dumbbell Curl
- Tricep Pushdown
- Skull Crusher

## Out of Scope (Future Enhancements)

### Workout Templates
- Save frequently used workout routines
- Quick-start workouts from templates
- Edit and delete templates

### Progress Tracking & Analytics
- Personal records (PRs) per exercise
- Progress charts (weight/reps over time)
- Volume tracking (total weight lifted)
- Strength level indicators

### Notes & Comments
- Add notes to individual workouts
- Add notes to specific exercises or sets
- Track feelings, energy levels, etc.

### Additional Features
- Multi-user support with authentication
- Export workout data (CSV, JSON)
- Import exercises from file
- Dark mode
- Mobile app version
- Workout scheduling/calendar
- Rest day tracking
- Body weight tracking
- Plate calculator (what plates to load)

## Technical Considerations

### State Management
- Use React Context for global state (current workout, exercises)
- Local component state for form inputs
- Consider adding React Query for server state caching (optional)

### Timers
- Use `setInterval` for workout timer
- Store start time in state, calculate elapsed time on render
- Rest timer with audio/visual notification when complete

### Data Persistence
- H2 runs in-memory by default (data lost on restart)
- Can configure file-based H2 for persistence during demo
- Add `spring.datasource.url=jdbc:h2:file:./data/gymrat` for file persistence

### Error Handling
- Backend: Use `@ControllerAdvice` for global exception handling
- Frontend: Display user-friendly error messages
- Validate inputs on both frontend and backend

### Performance
- For this demo scope, no special optimization needed
- Eager loading of related entities is acceptable
- Consider pagination for history if dataset grows large

## Success Criteria
- Users can create a workout and add exercises
- Users can log sets with reps, weight, and time
- Rest timer works between sets
- Workout timer displays elapsed time
- Users can complete workout and view in history
- History shows all workout details accurately
- Users can add custom exercises to the library
