/**
 * MathOperations.java
 * 
 * Purpose: This program takes two numbers as input and performs basic mathematical operations on them
 * 
 * Operations Performed:
 * 1. Addition (a + b)
 * 2. Subtraction (a - b)
 * 3. Multiplication (a * b)
 * 4. Division (a / b)
 * 5. Modulus/Remainder (a % b)
 * 
 * Example:
 * Input: 10 and 3
 * Output:
 *   Addition: 10 + 3 = 13
 *   Subtraction: 10 - 3 = 7
 *   Multiplication: 10 * 3 = 30
 *   Division: 10 / 3 = 3
 *   Modulus: 10 % 3 = 1
 */

import java.util.Scanner;

public class MathOperations {

    /**
     * Method to perform all mathematical operations on two numbers
     * 
     * @param num1 - first number
     * @param num2 - second number
     */
    public static void performOperations(int num1, int num2) {
        // Declare variables to store results
        int addition;
        int subtraction;
        int multiplication;
        int division;
        int modulus;
        
        // Perform Addition
        addition = num1 + num2;
        
        // Perform Subtraction
        subtraction = num1 - num2;
        
        // Perform Multiplication
        multiplication = num1 * num2;
        
        // Perform Division (if divisor is not zero)
        if (num2 != 0) {
            division = num1 / num2;
        } else {
            division = 0;
        }
        
        // Perform Modulus (if divisor is not zero)
        if (num2 != 0) {
            modulus = num1 % num2;
        } else {
            modulus = 0;
        }
        
        // Display all results
        System.out.println();
        System.out.println("========================================");
        System.out.println("  Mathematical Operations Results");
        System.out.println("========================================");
        System.out.println();
        
        System.out.println("Number 1: " + num1);
        System.out.println("Number 2: " + num2);
        System.out.println();
        
        System.out.println("Addition:       " + num1 + " + " + num2 + " = " + addition);
        System.out.println("Subtraction:    " + num1 + " - " + num2 + " = " + subtraction);
        System.out.println("Multiplication: " + num1 + " * " + num2 + " = " + multiplication);
        
        // Show division result with warning if dividing by zero
        if (num2 != 0) {
            System.out.println("Division:       " + num1 + " / " + num2 + " = " + division);
        } else {
            System.out.println("Division:       Cannot divide by zero!");
        }
        
        // Show modulus result with warning if dividing by zero
        if (num2 != 0) {
            System.out.println("Modulus:        " + num1 + " % " + num2 + " = " + modulus);
        } else {
            System.out.println("Modulus:        Cannot find modulus with zero!");
        }
        
        System.out.println();
        System.out.println("========================================");
    }

    /**
     * Main method - Entry point of the program
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Mathematical Operations Calculator");
        System.out.println("========================================");
        System.out.println();
        
        // Create a Scanner object for reading user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter first number
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        
        // Prompt user to enter second number
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();
        
        // Call the method to perform all operations
        performOperations(num1, num2);
        
        // Close the Scanner
        scanner.close();
        
        System.out.println("  Program Completed Successfully");
        System.out.println("========================================");
    }
}
