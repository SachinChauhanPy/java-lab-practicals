/**
 * SecondMaximum.java
 * 
 * Purpose: This program finds the second maximum value from n numbers
 *          without using arrays
 * 
 * Algorithm:
 * 1. Take n (count of numbers) as input
 * 2. Initialize two variables: maximum and secondMaximum
 * 3. For each number entered:
 *    - If number > maximum, move current maximum to secondMaximum and update maximum
 *    - Else if number > secondMaximum and number < maximum, update secondMaximum
 * 4. Display the second maximum value
 * 
 * Example:
 * Input: 5 numbers - 45, 23, 89, 12, 56
 * Output: Second Maximum = 56
 * 
 * Note: We need at least 2 numbers to find a second maximum
 */

import java.util.Scanner;

public class SecondMaximum {

    /**
     * Main method - Entry point of the program
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Find Second Maximum Without Arrays");
        System.out.println("========================================");
        System.out.println();
        
        // Create a Scanner object for reading user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter the count of numbers
        System.out.print("Enter the count of numbers (n): ");
        int n = scanner.nextInt();
        
        System.out.println();
        
        // Validate input - need at least 2 numbers to find second maximum
        if (n < 2) {
            System.out.println("Error: Please enter at least 2 numbers to find second maximum.");
            scanner.close();
            return;
        }
        
        // Initialize variables to store maximum and second maximum
        // Using Integer.MIN_VALUE as initial value (smallest possible integer)
        int maximum = Integer.MIN_VALUE;
        int secondMaximum = Integer.MIN_VALUE;
        
        // Loop to read n numbers from user
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter number " + i + ": ");
            int num = scanner.nextInt();
            
            // Update maximum and second maximum based on the current number
            if (num > maximum) {
                // Current number is greater than maximum
                // So move current maximum to second maximum
                secondMaximum = maximum;
                maximum = num;
            } else if (num > secondMaximum && num != maximum) {
                // Current number is not maximum but greater than second maximum
                // and not equal to maximum
                secondMaximum = num;
            }
        }
        
        System.out.println();
        System.out.println("========================================");
        System.out.println("  Results");
        System.out.println("========================================");
        System.out.println();
        
        // Check if we found a valid second maximum
        if (secondMaximum == Integer.MIN_VALUE) {
            System.out.println("No second maximum found!");
            System.out.println("(All numbers might be equal or insufficient distinct values)");
        } else {
            System.out.println("Maximum Value:        " + maximum);
            System.out.println("Second Maximum Value: " + secondMaximum);
        }
        
        // Close the Scanner
        scanner.close();
        
        System.out.println();
        System.out.println("========================================");
        System.out.println("  Program Completed Successfully");
        System.out.println("========================================");
    }
}
