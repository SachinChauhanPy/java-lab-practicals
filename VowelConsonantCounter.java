/**
 * VowelConsonantCounter.java
 * 
 * Purpose: This program accepts a line of text and counts the number of vowels
 *          and consonants in it
 * 
 * Definitions:
 * - Vowels: A, E, I, O, U (both uppercase and lowercase)
 * - Consonants: All alphabetic characters that are not vowels
 * - Non-alphabetic characters (digits, spaces, special chars) are ignored
 * 
 * Algorithm:
 * 1. Accept a line of text from user
 * 2. Loop through each character in the line
 * 3. For each alphabetic character:
 *    - If it's a vowel (A, E, I, O, U), increment vowel counter
 *    - Otherwise, increment consonant counter
 * 4. Display the count of vowels and consonants
 * 
 * Example:
 * Input: "Hello World"
 * Output:
 *   Total Vowels: 3 (e, o, o)
 *   Total Consonants: 7 (H, l, l, W, r, l, d)
 */

import java.util.Scanner;

public class VowelConsonantCounter {

    /**
     * Method to check if a character is a vowel
     * 
     * @param ch - character to check
     * @return true if character is a vowel, false otherwise
     */
    public static boolean isVowel(char ch) {
        // Convert character to lowercase for comparison
        ch = Character.toLowerCase(ch);
        
        // Check if the character is one of the vowels
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            return true;
        }
        return false;
    }

    /**
     * Main method - Entry point of the program
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Vowel & Consonant Counter");
        System.out.println("========================================");
        System.out.println();
        
        // Create a Scanner object for reading user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter a line of text
        System.out.print("Enter a line of text: ");
        String line = scanner.nextLine();
        
        System.out.println();
        
        // Declare variables to store counts
        int vowelCount = 0;
        int consonantCount = 0;
        
        // Loop through each character in the line
        for (int i = 0; i < line.length(); i++) {
            // Get the character at position i
            char ch = line.charAt(i);
            
            // Check if the character is alphabetic (a-z, A-Z)
            if (Character.isAlphabetic(ch)) {
                // Check if it's a vowel
                if (isVowel(ch)) {
                    vowelCount++;
                } else {
                    // If not a vowel and is alphabetic, it's a consonant
                    consonantCount++;
                }
            }
        }
        
        // Display the results
        System.out.println("========================================");
        System.out.println("  Analysis Results");
        System.out.println("========================================");
        System.out.println();
        
        System.out.println("Input Line: \"" + line + "\"");
        System.out.println("Line Length: " + line.length());
        System.out.println();
        
        System.out.println("Character Count:");
        System.out.println("  Total Vowels:      " + vowelCount);
        System.out.println("  Total Consonants:  " + consonantCount);
        System.out.println("  Total Alphabetic:  " + (vowelCount + consonantCount));
        System.out.println();
        
        // Calculate percentage of vowels and consonants
        int totalAlphabetic = vowelCount + consonantCount;
        
        if (totalAlphabetic > 0) {
            double vowelPercentage = (vowelCount * 100.0) / totalAlphabetic;
            double consonantPercentage = (consonantCount * 100.0) / totalAlphabetic;
            
            System.out.println("Percentage:");
            System.out.println("  Vowels:     " + vowelPercentage + "%");
            System.out.println("  Consonants: " + consonantPercentage + "%");
            System.out.println();
        } else {
            System.out.println("No alphabetic characters found in the input!");
            System.out.println();
        }
        
        System.out.println("========================================");
        System.out.println("  Program Completed Successfully");
        System.out.println("========================================");
        
        // Close the Scanner
        scanner.close();
    }
}
