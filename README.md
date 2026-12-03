# Workout Tracker

A command-line Java app for logging workouts and tracking training volume.

## Features
- Log an exercise with sets, reps, and weight (the date is added automatically)
- View all workouts, total volume (sets × reps × weight), or search by exercise
- Saves workouts to `workouts.csv` on quit and reloads them on startup
- Handles invalid input without crashing

## How to run
Requires Java 17 or later.

```
javac -d out src/*.java
java -cp out Main
```

## Tests
JUnit 5 tests in `test/WorkoutTrackerTests.java` cover adding workouts, volume totals, search, empty-log cases, and saving/loading.

## Structure
- `Workout`: one logged exercise
- `WorkoutLog`: stores workouts and handles totals, search, and file storage
- `Main`: menu loop and user input

## Next steps
- Edit and delete workouts
- Filter workouts by date range