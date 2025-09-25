package assignment1;

import java.util.Scanner;

class  Employee {
 int id;
 String name;
 double salary;


 // Default Constructor
 public Employee() {
     this.id = 0;
     this.name = "Unknown";
     this.salary = 0.0;
 }

 // Method to accept employee details
 public void accept(Scanner sc) {
     System.out.print("Enter Employee ID: ");
     this.id = sc.nextInt();
     sc.nextLine(); // Consume newline
     System.out.print("Enter Employee Name: ");
     this.name = sc.nextLine();
     System.out.print("Enter Employee Salary: ");
     this.salary = sc.nextDouble();
 }

 // Method to display employee details
 public void display() {
     System.out.println("ID: " + id);
     System.out.println("Name: " + name);
     System.out.println("Salary: " + salary);
 }
}

//Manager Subclass Definition
class Manager extends Employee {
 private double bonus;

 // Default Constructor
 public Manager() {
     super(); // Call Employee's default constructor
     this.bonus = 0.0;
 }

 // Method to accept manager details (overrides Employee's accept)
 @Override
 public void accept(Scanner sc) {
     super.accept(sc); // Call Employee's accept method
     System.out.print("Enter Manager Bonus: ");
     this.bonus = sc.nextDouble();
 }

 // Method to display manager details (overrides Employee's display)
 @Override
 public void display() {
     super.display(); // Call Employee's display method
     System.out.println("Bonus: " + bonus);
     System.out.println("Total Salary (Salary + Bonus): " + (salary + bonus));
 }

 // Method to calculate total salary
 public double getTotalSalary() {
     return salary + bonus;
 }
}

//Main class to demonstrate the functionality
public class CompanyPayroll {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.print("Enter the number of Managers: ");
     int n = sc.nextInt();

     Manager[] managers = new Manager[n];
     for (int i = 0; i < n; i++) {
         System.out.println("\nEnter details for Manager " + (i + 1) + ":");
         managers[i] = new Manager();
         managers[i].accept(sc);
     }

     // Find the manager with the maximum total salary
     Manager maxSalaryManager = null;
     if (n > 0) {
         maxSalaryManager = managers[0];
         for (int i = 1; i < n; i++) {
             if (managers[i].getTotalSalary() > maxSalaryManager.getTotalSalary()) {
                 maxSalaryManager = managers[i];
             }
         }
     }

     System.out.println("\nDetails of the Manager with Maximum Total Salary:");
     if (maxSalaryManager != null) {
         maxSalaryManager.display();
     } else {
         System.out.println("No managers entered.");
     }

     sc.close();
 }
}