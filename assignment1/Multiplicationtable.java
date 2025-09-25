package assignment1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Multiplicationtable {

    public static void main(String[] args) {
        // Declare BufferedReader object
        BufferedReader reader = null;
        try {
            // Create a BufferedReader object to read input from the console
            reader = new BufferedReader(new InputStreamReader(System.in));

            // Prompt the user to enter a number
            System.out.print("Enter a number to generate its multiplication table: ");

            // Read the input line as a String
            String inputString = reader.readLine();

            // Convert the input String to an integer
            int number = Integer.parseInt(inputString);

            // Print the header for the multiplication table
            System.out.println("\n--- Multiplication Table for " + number + " ---");

            // Generate and print the multiplication table from 1 to 10
            for (int i = 1; i <= 10; i++) {
                System.out.println(number + " x " + i + " = " + (number * i));
            }

        } catch (NumberFormatException e) {
            // Handle cases where the input is not a valid integer
            System.err.println("Invalid input. Please enter a valid integer.");
        } catch (IOException e) {
            // Handle potential I/O errors during input reading
            System.err.println("An I/O error occurred: " + e.getMessage());
        } finally {
            // Close the BufferedReader in a finally block to ensure resource release
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Error closing BufferedReader: " + e.getMessage());
                }
            }
        }
    }
}