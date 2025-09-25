package assignment3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileAnalyzer {
    public static void main(String[] args) {
        // Specify the path to your file here
        String filePath = "sample.txt";

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                lineCount++;

                // Count characters (excluding newline)
                charCount += line.length();

                // Split line into words using whitespace regex
                String[] words = line.trim().split("\\s+");

                // Check for empty lines (which gives [""] when split)
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }

            System.out.println("File: " + filePath);
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);

        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}
