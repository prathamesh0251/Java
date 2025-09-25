package assignment1;


public class Fibonacci {
    public static void printSeries(int n) {
        if (n <= 0) {
            System.out.println("Invalid number of terms for Fibonacci series.");
            return;
        }
        int a = 0;
        int b = 1;
        System.out.print("Fibonacci Series (" + n + " terms): ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}