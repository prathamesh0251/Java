package assignment1;


public class SquareOfNumbers {
    public static void printSeries(int n) {
        if (n <= 0) {
            System.out.println("Invalid number of terms for Square series.");
            return;
        }
        System.out.print("Square of Numbers (" + n + " terms): ");
        for (int i = 1; i <= n; i++) {
            System.out.print(i * i + " ");
        }
        System.out.println();
    }
}
