package assignment1;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of Managers: ");
        int n = sc.nextInt();
        Manager[] m = new Manager[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Manager " + (i + 1) + ":");
            m[i] = new Manager(); // ✅ This works because Employee now has a default constructor
            m[i].accept(sc);
        }

        Manager max = m[0];
        for (int i = 1; i < n; i++) {
            if (m[i].getTotalSalary() > max.getTotalSalary())
                max = m[i];
        }

        System.out.println("\nManager with Highest Total Salary:");
        max.display();

        sc.close();
    }
}
