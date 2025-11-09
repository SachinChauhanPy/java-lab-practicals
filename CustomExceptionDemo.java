/**
 * Program to demonstrate Custom Exception in Java
 * 
 * This program illustrates:
 * - Creating user-defined exceptions
 * - Extending Exception class
 * - Throwing custom exceptions
 * - Catching custom exceptions
 * - Exception handling in method contracts
 * - Custom error messages and details
 * 
 * Author: Java Practice
 * Date: November 2025
 */

import java.util.Scanner;

/**
 * Custom Exception Class
 * MyException - User-defined exception that extends Exception
 * Represents an exception when a value exceeds the allowed threshold
 */
class MyException extends Exception {
    
    // Member variable to store the invalid value
    private int invalidValue;
    
    /**
     * Default constructor
     */
    public MyException() {
        super("Custom Exception: Invalid value provided");
        this.invalidValue = 0;
    }
    
    /**
     * Constructor with custom message
     * @param message Custom error message
     */
    public MyException(String message) {
        super(message);
        this.invalidValue = 0;
    }
    
    /**
     * Constructor with message and invalid value
     * @param message Custom error message
     * @param value The invalid value that caused the exception
     */
    public MyException(String message, int value) {
        super(message);
        this.invalidValue = value;
    }
    
    /**
     * Get the invalid value
     * @return The value that caused the exception
     */
    public int getInvalidValue() {
        return invalidValue;
    }
    
    /**
     * Override toString method to provide detailed exception information
     * @return String representation of the exception
     */
    @Override
    public String toString() {
        return "MyException [Message: " + getMessage() + ", Invalid Value: " + invalidValue + "]";
    }
}

/**
 * ExceptionDemo Class
 * Contains the compute() method that throws MyException when value > 10
 */
class ExceptionDemo {
    
    // Threshold value
    private static final int THRESHOLD = 10;
    
    /**
     * Compute method that throws MyException if parameter > 10
     * @param value Integer value to process
     * @throws MyException if value is greater than 10
     */
    public void compute(int value) throws MyException {
        System.out.println("\ncompute() method called with value: " + value);
        System.out.println("Threshold limit: " + THRESHOLD);
        
        if (value > THRESHOLD) {
            // Throw custom exception when value exceeds threshold
            throw new MyException(
                "Value exceeds maximum allowed limit of " + THRESHOLD, 
                value
            );
        } else {
            System.out.println("Value " + value + " is within acceptable range");
            System.out.println("Computation successful!");
        }
    }
    
    /**
     * Compute method with additional processing
     * Demonstrates exception throwing with specific messages
     * @param value Integer value to process
     * @param message Additional context message
     * @throws MyException if value is greater than 10
     */
    public void compute(int value, String message) throws MyException {
        System.out.println("\ncompute() method called with value: " + value + " and message: " + message);
        System.out.println("Threshold limit: " + THRESHOLD);
        
        if (value > THRESHOLD) {
            throw new MyException(
                "Error in " + message + ": Value " + value + " exceeds limit " + THRESHOLD,
                value
            );
        } else {
            System.out.println("Processing: " + message);
            System.out.println("Value " + value + " processed successfully");
        }
    }
    
    /**
     * Safe compute method that returns result without throwing exception
     * Instead, it handles exception internally
     * @param value Integer value to process
     * @return true if value is valid, false otherwise
     */
    public boolean safeCompute(int value) {
        System.out.println("\nsafeCompute() method called with value: " + value);
        
        try {
            compute(value);
            return true;
        } catch (MyException e) {
            System.out.println("Exception caught in safeCompute():");
            System.out.println("  Exception: " + e.toString());
            System.out.println("  Message: " + e.getMessage());
            System.out.println("  Invalid value: " + e.getInvalidValue());
            return false;
        }
    }
}

/**
 * Main class to demonstrate custom exception usage
 */
public class CustomExceptionDemo {
    
    /**
     * Example 1: Basic exception throwing and catching
     */
    public static void example1() {
        System.out.println("\n========== EXAMPLE 1: Basic Exception Throwing ==========");
        
        ExceptionDemo demo = new ExceptionDemo();
        
        // Test case 1: Value within range
        System.out.println("\n--- Test Case 1: Value within acceptable range ---");
        try {
            demo.compute(5);
            System.out.println("No exception thrown");
        } catch (MyException e) {
            System.out.println("MyException caught: " + e.getMessage());
        }
        
        // Test case 2: Value exceeds range
        System.out.println("\n--- Test Case 2: Value exceeds acceptable range ---");
        try {
            demo.compute(15);
            System.out.println("No exception thrown");
        } catch (MyException e) {
            System.out.println("MyException caught!");
            System.out.println("Exception details: " + e.toString());
            System.out.println("Exception message: " + e.getMessage());
            System.out.println("Invalid value: " + e.getInvalidValue());
        }
    }
    
    /**
     * Example 2: Multiple exception scenarios
     */
    public static void example2() {
        System.out.println("\n========== EXAMPLE 2: Multiple Test Cases ==========");
        
        ExceptionDemo demo = new ExceptionDemo();
        int[] testValues = {0, 5, 10, 11, 15, 20, 50, -5};
        
        for (int value : testValues) {
            try {
                System.out.println("\n--- Processing value: " + value + " ---");
                demo.compute(value);
                System.out.println("Result: Processing completed");
            } catch (MyException e) {
                System.out.println("MyException caught!");
                System.out.println("Message: " + e.getMessage());
                System.out.println("Invalid Value: " + e.getInvalidValue());
            }
        }
    }
    
    /**
     * Example 3: Overloaded compute method
     */
    public static void example3() {
        System.out.println("\n========== EXAMPLE 3: Overloaded Compute Method ==========");
        
        ExceptionDemo demo = new ExceptionDemo();
        
        // Test case 1: Valid value with message
        System.out.println("\n--- Test Case 1: Valid value with additional message ---");
        try {
            demo.compute(8, "User Data Processing");
            System.out.println("Processing completed successfully");
        } catch (MyException e) {
            System.out.println("MyException caught: " + e.getMessage());
        }
        
        // Test case 2: Invalid value with message
        System.out.println("\n--- Test Case 2: Invalid value with additional message ---");
        try {
            demo.compute(25, "Employee Salary Calculation");
            System.out.println("Processing completed successfully");
        } catch (MyException e) {
            System.out.println("MyException caught!");
            System.out.println("Error: " + e.getMessage());
            System.out.println("Invalid value: " + e.getInvalidValue());
        }
    }
    
    /**
     * Example 4: Internal exception handling
     */
    public static void example4() {
        System.out.println("\n========== EXAMPLE 4: Safe Compute Method (Internal Handling) ==========");
        
        ExceptionDemo demo = new ExceptionDemo();
        
        System.out.println("\n--- Safe Compute with valid value ---");
        boolean result1 = demo.safeCompute(7);
        System.out.println("Result: " + (result1 ? "Success" : "Failed"));
        
        System.out.println("\n--- Safe Compute with invalid value ---");
        boolean result2 = demo.safeCompute(18);
        System.out.println("Result: " + (result2 ? "Success" : "Failed"));
    }
    
    /**
     * Example 5: Exception propagation
     */
    public static void example5() {
        System.out.println("\n========== EXAMPLE 5: Exception Propagation ==========");
        
        ExceptionDemo demo = new ExceptionDemo();
        
        System.out.println("\n--- Catching and re-throwing exception ---");
        try {
            try {
                demo.compute(20);
            } catch (MyException e) {
                System.out.println("Inner catch block - caught MyException");
                System.out.println("Message: " + e.getMessage());
                
                // Re-throw the exception
                System.out.println("Re-throwing exception to outer block...");
                throw e;
            }
        } catch (MyException e) {
            System.out.println("Outer catch block - caught re-thrown MyException");
            System.out.println("Final handling: " + e.toString());
        }
    }
    
    /**
     * Example 6: Exception with finally block
     */
    public static void example6() {
        System.out.println("\n========== EXAMPLE 6: Exception with Finally Block ==========");
        
        ExceptionDemo demo = new ExceptionDemo();
        
        System.out.println("\n--- Test Case 1: Exception with finally ---");
        try {
            demo.compute(12);
        } catch (MyException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed - cleanup complete");
        }
        
        System.out.println("\n--- Test Case 2: No exception with finally ---");
        try {
            demo.compute(3);
        } catch (MyException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed - cleanup complete");
        }
    }
    
    /**
     * Example 7: Interactive input handling
     */
    public static void example7() {
        System.out.println("\n========== EXAMPLE 7: Interactive Input Handling ==========");
        
        Scanner scanner = new Scanner(System.in);
        ExceptionDemo demo = new ExceptionDemo();
        
        System.out.println("\nEnter values to test compute() method");
        System.out.println("(Values > 10 will throw MyException)");
        
        for (int i = 0; i < 3; i++) {
            System.out.print("\nEnter value " + (i + 1) + ": ");
            try {
                int value = scanner.nextInt();
                demo.compute(value);
                System.out.println("✓ Value accepted");
            } catch (MyException e) {
                System.out.println("✗ Exception thrown!");
                System.out.println("  Reason: " + e.getMessage());
            }
        }
        
        scanner.close();
    }
    
    /**
     * Main method - Entry point
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        example1();
        example2();
        example3();
        example4();
        example5();
        example6();
    }
}
