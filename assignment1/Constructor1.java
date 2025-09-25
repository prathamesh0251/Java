package assignment1;

class MyNumber {
    private int number;

    // Default constructor
    MyNumber() {
        this.number = 0;
    }

    // Parameterized constructor
    MyNumber(int number) {
        this.number = number;
    }

    boolean isNegative() {
        return number < 0;
    }

    boolean isPositive() {
        return number > 0;
    }

    boolean isOdd() {
        return number % 2 != 0;
    }

    boolean isEven() {
        return number % 2 == 0;
    }
}

public class Constructor1{
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a number as a command line argument.");
           
           
        

        try {
           
        	 int value = Integer.parseInt(args[0]);
             MyNumber num = new MyNumber(value);
           

            System.out.println("Number: " + value);
            System.out.println("Is Positive? " + num.isPositive());
            System.out.println("Is Negative? " + num.isNegative());
            System.out.println("Is Even? " + num.isEven());
            System.out.println("Is Odd? " + num.isOdd());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Please enter a valid integer.");
        }
    }
        return ;
}
}
