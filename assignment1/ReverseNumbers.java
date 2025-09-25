package assignment1;
public class ReverseNumbers {

    public static void main(String[] args) {
        
        if (args.length == 0) {
            System.out.println("Usage: java ReverseNumber <number>");
            return; 
        }

        try {
          
            int originalNumber = Integer.parseInt(args[0]);
            int reversedNumber = 0;
            int tempNumber = originalNumber; 

            
            boolean isNegative = false;
            if (tempNumber < 0) {
                isNegative = true;
                tempNumber = Math.abs(tempNumber);
            }

          
            while (tempNumber != 0) {
                int digit = tempNumber % 10; 
                reversedNumber = reversedNumber * 10 + digit; 
                tempNumber /= 10; 
            }

          
            if (isNegative) {
                reversedNumber = -reversedNumber;
            }

            System.out.println("Original Number: " + originalNumber);
            System.out.println("Reversed Number: " + reversedNumber);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please provide a valid integer.");
        }
    }
}