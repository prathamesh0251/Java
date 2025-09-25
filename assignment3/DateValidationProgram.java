package assignment3;

import java.util.Scanner;

//Step 1: User-defined exception
class InvalidDateException extends Exception {
 public InvalidDateException(String message) {
     super(message);
 }
}

//Step 2: MyDate class
class MyDate {
 int day, month, year;

 // Accepts the date from user
 public void acceptDate(Scanner scanner) throws InvalidDateException {
     System.out.print("Enter day (dd): ");
     day = scanner.nextInt();

     System.out.print("Enter month (mm): ");
     month = scanner.nextInt();

     System.out.print("Enter year (yyyy): ");
     year = scanner.nextInt();

     // Validate the date
     if (!isValidDate(day, month, year)) {
         throw new InvalidDateException("Invalid Date Entered!");
     }
 }

 // Displays the date
 public void displayDate() {
     System.out.println("Valid Date: " + String.format("%02d", day) + "-" +
                        String.format("%02d", month) + "-" + year);
 }

 // Validation logic
 private boolean isValidDate(int day, int month, int year) {
     // Check month range
     if (month < 1 || month > 12)
         return false;

     // Days in each month
     int[] daysInMonth = { 31, 28, 31, 30, 31, 30,
                           31, 31, 30, 31, 30, 31 };

     // Adjust for leap year
     if (month == 2 && isLeapYear(year)) {
         daysInMonth[1] = 29;
     }

     // Check day range
     return day >= 1 && day <= daysInMonth[month - 1];
 }

 // Leap year check
 private boolean isLeapYear(int year) {
     return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
 }
}

//Step 3: Main class
public class DateValidationProgram {
 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     MyDate date = new MyDate();

     try {
         date.acceptDate(scanner);
         date.displayDate();
     } catch (InvalidDateException e) {
         System.out.println("Exception: " + e.getMessage());
     } finally {
         scanner.close();
     }
 }
}
