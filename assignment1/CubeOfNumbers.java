package assignment1;


public class CubeOfNumbers {
    public static void printSeries(int n) {
        if (n <= 0) {
            System.out.println("Invalid number of terms for Cube series.");
            return;
        }
        System.out.print("Cube of Numbers (" + n + " terms): ");
        for (int i = 1; i <= n; i++) {
            System.out.print((long)i * i * i + " "); // Use long for larger cubes
        }
        System.out.println();
    }
}