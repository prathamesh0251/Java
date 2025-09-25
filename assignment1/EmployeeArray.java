package assignment1;

import java.util.Scanner;

class Employee {
    String name;
    double salary;

    
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    
    void display() {
        System.out.println("Name: " + name + ", Salary: " + salary);
    }
}

public class EmployeeArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee[] employees = new Employee[5]; // Array to hold 5 Employee objects

       
        for (int i = 0; i < employees.length; i++) {
            System.out.print("Enter name of employee " + (i + 1) + ": ");
            String name = sc.nextLine();

            System.out.print("Enter salary of employee " + (i + 1) + ": ");
            double salary = sc.nextDouble();
            sc.nextLine(); 

            employees[i] = new Employee(name, salary);
        }

      
        System.out.println("\nEmployee Details:");
        for (Employee emp : employees) {
            emp.display();
        }

        sc.close();
    }
}
