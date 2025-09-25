package assignment3;

import java.util.*;

public class ColorListExample {
    public static void main(String[] args) {

        // Step 1: Create initial LinkedList of colors
        LinkedList<String> colors = new LinkedList<>();
        colors.add("red");
        colors.add("blue");
        colors.add("yellow");
        colors.add("orange");

        System.out.println("Original list:");
        displayUsingIterator(colors);

        System.out.println("\nList in reverse order:");
        displayInReverse(colors);

        // Step 2: Create another list with pink and green
        LinkedList<String> newColors = new LinkedList<>();
        newColors.add("pink");
        newColors.add("green");

        // Step 3: Insert newColors between blue and yellow
        // Find index of "blue"
        int index = colors.indexOf("blue");

        if (index != -1 && index + 1 < colors.size()) {
            colors.addAll(index + 1, newColors);
        } else {
            System.out.println("Could not find correct position to insert new colors.");
        }

        System.out.println("\nUpdated list after inserting pink and green between blue and yellow:");
        displayUsingIterator(colors);
    }

    // Display list using Iterator
    public static void displayUsingIterator(LinkedList<String> list) {
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }

    // Display list in reverse using ListIterator
    public static void displayInReverse(LinkedList<String> list) {
        ListIterator<String> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            System.out.print(listIterator.previous() + " ");
        }
        System.out.println();
    }
}

