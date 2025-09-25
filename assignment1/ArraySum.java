package assignment1;

import java.util.*;

public class ArraySum { //Array sum and Array sort
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0;

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        Arrays.sort(arr); // Sorting array in ascending order

        System.out.println("Sum of array elements: " + sum);

        System.out.print("Array in ascending order: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
