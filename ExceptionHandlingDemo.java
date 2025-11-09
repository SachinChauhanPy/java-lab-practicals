/**
 * Program to demonstrate Exception Handling in Java
 * 
 * This program illustrates:
 * - Try-Catch-Finally blocks
 * - NoSuchMethodException handling
 * - ArrayIndexOutOfBoundsException handling
 * - Throw statement to explicitly throw exceptions
 * - Multiple catch blocks
 * - Finally block execution
 * - Custom error messages
 * - Exception propagation
 * 
 * Author: Java Practice
 * Date: November 2025
 */

/**
 * Class to demonstrate exception handling techniques
 */
public class ExceptionHandlingDemo {
    
    /**
     * Method 1: Demonstrate ArrayIndexOutOfBoundsException with try-catch-finally
     * Attempts to access array elements and handles out-of-bounds access
     */
    public void demonstrateArrayIndexException() {
        System.out.println("\n========== EXAMPLE 1: ArrayIndexOutOfBoundsException ==========");
        
        int[] numbers = {10, 20, 30, 40, 50};
        
        // Example 1a: Valid access
        System.out.println("\n--- Scenario 1a: Valid Array Access ---");
        try {
            System.out.println("Array: {10, 20, 30, 40, 50}");
            System.out.println("Accessing index 2: " + numbers[2]);
            System.out.println("Successfully accessed valid index");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed for valid access");
        }
        
        // Example 1b: Out of bounds access (negative index)
        System.out.println("\n--- Scenario 1b: Negative Index Access ---");
        try {
            System.out.println("Attempting to access index -1...");
            System.out.println("Value at index -1: " + numbers[-1]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception Caught!");
            System.out.println("Exception Type: " + e.getClass().getName());
            System.out.println("Exception Message: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed - cleanup after negative index access");
        }
        
        // Example 1c: Out of bounds access (beyond array length)
        System.out.println("\n--- Scenario 1c: Index Beyond Array Length ---");
        try {
            System.out.println("Array length: " + numbers.length);
            System.out.println("Attempting to access index 10...");
            System.out.println("Value at index 10: " + numbers[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception Caught!");
            System.out.println("Exception Type: " + e.getClass().getName());
            System.out.println("Exception Message: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed - cleanup after out-of-bounds access");
        }
        
        // Example 1d: Nested try-catch for array operations
        System.out.println("\n--- Scenario 1d: Multiple Operations with Array ---");
        int[] data = {100, 200, 300};
        try {
            System.out.println("Performing multiple array accesses:");
            System.out.println("Index 0: " + data[0]);
            System.out.println("Index 1: " + data[1]);
            System.out.println("Index 2: " + data[2]);
            System.out.println("Attempting invalid access at index 5...");
            System.out.println("Index 5: " + data[5]);  // This will throw exception
            System.out.println("This line will not be executed");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception Caught during array operations!");
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally block - resource cleanup completed");
        }
    }
    
    /**
     * Method 2: Demonstrate NoSuchMethodException with throw statement
     * Uses reflection to check method existence
     */
    public void demonstrateNoSuchMethodException() {
        System.out.println("\n========== EXAMPLE 2: NoSuchMethodException ==========");
        
        // Example 2a: Try to invoke method through reflection
        System.out.println("\n--- Scenario 2a: Valid Method Call ---");
        try {
            Class<?> myClass = Class.forName("java.lang.String");
            System.out.println("Class: " + myClass.getName());
            System.out.println("Checking for method: length()");
            myClass.getMethod("length");
            System.out.println("Method 'length()' found successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        } catch (NoSuchMethodException e) {
            System.out.println("Method not found: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed for method search");
        }
        
        // Example 2b: Try to find non-existent method
        System.out.println("\n--- Scenario 2b: Non-existent Method Call ---");
        try {
            Class<?> myClass = Class.forName("java.lang.String");
            System.out.println("Class: " + myClass.getName());
            System.out.println("Checking for method: nonExistentMethod()");
            myClass.getMethod("nonExistentMethod");
            System.out.println("Method found!");
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        } catch (NoSuchMethodException e) {
            System.out.println("Exception Caught!");
            System.out.println("Exception Type: " + e.getClass().getName());
            System.out.println("Exception Message: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed for method search");
        }
        
        // Example 2c: Using throw to explicitly throw exception
        System.out.println("\n--- Scenario 2c: Explicit Throw of NoSuchMethodException ---");
        try {
            boolean methodExists = checkMethodExists("java.lang.String", "customMethod");
            if (!methodExists) {
                System.out.println("Method does not exist, throwing exception...");
            }
        } catch (NoSuchMethodException e) {
            System.out.println("Exception Caught!");
            System.out.println("Exception Type: " + e.getClass().getName());
            System.out.println("Exception Message: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }
    
    /**
     * Method to check if a method exists in a class (throws exception if not found)
     * @param className Name of the class to search
     * @param methodName Name of the method to find
     * @return true if method exists
     * @throws NoSuchMethodException if method is not found
     * @throws ClassNotFoundException if class is not found
     */
    public boolean checkMethodExists(String className, String methodName) 
            throws NoSuchMethodException, ClassNotFoundException {
        try {
            Class<?> myClass = Class.forName(className);
            System.out.println("Searching for method: " + methodName + " in class: " + className);
            myClass.getMethod(methodName);
            return true;
        } catch (NoSuchMethodException e) {
            System.out.println("Method '" + methodName + "' not found in class '" + className + "'");
            throw new NoSuchMethodException("The method '" + methodName + "' does not exist in " + className);
        }
    }
    
    /**
     * Method 3: Demonstrate multiple exception types with multiple catch blocks
     */
    public void demonstrateMultipleCatchBlocks() {
        System.out.println("\n========== EXAMPLE 3: Multiple Catch Blocks ==========");
        
        System.out.println("\n--- Scenario 3a: Catching ArrayIndexOutOfBoundsException ---");
        try {
            int[] arr = {1, 2, 3};
            System.out.println("Array size: " + arr.length);
            int value = arr[10];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException");
            System.out.println("Error details: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught general Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
        
        System.out.println("\n--- Scenario 3b: Catching arithmetic exception ---");
        try {
            int[] arr = {100, 200, 300};
            int result = arr[1] / 0;  // Causes ArithmeticException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException");
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException");
            System.out.println("Error: Cannot divide by zero");
        } catch (Exception e) {
            System.out.println("Caught general Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }
    
    /**
     * Method 4: Demonstrate throw statement with custom messages
     */
    public void demonstrateThrowStatement() {
        System.out.println("\n========== EXAMPLE 4: Using Throw Statement ==========");
        
        System.out.println("\n--- Scenario 4a: Throwing exception with custom message ---");
        try {
            int marks = 150;
            if (marks > 100) {
                throw new ArrayIndexOutOfBoundsException("Marks cannot exceed 100");
            }
            System.out.println("Marks: " + marks);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception Caught!");
            System.out.println("Custom Error Message: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
        
        System.out.println("\n--- Scenario 4b: Conditional throw ---");
        try {
            String[] subjects = {"Math", "Science", "English"};
            int index = 5;
            
            if (index >= subjects.length || index < 0) {
                throw new ArrayIndexOutOfBoundsException(
                    "Invalid index " + index + ". Array length: " + subjects.length);
            }
            System.out.println("Subject: " + subjects[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception Caught!");
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed - validation complete");
        }
    }
    
    /**
     * Method 5: Demonstrate finally block always executes
     */
    public void demonstrateFinally() {
        System.out.println("\n========== EXAMPLE 5: Finally Block Always Executes ==========");
        
        System.out.println("\n--- Scenario 5a: Exception occurs ---");
        try {
            System.out.println("Entering try block");
            int[] arr = {10};
            System.out.println("Attempting invalid access: " + arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught exception in catch block");
        } finally {
            System.out.println("Finally block executed (exception occurred)");
        }
        
        System.out.println("\n--- Scenario 5b: No exception occurs ---");
        try {
            System.out.println("Entering try block");
            int[] arr = {10, 20, 30};
            System.out.println("Valid access: " + arr[1]);
            System.out.println("No exception occurred");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught exception in catch block");
        } finally {
            System.out.println("Finally block executed (no exception occurred)");
        }
        
        System.out.println("\n--- Scenario 5c: Finally executes even with return ---");
        try {
            System.out.println("Entering try block with return");
            int[] arr = {100};
            System.out.println("Value: " + arr[0]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught");
        } finally {
            System.out.println("Finally block executed (even with implicit return)");
        }
    }
    
    /**
     * Main method - Entry point of the program
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        ExceptionHandlingDemo demo = new ExceptionHandlingDemo();
        
        demo.demonstrateArrayIndexException();
        demo.demonstrateNoSuchMethodException();
        demo.demonstrateMultipleCatchBlocks();
        demo.demonstrateThrowStatement();
        demo.demonstrateFinally();
    }
}
