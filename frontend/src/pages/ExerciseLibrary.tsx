import { useEffect, useState } from 'react';
import type { Exercise } from '../types';
import { exerciseApi } from '../services/api';

export default function ExerciseLibrary() {
  const [exercises, setExercises] = useState<Exercise[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [selectedCategory, setSelectedCategory] = useState<string>('All');
  const [showAddForm, setShowAddForm] = useState(false);
  const [formData, setFormData] = useState({ name: '', variant: '', category: 'Chest' });

  useEffect(() => {
    loadExercises();
  }, []);

  const loadExercises = async () => {
    try {
      setLoading(true);
      const data = await exerciseApi.getAll();
      setExercises(data);
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to load exercises');
    } finally {
      setLoading(false);
    }
  };

  const handleAddExercise = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await exerciseApi.create(formData);
      setFormData({ name: '', variant: '', category: 'Chest' });
      setShowAddForm(false);
      loadExercises();
    } catch (err) {
      alert('Failed to add exercise');
    }
  };

  if (loading) return <div>Loading exercises...</div>;
  if (error) return <div>Error: {error}</div>;

  const categories = ['All', ...Array.from(new Set(exercises.map(e => e.category)))];
  const filteredExercises = selectedCategory === 'All'
    ? exercises
    : exercises.filter(e => e.category === selectedCategory);

  const groupedExercises = filteredExercises.reduce((acc, exercise) => {
    if (!acc[exercise.category]) {
      acc[exercise.category] = [];
    }
    acc[exercise.category].push(exercise);
    return acc;
  }, {} as Record<string, Exercise[]>);

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '2rem' }}>
        <h1>Exercise Library</h1>
        <button onClick={() => setShowAddForm(!showAddForm)}>
          {showAddForm ? 'Cancel' : 'Add Custom Exercise'}
        </button>
      </div>

      {showAddForm && (
        <form onSubmit={handleAddExercise} style={{ marginBottom: '2rem', padding: '1rem', background: '#1a1a1a', borderRadius: '4px' }}>
          <h3>Add Custom Exercise</h3>
          <div style={{ marginBottom: '1rem' }}>
            <input
              type="text"
              placeholder="Exercise Name"
              value={formData.name}
              onChange={(e) => setFormData({ ...formData, name: e.target.value })}
              required
              style={{ width: '100%', padding: '0.5rem', marginBottom: '0.5rem' }}
            />
            <input
              type="text"
              placeholder="Variant (e.g., Barbell, Dumbbell)"
              value={formData.variant}
              onChange={(e) => setFormData({ ...formData, variant: e.target.value })}
              required
              style={{ width: '100%', padding: '0.5rem', marginBottom: '0.5rem' }}
            />
            <select
              value={formData.category}
              onChange={(e) => setFormData({ ...formData, category: e.target.value })}
              style={{ width: '100%', padding: '0.5rem' }}
            >
              <option value="Chest">Chest</option>
              <option value="Back">Back</option>
              <option value="Legs">Legs</option>
              <option value="Shoulders">Shoulders</option>
              <option value="Arms">Arms</option>
            </select>
          </div>
          <button type="submit">Add Exercise</button>
        </form>
      )}

      <div style={{ marginBottom: '2rem' }}>
        <label>Filter by Category: </label>
        {categories.map(cat => (
          <button
            key={cat}
            onClick={() => setSelectedCategory(cat)}
            style={{
              margin: '0.25rem',
              backgroundColor: selectedCategory === cat ? '#535bf2' : '#646cff'
            }}
          >
            {cat}
          </button>
        ))}
      </div>

      {Object.entries(groupedExercises).map(([category, categoryExercises]) => (
        <div key={category} style={{ marginBottom: '2rem' }}>
          <h2>{category}</h2>
          <ul>
            {categoryExercises.map((exercise) => (
              <li key={exercise.id}>
                {exercise.name} ({exercise.variant})
                {exercise.isCustom && <span style={{ color: '#646cff' }}> - Custom</span>}
              </li>
            ))}
          </ul>
        </div>
      ))}
    </div>
  );
}
