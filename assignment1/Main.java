package assignment1;
import assignment1.Fibonacci;
import assignment1.CubeOfNumbers;
import assignment1.SquareOfNumbers;

public class Main {
    public static void main(String[] args) {
        int terms = 10;

        Fibonacci.printSeries(terms);
        CubeOfNumbers.printSeries(terms);
        SquareOfNumbers.printSeries(terms);
    }
}
