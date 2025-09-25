package assignment3;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EmployeeHashTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Create a HashMap to store employee name and salary
        HashMap<String, Double> employeeTable = new HashMap<>();

        System.out.print("Enter number of employees: ");
        int n = scanner.nextInt();
        scanner.nextLine();  // Consume the newline

        // Input employee data
        for (int i = 0; i < n; i++) {
            System.out.print("Enter employee name: ");
            String name = scanner.nextLine();

            System.out.print("Enter salary for " + name + ": ");
            double salary = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            employeeTable.put(name, salary);
        }

        // Display the hash table (employee details)
        System.out.println("\nEmployee Details:");
        for (Map.Entry<String, Double> entry : employeeTable.entrySet()) {
            System.out.println("Name: " + entry.getKey() + ", Salary: " + entry.getValue());
        }

        // Search for an employee
        System.out.print("\nEnter employee name to search: ");
        String searchName = scanner.nextLine();

        if (employeeTable.containsKey(searchName)) {
            System.out.println("Salary of " + searchName + ": " + employeeTable.get(searchName));
        } else {
            System.out.println(searchName + " not found in the employee table.");
        }

        scanner.close();
    }
}
