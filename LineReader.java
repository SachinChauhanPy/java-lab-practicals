/**
 * LineReader.java
 * 
 * Purpose: This program reads lines from console until either:
 *          1. n lines have been read (where n is provided by user)
 *          2. User enters "quit" (case-insensitive)
 * 
 *          After reading all lines, the program displays:
 *          - All lines that were entered
 *          - Count of lines beginning with character 'A' or 'E' (case-insensitive)
 * 
 * Algorithm:
 * 1. Ask user for maximum number of lines to read
 * 2. Read lines one by one using a loop
 * 3. Stop when either n lines are read or "quit" is entered
 * 4. Store each line and check if it starts with 'A' or 'E'
 * 5. Display all entered lines and the count
 * 
 * Example:
 * Input:
 *   Max lines: 4
 *   Line 1: Apple
 *   Line 2: banana
 *   Line 3: Elephant
 *   Line 4: quit
 * 
 * Output:
 *   Lines entered: 3
 *   Apple
 *   banana
 *   Elephant
 *   Lines starting with A or E: 2
 */

import java.util.Scanner;

public class LineReader {

    /**
     * Method to check if a line starts with 'A' or 'E' (case-insensitive)
     * 
     * @param line - the line to check
     * @return true if line starts with A or E, false otherwise
     */
    public static boolean startsWithAorE(String line) {
        // Check if line is not empty
        if (line.length() == 0) {
            return false;
        }
        
        // Get the first character and convert to uppercase
        char firstChar = Character.toUpperCase(line.charAt(0));
        
        // Check if it's 'A' or 'E'
        if (firstChar == 'A' || firstChar == 'E') {
            return true;
        }
        return false;
    }

    /**
     * Main method - Entry point of the program
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Line Reader & Analyzer");
        System.out.println("========================================");
        System.out.println();
        
        // Create a Scanner object for reading user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user for maximum number of lines
        System.out.print("Enter maximum number of lines to read: ");
        int maxLines = scanner.nextInt();
        
        // Consume the newline character left by nextInt()
        scanner.nextLine();
        
        System.out.println();
        System.out.println("Instructions:");
        System.out.println("- Enter up to " + maxLines + " lines");
        System.out.println("- Type 'quit' to stop early (case-insensitive)");
        System.out.println();
        
        // Declare variables for storing lines
        // Using an array to store all lines entered
        String[] lines = new String[maxLines];
        
        // Counter for number of lines entered
        int lineCount = 0;
        
        // Counter for lines starting with A or E
        int countAorE = 0;
        
        // Loop to read lines
        for (int i = 0; i < maxLines; i++) {
            System.out.print("Line " + (i + 1) + ": ");
            String inputLine = scanner.nextLine();
            
            // Check if user entered "quit" (case-insensitive)
            if (inputLine.equalsIgnoreCase("quit")) {
                System.out.println();
                break;
            }
            
            // Store the line in array
            lines[i] = inputLine;
            lineCount++;
            
            // Check if the line starts with 'A' or 'E'
            if (startsWithAorE(inputLine)) {
                countAorE++;
            }
        }
        
        // Display the results
        System.out.println("========================================");
        System.out.println("  Lines Entered Summary");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Total lines entered: " + lineCount);
        System.out.println();
        
        // Display all entered lines if any were entered
        if (lineCount > 0) {
            System.out.println("Lines:");
            System.out.println("----- ");
            for (int i = 0; i < lineCount; i++) {
                System.out.println((i + 1) + ". " + lines[i]);
            }
            System.out.println();
        } else {
            System.out.println("No lines were entered!");
            System.out.println();
        }
        
        // Display count of lines starting with A or E
        System.out.println("Analysis:");
        System.out.println("---------");
        System.out.println("Lines beginning with 'A' or 'E': " + countAorE);
        
        if (lineCount > 0) {
            double percentage = (countAorE * 100.0) / lineCount;
            System.out.println("Percentage: " + percentage + "%");
        }
        
        System.out.println();
        System.out.println("========================================");
        System.out.println("  Program Completed Successfully");
        System.out.println("========================================");
        
        // Close the Scanner
        scanner.close();
    }
}
