import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import ExerciseLibrary from './pages/ExerciseLibrary';
import Workout from './pages/Workout';
import History from './pages/History';
import './App.css';

function App() {
  return (
    <Router>
      <div className="app">
        <nav className="navbar">
          <h1>GymRat Workout Tracker</h1>
          <ul className="nav-links">
            <li>
              <Link to="/">Workout</Link>
            </li>
            <li>
              <Link to="/exercises">Exercises</Link>
            </li>
            <li>
              <Link to="/history">History</Link>
            </li>
          </ul>
        </nav>
        <main className="main-content">
          <Routes>
            <Route path="/" element={<Workout />} />
            <Route path="/exercises" element={<ExerciseLibrary />} />
            <Route path="/history" element={<History />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;
