# GymRat Workout Tracker

A web-based workout tracking application for lifters, built with Spring Boot and React.

## Architecture

This application consists of two separate components that communicate via HTTP:

```
┌─────────────────┐         HTTP/JSON          ┌──────────────────┐
│   Frontend      │ ─────────────────────────> │    Backend       │
│   React/Vite    │                             │  Spring Boot     │
│   Port 5173     │ <───────────────────────── │    Port 8080     │
└─────────────────┘                             └──────────────────┘
                                                         │
                                                         ▼
                                                 ┌──────────────┐
                                                 │  H2 Database │
                                                 │  (In-Memory) │
                                                 └──────────────┘
```

### Backend (Spring Boot)
- **Language**: Java 17
- **Framework**: Spring Boot 3.2.0
- **Database**: H2 (in-memory)
- **API**: RESTful JSON API
- **Port**: 8080

### Frontend (React)
- **Language**: TypeScript
- **Framework**: React 18
- **Build Tool**: Vite
- **Routing**: React Router
- **Port**: 5173

## Features

### Exercise Library
- Browse 24 pre-seeded exercises across 5 categories (Chest, Back, Legs, Shoulders, Arms)
- Add custom exercises with variants (e.g., "Bench Press (Barbell)" vs "Bench Press (Dumbbell)")
- Filter exercises by category

### Active Workout
- Create and name workout sessions
- Add exercises from the library
- Log sets with reps and weight
- Track elapsed workout time
- Automatic 90-second rest timer after each set
- Complete workouts to save to history

### Workout History
- View all completed workouts
- Click on any workout to see detailed breakdown
- See all exercises, sets, reps, and weights for each workout

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.x
- Node.js 18+ and npm

### Running the Application

#### 1. Start the Backend

From the project root directory:

```bash
mvn spring-boot:run
```

The backend will start on **http://localhost:8080**

- H2 Console available at: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:gymrat`
  - Username: `sa`
  - Password: (leave blank)

#### 2. Start the Frontend

In a separate terminal, navigate to the frontend directory:

```bash
cd frontend
npm install  # First time only
npm run dev
```

The frontend will start on **http://localhost:5173**

#### 3. Access the App

Open your browser and navigate to:
```
http://localhost:5173
```

## How to Use

### Starting a Workout

1. Click "Create New Workout" on the home page
2. Enter a name for your workout
3. Click "Add Exercise" to select exercises from the library
4. Choose how many sets you plan to do

### Logging Sets

1. Click "Log Set" on any exercise
2. Enter reps and weight
3. A 90-second rest timer will automatically start
4. Repeat for each set

### Viewing History

1. Navigate to the "History" page
2. Click on any completed workout to see full details
3. View all exercises, sets, reps, and weights

## Project Structure

```
.
├── src/main/java/com/gymrat/workouttracker/    # Backend (Spring Boot)
│   ├── entity/          # Database models (Exercise, Workout, etc.)
│   ├── repository/      # Data access layer
│   ├── service/         # Business logic
│   ├── controller/      # REST API endpoints
│   ├── dto/             # Data transfer objects
│   └── config/          # Database seeding
├── frontend/                                    # Frontend (React)
│   ├── src/
│   │   ├── types/       # TypeScript type definitions
│   │   ├── services/    # API communication layer
│   │   ├── pages/       # React page components
│   │   ├── App.tsx      # Main app with routing
│   │   └── main.tsx     # Entry point
│   └── package.json
└── pom.xml                                      # Maven configuration
```

## API Endpoints

### Exercises
- `GET /api/exercises` - Get all exercises
- `POST /api/exercises` - Create custom exercise
- `GET /api/exercises/{id}` - Get exercise by ID
- `DELETE /api/exercises/{id}` - Delete custom exercise

### Workouts
- `GET /api/workouts` - Get all workouts (summary)
- `POST /api/workouts` - Create new workout
- `GET /api/workouts/{id}` - Get workout details
- `POST /api/workouts/{id}/complete` - Mark workout as complete
- `POST /api/workouts/{workoutId}/exercises` - Add exercise to workout
- `DELETE /api/workouts/{workoutId}/exercises/{exerciseId}` - Remove exercise

### Sets
- `POST /api/workout-exercises/{id}/sets` - Log a set
- `GET /api/workout-exercises/{id}/sets` - Get all sets for an exercise
- `PUT /api/sets/{id}` - Update a set
- `DELETE /api/sets/{id}` - Delete a set

## Technology Details

### Why Two Servers?

The app uses a **client-server architecture**:
- **Backend**: Handles data storage, business logic, and provides a REST API
- **Frontend**: Handles the user interface and makes HTTP requests to the backend

This separation allows:
- Independent scaling of frontend and backend
- Clear separation of concerns
- Flexibility to add mobile apps or other clients in the future

### Data Flow Example

When you log a set:
1. Frontend: User clicks "Log Set" in React component
2. Frontend: `setApi.create()` sends POST request to backend
3. Backend: Controller receives request, validates data
4. Backend: Service saves to H2 database via repository
5. Backend: Returns saved set data as JSON
6. Frontend: Updates UI to show the new set

## Development Notes

- The H2 database is in-memory, so data resets when the backend restarts
- The frontend uses Vite's Hot Module Replacement (HMR) for instant updates during development
- CORS is configured to allow the frontend (localhost:5173) to call the backend (localhost:8080)
- All 24 exercises are automatically seeded when the backend starts

## Future Enhancements (Out of Scope)

The following features are planned but not yet implemented:
- Workout templates
- Progress tracking and analytics
- Notes per workout
- User authentication
- Persistent database (PostgreSQL, MySQL, etc.)
