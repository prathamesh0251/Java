package series;

import series.Fibonacci;
import series.CubeOfNumbers;
import series.SquareOfNumbers;

public class Main {
    public static void main(String[] args) {
        int terms = 10;

        Fibonacci.printSeries(terms);
        CubeOfNumbers.printSeries(terms);
        SquareOfNumbers.printSeries(terms);
    }
}