package assignment3;

import java.util.Scanner;

//Step 1: Create a user-defined exception
class NumberIsZeroException extends Exception {
 public NumberIsZeroException(String message) {
     super(message);
 }
}

public class PrimeChecker {

 // Method to check if a number is prime
 public static boolean isPrime(int num) {
     if (num <= 1) return false; // 0 and 1 are not prime
     for (int i = 2; i <= Math.sqrt(num); i++) {
         if (num % i == 0) return false;
     }
     return true;
 }

 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     try {
         // Input from user
         System.out.print("Enter a number: ");
         int number = scanner.nextInt();

         // Step 2: Throw custom exception if number is zero
         if (number == 0) {
             throw new NumberIsZeroException("Number is 0");
         }

         // Step 3: Check if number is prime
         if (isPrime(number)) {
             System.out.println(number + " is a prime number.");
         } else {
             System.out.println(number + " is not a prime number.");
         }

     } catch (NumberIsZeroException e) {
         System.out.println("Exception: " + e.getMessage());
     } catch (Exception e) {
         System.out.println("Invalid input! Please enter an integer.");
     } finally {
         scanner.close();
     }
 }
}

