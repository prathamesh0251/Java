package assignment1;


import java.util.*;

abstract class Staff {
    String name;
    String address;

    Staff(String name, String address) {
        this.name = name;
        this.address = address;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}

class FullTimeStaff extends Staff {
    String department;
    double salary;
    double hra; // 8% of salary
    double da;  // 5% of salary

    FullTimeStaff(String name, String address, String department, double salary) {
        super(name, address);
        this.department = department;
        this.salary = salary;
        this.hra = 0.08 * salary;
        this.da = 0.05 * salary;
    }

    @Override
    double calculateSalary() {
        return salary + hra + da;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: " + salary);
        System.out.println("HRA (8%): " + hra);
        System.out.println("DA (5%): " + da);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println("-----------------------");
    }
}

class PartTimeStaff extends Staff {
    int numberOfHours;
    double ratePerHour;

    PartTimeStaff(String name, String address, int numberOfHours, double ratePerHour) {
        super(name, address);
        this.numberOfHours = numberOfHours;
        this.ratePerHour = ratePerHour;
    }

    @Override
    double calculateSalary() {
        return numberOfHours * ratePerHour;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Number of Hours: " + numberOfHours);
        System.out.println("Rate per Hour: " + ratePerHour);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println("-----------------------");
    }
}

public class StaffDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<FullTimeStaff> fullTimeStaffList = new ArrayList<>();
        List<PartTimeStaff> partTimeStaffList = new ArrayList<>();

        System.out.print("Enter number of staff to add: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.println("\nChoose staff type (1: FullTime, 2: PartTime): ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter address: ");
                String address = sc.nextLine();
                System.out.print("Enter department: ");
                String dept = sc.nextLine();
                System.out.print("Enter salary: ");
                double salary = sc.nextDouble();
                sc.nextLine(); // consume newline

                FullTimeStaff fts = new FullTimeStaff(name, address, dept, salary);
                fullTimeStaffList.add(fts);

            } else if (choice == 2) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter address: ");
                String address = sc.nextLine();
                System.out.print("Enter number of hours: ");
                int hours = sc.nextInt();
                System.out.print("Enter rate per hour: ");
                double rate = sc.nextDouble();
                sc.nextLine(); // consume newline

                PartTimeStaff pts = new PartTimeStaff(name, address, hours, rate);
                partTimeStaffList.add(pts);
            } else {
                System.out.println("Invalid choice! Skipping entry.");
            }
        }

        System.out.println("\n--- Full Time Staff Details ---");
        for (FullTimeStaff fts : fullTimeStaffList) {
            fts.display();
        }

        System.out.println("\n--- Part Time Staff Details ---");
        for (PartTimeStaff pts : partTimeStaffList) {
            pts.display();
        }

        sc.close();
    }
}
