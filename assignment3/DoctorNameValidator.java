package assignment3;

import java.util.Scanner;

//Step 1: Define a custom exception
class InvalidNameException extends Exception {
 public InvalidNameException(String message) {
     super(message);
 }
}

public class DoctorNameValidator {

 // Step 2: Validation method
 public static void validateName(String name) throws InvalidNameException {
     // Only letters and spaces allowed
     if (!name.matches("[a-zA-Z\\s]+")) {
         throw new InvalidNameException("Name is Invalid");
     }
 }

 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     System.out.print("Enter Doctor's Name: ");
     String doctorName = scanner.nextLine();

     try {
         validateName(doctorName);
         System.out.println("Doctor's Name is valid: " + doctorName);
     } catch (InvalidNameException e) {
         System.out.println("Exception: " + e.getMessage());
     } finally {
         scanner.close();
     }
 }
}

