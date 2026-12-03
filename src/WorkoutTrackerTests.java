import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class WorkoutLogTest {
    private WorkoutLog log;
    private LocalDate day;

    @BeforeEach
    void setUp() {
        log = new WorkoutLog();
        day = LocalDate.of(2026, 11, 1);
    }

    @Test
    void emptyVolume() {
        assertEquals(0.0, log.getTotalVolume());
    }

    @Test
    void emptyToString() {
        assertEquals("No workouts logged", log.toString());
    }

    @Test
    void addOne() {
        log.addWorkout(new Workout("Bench", 3, 10, 135, day));
        assertEquals(4050.0, log.getTotalVolume());
    }

    @Test
    void addMultiple() {
        log.addWorkout(new Workout("Bench", 3, 10, 135, day));
        log.addWorkout(new Workout("Squat", 5, 5, 225, day));
        assertEquals(9675.0, log.getTotalVolume());
    }

    @Test
    void searchIgnoresCase() {
        log.addWorkout(new Workout("Bench", 3, 10, 135, day));
        log.addWorkout(new Workout("Squat", 5, 5, 225, day));
        log.addWorkout(new Workout("bench", 4, 8, 145, day));
        assertEquals(2, log.getWorkoutsByExercise("BENCH").size());
    }

    @Test
    void searchNoMatch() {
        log.addWorkout(new Workout("Bench", 3, 10, 135, day));
        assertTrue(log.getWorkoutsByExercise("Deadlift").isEmpty());
    }

    @Test
    void saveAndLoad(@TempDir Path dir) throws IOException {
        log.addWorkout(new Workout("Bench", 3, 10, 135, day));
        log.addWorkout(new Workout("Squat", 5, 5, 225.5, day));
        String file = dir.resolve("test.csv").toString();

        log.saveToFile(file);
        WorkoutLog loaded = new WorkoutLog();
        loaded.loadFromFile(file);

        assertEquals(log.toString(), loaded.toString());
    }

    @Test
    void loadMissingFile(@TempDir Path dir) throws IOException {
        log.loadFromFile(dir.resolve("nope.csv").toString());
        assertEquals("No workouts logged", log.toString());
    }
}