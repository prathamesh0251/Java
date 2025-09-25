package assignment3;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class UniqueSortedCollection {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Using TreeSet to store unique, sorted elements
        Set<Integer> numbers = new TreeSet<>();

        System.out.print("Enter how many numbers you want to input: ");
        int n = scanner.nextInt();

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            int num = scanner.nextInt();
            numbers.add(num);  // TreeSet automatically avoids duplicates
        }

        // Display the sorted unique numbers
        System.out.println("Sorted unique numbers: " + numbers);

        // Search for an element
        System.out.print("Enter the number to search: ");
        int key = scanner.nextInt();

        if (numbers.contains(key)) {
            System.out.println(key + " is present in the collection.");
        } else {
            System.out.println(key + " is NOT present in the collection.");
        }

        scanner.close();
    }
}
