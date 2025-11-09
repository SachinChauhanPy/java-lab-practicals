/**
 * ArgumentValidator.java
 * 
 * Purpose: This application validates command line arguments and checks if each argument
 *          begins with an uppercase letter. If any argument does not start with an 
 *          uppercase letter, an error message is displayed and the program terminates.
 * 
 * Rules:
 * - Each command line argument must start with an uppercase letter (A-Z)
 * - If an argument starts with a lowercase letter, digit, or special character, it fails
 * - The program will display an error message and terminate upon finding invalid argument
 * - Only uppercase letters at the beginning are required; rest of the string can be anything
 * 
 * Usage Examples:
 * java ArgumentValidator Hello World Java
 *   -> Valid (all start with uppercase)
 * 
 * java ArgumentValidator Hello world Java
 *   -> Invalid (world starts with lowercase 'w')
 * 
 * java ArgumentValidator Apple Banana 123Cherry
 *   -> Invalid (123Cherry starts with digit '1')
 * 
 * How it Works:
 * - charAt(0) gets the first character of each argument
 * - Character.isUpperCase() checks if it's an uppercase letter
 * - If validation fails, displays error and terminates with exit code 1
 */

public class ArgumentValidator {

    /**
     * Main method - Entry point of the program
     * Validates all command line arguments
     * 
     * @param args - Array of String arguments passed from command line
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Command Line Argument Validator");
        System.out.println("  (Uppercase Letter Checker)");
        System.out.println("========================================");
        System.out.println();
        
        // Check if at least one argument is provided
        if (args.length == 0) {
            System.out.println("No arguments provided!");
            System.out.println("Usage: java ArgumentValidator <arg1> <arg2> ...");
            System.out.println();
            System.out.println("Example: java ArgumentValidator Hello World Java");
            System.out.println();
            System.out.println("Note: Each argument must start with an uppercase letter");
            return;
        }
        
        // Display the arguments provided
        System.out.println("Arguments provided: " + args.length);
        System.out.println();
        
        // Loop through each argument to validate
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            
            // Check if argument is empty
            if (arg.length() == 0) {
                System.out.println("ERROR: Argument " + (i + 1) + " is empty!");
                System.out.println("All arguments must be non-empty strings.");
                System.out.println();
                System.out.println("Program terminated with error.");
                System.exit(1);
            }
            
            // Get the first character of the argument
            char firstChar = arg.charAt(0);
            
            // Check if the first character is an uppercase letter
            if (!Character.isUpperCase(firstChar)) {
                System.out.println("ERROR: Invalid argument found!");
                System.out.println();
                System.out.println("Argument " + (i + 1) + ": \"" + arg + "\"");
                System.out.println("First character: '" + firstChar + "'");
                System.out.println();
                System.out.println("Problem: This argument does not begin with an uppercase letter!");
                System.out.println();
                System.out.println("All arguments must start with uppercase letters (A-Z)");
                System.out.println();
                System.out.println("Program terminated with error.");
                System.exit(1);
            }
            
            // If valid, display the argument
            System.out.println("Argument " + (i + 1) + ": \"" + arg + "\" - Valid (starts with '" + firstChar + "')");
        }
        
        // If all arguments are valid, display success message
        System.out.println();
        System.out.println("========================================");
        System.out.println("  All Arguments Valid!");
        System.out.println("  All arguments start with uppercase letters");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Program Completed Successfully");
    }
}
