package assignment1;

import java.util.Scanner;

public class Manager extends Employee {
    private double bonus;

    public Manager() {
        super(); // Calls Employee's default constructor
    }

    public void accept(Scanner sc) {
        super.accept(sc);
        System.out.print("Bonus: ");
        bonus = sc.nextDouble();
    }

    public void display() {
        super.display();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + getTotalSalary());
    }

    public double getTotalSalary() {
        return salary + bonus;
    }
}
