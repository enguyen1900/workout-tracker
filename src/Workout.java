import java.time.LocalDate;

public class Workout {
    private int sets;
    private int reps;
    private double weight;
    private String exercise;
    private LocalDate date;

    public Workout(String exercise, int sets, int reps, double weight, LocalDate date) {
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.exercise = exercise;
        this.date = date;
    }

    //getters

    public int getSets() {
        return sets;
    }

    public int getReps() {
        return reps;
    }

    public double getWeight() {
        return weight;
    }

    public String getExercise() {
        return exercise;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return date + " " + exercise + " " + sets + "x" + reps + " @ " + weight + " lb";
    }

    // Turns this workout into one line of text for the save file.
// Example output: 2026-11-06,Bench,3,10,135.0
    public String toCsv() {
        return date + "," + exercise + "," + sets + "," + reps + "," + weight;
    }

    // Turns one line from the save file back into a Workout.
// static = you call it on the class, not on an object: Workout.fromCsv(line)
// (makes sense, since you don't have a Workout yet; you're building one)
    public static Workout fromCsv(String line) {
        String[] parts = line.split(",");

        LocalDate date = LocalDate.parse(parts[0]);
        int sets = Integer.parseInt(parts[2]);
        int reps = Integer.parseInt(parts[3]);
        double weight = Double.parseDouble(parts[4]);
        String exercise = parts[1];

        Workout addedWorkout = new Workout(exercise, sets, reps, weight, date);

        return  addedWorkout;
    }
}
