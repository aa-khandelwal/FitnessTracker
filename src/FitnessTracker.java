import java.util.Scanner;

public class FitnessTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 3) {
            System.out.println("\nFitness Tracker");
            System.out.println("1. Add Workout");
            System.out.println("2. View Past Workouts");
            System.out.println("3. Exit Tracker");
            choice = scanner.nextInt();
            if (choice == 1) {
                scanner.nextLine();
                System.out.println("Enter exercise name: ");
                String exercise = scanner.nextLine();
                System.out.println("Enter number of sets: ");
                int sets = scanner.nextInt();
                System.out.println("Enter number of reps: ");
                int reps = scanner.nextInt();
                System.out.println("Enter weight in pounds(lbs): ");
                double weight = scanner.nextDouble();
                System.out.println("Exercise: "+exercise);
                System.out.println("Sets: "+sets);
                System.out.println("Reps: "+reps);
                System.out.println("Weight: "+weight+" lbs");
            }
            else if (choice == 2) {
                System.out.println("View Past Workouts Chosen");
            }
            else if (choice == 3) {
                System.out.println("Thanks for using the tracker!");
            }
            else {
                System.out.println("Choice not valid. Please choose again.");
            }
        }
        scanner.close();
    }
}