import java.util.Scanner;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;

public class FitnessTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> workouts = new ArrayList<>();
        loadWorkouts(workouts);
        int choice = 0;

        while (choice != 4) {
            System.out.println("\nFitness Tracker");
            System.out.println("1. Add Workout");
            System.out.println("2. View Past Workouts");
            System.out.println("3. Delete Tracker");
            System.out.println("4. Exit");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.nextLine();
                continue;
            }
            choice = scanner.nextInt();
            if (choice == 1) {
                scanner.nextLine();
                System.out.print("Enter exercise name: ");
                String exercise = scanner.nextLine().trim();
                if (exercise.isEmpty()) {
                    System.out.println("Exercise name cannot be empty.");
                    continue;
                }
                System.out.print("Enter number of sets: ");
                if(!scanner.hasNextInt()) {
                    System.out.println("Invalid number of sets.");
                    scanner.nextLine();
                    continue;
                }
                int sets = scanner.nextInt();
                System.out.print("Enter number of reps: ");
                if(!scanner.hasNextInt()) {
                    System.out.println("Invalid number of reps.");
                    scanner.nextLine();
                    continue;
                }
                int reps = scanner.nextInt();
                System.out.print("Enter weight (lbs): ");
                if(!scanner.hasNextDouble()) {
                    System.out.println("Invalid weight.");
                    scanner.nextLine();
                    continue;
                }
                double weight = scanner.nextDouble();
                if (sets <= 0 || reps <= 0 || weight < 0 || !Double.isFinite(weight)) {
                    System.out.println("Invalid workout information.");
                    continue;
                }
                String workout = exercise + " | Sets: " +sets+ " | Reps: "+reps+" | Weight: "+weight+" lbs";
                workouts.add(workout);
                saveWorkout(workout);
                System.out.println("Workout added successfully!");
                System.out.println("Total workouts: "+workouts.size());
            }
            else if (choice == 2) {
                if (workouts.isEmpty()) {
                    System.out.println("No workouts stored yet.");
                }
                else {
                    System.out.println("\nPast Workouts:");
                    for (int i = 0; i < workouts.size(); i++) {
                        System.out.println(i+1 + ". " + workouts.get(i));
                    }
                }
            }
            else if (choice == 3) {
                if(workouts.isEmpty()) {
                    System.out.println("No workouts to delete.");
                } else {
                    System.out.println("\nPast Workouts:");
                    for (int i = 0; i < workouts.size(); i++) {
                        System.out.println((i+1) + "." + workouts.get(i));
                    }
                    System.out.print("Enter workout number to delete: ");
                    if(!scanner.hasNextInt()) {
                        System.out.println("Invalid workout number.");
                        scanner.nextLine();
                        continue;
                    }
                    int number = scanner.nextInt();
                    if (number >= 1 && number <= workouts.size()) {
                        workouts.remove(number - 1);
                        saveAllWorkouts(workouts);
                        System.out.println("Workout deleted.");
                    } else {
                        System.out.println("Invalid workout number.");
                    }
                }
            } else if (choice == 4) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Choice not valid. Please choose again.");
            }
        }
        scanner.close();
    }
    public static void saveWorkout(String workout) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("workouts.txt", true));
            writer.println(workout);
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving workout.");
        }
    }
    public static void loadWorkouts(ArrayList<String> workouts) {
        try {
            Scanner fileScanner = new Scanner(new File("workouts.txt"));
            while (fileScanner.hasNextLine()) {
                workouts.add(fileScanner.nextLine());
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {

        }
    }
    public static void saveAllWorkouts(ArrayList<String> workouts) {
        try {
            PrintWriter writer = new PrintWriter("workouts.txt");
            for (String workout : workouts) {
                writer.println(workout);
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error updating workouts.");
        }
    }
}