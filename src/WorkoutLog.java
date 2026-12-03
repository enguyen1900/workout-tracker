import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class WorkoutLog {
    private ArrayList<Workout> workouts;

    public WorkoutLog() {
        workouts = new ArrayList<>();
    }

    public void addWorkout(Workout w) {
        workouts.add(w);
    }

    public double getTotalVolume() {
        double volume = 0;
        for (Workout w : workouts) {
            volume += w.getSets() * w.getReps() * w.getWeight();
        }
        return volume;
    }

    public ArrayList<Workout> getWorkoutsByExercise(String exercise) {
        ArrayList<Workout> matches = new ArrayList<>();
        for (Workout w : workouts) {
            if (w.getExercise().equalsIgnoreCase(exercise)) {
                matches.add(w);
            }
        }
        return matches;
    }

    // Writes every workout to the file, one per line (overwrites the old file)
    public void saveToFile(String filename) throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        for (Workout w : workouts) {
            lines.add(w.toCsv());
        }
        Files.write(Path.of(filename), lines);
    }

    // Reads the file and adds each saved workout back into the log
    public void loadFromFile(String filename) throws IOException {
        Path path = Path.of(filename);
        if (!Files.exists(path)) {
            return;   // first run, nothing saved yet
        }

        List<String> lines = Files.readAllLines(path);
        for (String line : lines) {
            if (!line.isBlank()) {
                addWorkout(Workout.fromCsv(line));
            }
        }
    }

    @Override
    public String toString() {
        if (workouts.isEmpty()) {
            return "No workouts logged";
        }
        String message = "";
        for (Workout w : workouts) {
            message += w + "\n";
        }
        return message;
    }
}