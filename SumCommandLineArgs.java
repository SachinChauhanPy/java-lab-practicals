/**
 * SumCommandLineArgs.java
 * 
 * Purpose: This program takes two Double numbers as command line arguments
 *          and calculates their sum
 * 
 * Command Line Arguments:
 * - The program expects exactly 2 arguments
 * - Both arguments should be valid Double numbers (can be decimal values)
 * - Arguments are separated by spaces when running the program
 * 
 * Usage Examples:
 * java SumCommandLineArgs 10.5 20.3
 * java SumCommandLineArgs 5.0 15.75
 * java SumCommandLineArgs -10.5 25.5
 * 
 * Output Example:
 * First Number:  10.5
 * Second Number: 20.3
 * Sum:           30.8
 * 
 * How Command Line Arguments Work:
 * - When you run "java SumCommandLineArgs 10.5 20.3"
 * - args[0] = "10.5"
 * - args[1] = "20.3"
 * - We convert these strings to Double values using Double.parseDouble()
 */

public class SumCommandLineArgs {

    /**
     * Main method - Entry point of the program
     * Receives command line arguments in the args array
     * 
     * @param args - Array of String arguments passed from command line
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Sum of Two Double Numbers");
        System.out.println("  (Command Line Arguments)");
        System.out.println("========================================");
        System.out.println();
        
        // Check if exactly 2 arguments are provided
        if (args.length != 2) {
            System.out.println("Error: Invalid number of arguments!");
            System.out.println("Usage: java SumCommandLineArgs <number1> <number2>");
            System.out.println();
            System.out.println("Example: java SumCommandLineArgs 10.5 20.3");
            return;
        }
        
        // Declare variables to store the numbers and their sum
        double num1 = 0.0;
        double num2 = 0.0;
        double sum = 0.0;
        
        // Convert command line arguments from String to Double
        // args[0] is the first argument, args[1] is the second argument
        num1 = Double.parseDouble(args[0]);
        num2 = Double.parseDouble(args[1]);
        
        // Calculate the sum of the two numbers
        sum = num1 + num2;
        
        // Display the results
        System.out.println("First Number:  " + num1);
        System.out.println("Second Number: " + num2);
        System.out.println();
        System.out.println("Sum: " + sum);
        System.out.println();
        System.out.println("========================================");
        System.out.println("  Program Completed Successfully");
        System.out.println("========================================");
    }
}
