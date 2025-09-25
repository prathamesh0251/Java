package assignment3;

import java.io.*;
import java.util.*;

public class IntegerSetOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();
        int choice;

        do {
            // Display menu
            System.out.println("\n--- Menu ---");
            System.out.println("1. Load (Generate 10 random 2-digit numbers)");
            System.out.println("2. Save (Save numbers to file 'number.txt')");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    // Generate 10 random 2-digit integers
                    numbers.clear();
                    Random rand = new Random();
                    System.out.println("Generated Numbers:");
                    for (int i = 0; i < 10; i++) {
                        int num = rand.nextInt(90) + 10; // 10 to 99
                        numbers.add(num);
                        System.out.print(num + " ");
                    }
                    System.out.println();
                    break;

                case 2:
                    // Save numbers to "number.txt"
                    if (numbers.isEmpty()) {
                        System.out.println("No numbers to save. Please load numbers first.");
                    } else {
                        try (BufferedWriter writer = new BufferedWriter(new FileWriter("number.txt"))) {
                            for (int num : numbers) {
                                writer.write(num + " ");
                            }
                            System.out.println("Numbers saved to file 'number.txt'.");
                        } catch (IOException e) {
                            System.out.println("Error writing to file: " + e.getMessage());
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }

        } while (choice != 3);

        scanner.close();
    }
}
