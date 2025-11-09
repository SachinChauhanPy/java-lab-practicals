/**
 * StaticBlockDemo.java
 * 
 * Purpose: This program demonstrates static blocks and their execution order
 *          relative to the main() method
 * 
 * STATIC BLOCK - Key Concepts:
 * 
 * 1. Definition:
 *    - A block of code enclosed in curly braces {} preceded by 'static' keyword
 *    - Syntax: static { code here }
 * 
 * 2. Execution Timing:
 *    - Executes when the CLASS is LOADED into memory by JVM
 *    - This happens BEFORE any object is created
 *    - This happens BEFORE main() method is executed
 *    - Executes only ONCE per class loading
 * 
 * 3. Execution Order:
 *    a) Class is loaded by ClassLoader
 *    b) Static variables are initialized
 *    c) Static blocks execute (in order if multiple)
 *    d) main() method starts execution
 *    e) Instance objects are created (if needed)
 *    f) Non-static blocks and constructors execute
 * 
 * 4. Use Cases:
 *    - Initialize static variables
 *    - Load database drivers
 *    - Load configuration files
 *    - Set up resources needed by the entire class
 *    - Initialize static final constants that require complex logic
 * 
 * 5. Multiple Static Blocks:
 *    - If there are multiple static blocks, they execute in order
 *    - All execute before main() method
 * 
 * 6. Important Points:
 *    - Cannot use 'this' or 'super' inside static block (no instance context)
 *    - Can only access static members (variables and methods)
 *    - Cannot access non-static members directly
 *    - If initialization throws exception, ClassNotFoundException is thrown
 * 
 * Program Flow Visualization:
 * 1. JVM starts
 * 2. StaticBlockDemo class is loaded
 * 3. Static variables get memory
 * 4. Static block 1 executes  <-- YOU SEE THIS FIRST
 * 5. Static block 2 executes  <-- YOU SEE THIS SECOND
 * 6. main() method executes   <-- YOU SEE THIS THIRD
 * 7. Instance created
 * 8. Non-static block executes <-- YOU SEE THIS WHEN OBJECT CREATED
 * 9. Constructor executes      <-- YOU SEE THIS WHEN OBJECT CREATED
 */

public class StaticBlockDemo {
    
    // Static variable
    private static String staticVariable;
    
    // Static final constant that requires computation
    private static final int INITIAL_COUNT;
    
    /**
     * STATIC BLOCK 1
     * Executes first when class is loaded
     * Used to initialize static variables
     */
    static {
        System.out.println(">>> STATIC BLOCK 1 EXECUTED <<<");
        System.out.println("    This executes when class is loaded (BEFORE main)");
        System.out.println();
        
        staticVariable = "Initialized by Static Block 1";
        System.out.println("    Static variable initialized: " + staticVariable);
        System.out.println();
    }
    
    /**
     * STATIC BLOCK 2
     * Executes second when class is loaded
     * Multiple static blocks execute in order
     */
    static {
        System.out.println(">>> STATIC BLOCK 2 EXECUTED <<<");
        System.out.println("    This is another static block (also BEFORE main)");
        System.out.println();
        
        System.out.println("    Current static variable: " + staticVariable);
        staticVariable = staticVariable + " and updated by Static Block 2";
        System.out.println("    Static variable updated: " + staticVariable);
        System.out.println();
    }
    
    /**
     * STATIC BLOCK 3 with Complex Initialization
     * Demonstrates practical use of static block
     */
    static {
        System.out.println(">>> STATIC BLOCK 3 EXECUTED <<<");
        System.out.println("    This block demonstrates complex initialization");
        System.out.println();
        
        // Complex calculation
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum = sum + i;
        }
        System.out.println("    Complex calculation result (sum 1 to 5): " + sum);
        System.out.println();
    }
    
    /**
     * STATIC INITIALIZATION BLOCK for FINAL variable
     * Using static block to initialize static final variable
     */
    static {
        System.out.println(">>> STATIC BLOCK 4 - FINAL VARIABLE INITIALIZATION <<<");
        // Initialize static final variable with complex logic
        int result = 10 * 5;
        System.out.println("    Initializing FINAL static variable with: " + result);
        System.out.println();
    }
    
    // Initialize FINAL variable (done in static block)
    static {
        INITIAL_COUNT = 100;
        System.out.println(">>> STATIC FINAL CONSTANT INITIALIZED <<<");
        System.out.println("    INITIAL_COUNT = " + INITIAL_COUNT);
        System.out.println();
    }
    
    /**
     * NON-STATIC (INSTANCE) BLOCK
     * Executes when an object is created (AFTER static blocks and main)
     */
    {
        System.out.println("    ^^^ NON-STATIC BLOCK EXECUTED ^^^");
        System.out.println("    This executes when an object is created (AFTER main)");
        System.out.println();
    }
    
    /**
     * Constructor
     * Executes when an object is created (AFTER non-static block)
     */
    public StaticBlockDemo() {
        System.out.println("    ^^^ CONSTRUCTOR EXECUTED ^^^");
        System.out.println("    This executes after non-static block");
        System.out.println();
    }
    
    /**
     * Static method to display static variable
     */
    public static void displayStaticInfo() {
        System.out.println("Static Variable: " + staticVariable);
        System.out.println("Static Final Constant: " + INITIAL_COUNT);
    }
    
    /**
     * Main method - Entry point of the program
     * Executes AFTER all static blocks
     */
    public static void main(String[] args) {
        System.out.println("================================================");
        System.out.println(">>> MAIN METHOD STARTED <<<");
        System.out.println("================================================");
        System.out.println();
        System.out.println("The main() method is called AFTER all static blocks execute!");
        System.out.println();
        
        // Display static information
        System.out.println("Information from main():");
        System.out.println("-----------------------");
        displayStaticInfo();
        System.out.println();
        
        // Create an object to demonstrate non-static block and constructor
        System.out.println("Creating an object of StaticBlockDemo:");
        System.out.println("---------------------------------");
        StaticBlockDemo obj = new StaticBlockDemo();
        
        System.out.println("Object creation complete!");
        System.out.println();
        
        System.out.println("================================================");
        System.out.println(">>> EXECUTION FLOW SUMMARY <<<");
        System.out.println("================================================");
        System.out.println();
        System.out.println("Execution Order:");
        System.out.println("1. Class loaded by JVM");
        System.out.println("2. Static variables initialized");
        System.out.println("3. Static blocks execute (1, 2, 3, 4, 5 in order)");
        System.out.println("4. main() method starts");
        System.out.println("5. Object created (new StaticBlockDemo())");
        System.out.println("6. Non-static block executes");
        System.out.println("7. Constructor executes");
        System.out.println("8. main() method ends");
        System.out.println();
        
        System.out.println("================================================");
        System.out.println("  Program Completed Successfully");
        System.out.println("================================================");
    }
}
