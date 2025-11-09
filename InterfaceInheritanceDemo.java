/**
 * Program to demonstrate Interface Inheritance in Java
 * 
 * This program illustrates:
 * - Single interface (P) as base
 * - Interface P extended by P1 and P2
 * - Interface P12 inheriting from both P1 and P2 (multiple inheritance)
 * - Each interface declares one constant and one method
 * - Class Q implements P12 (inherits all methods from P, P1, P2)
 * - Invoking inherited methods and displaying constants
 * 
 * Author: Java Practice
 * Date: November 2025
 */

/**
 * Base Interface P
 * Declares one constant and one method
 */
interface P {
    // Constant declared in interface P
    String P_CONSTANT = "This is constant from Interface P";
    
    /**
     * Method declared in interface P
     */
    void methodP();
}

/**
 * Interface P1 extends P
 * Inherits constant and method from P
 * Declares its own constant and method
 */
interface P1 extends P {
    // Constant declared in interface P1
    String P1_CONSTANT = "This is constant from Interface P1";
    
    /**
     * Method declared in interface P1
     */
    void methodP1();
}

/**
 * Interface P2 extends P
 * Inherits constant and method from P
 * Declares its own constant and method
 */
interface P2 extends P {
    // Constant declared in interface P2
    String P2_CONSTANT = "This is constant from Interface P2";
    
    /**
     * Method declared in interface P2
     */
    void methodP2();
}

/**
 * Interface P12 extends both P1 and P2
 * This represents multiple interface inheritance
 * Inherits all methods from: P, P1, P2
 * Declares its own constant and method
 */
interface P12 extends P1, P2 {
    // Constant declared in interface P12
    String P12_CONSTANT = "This is constant from Interface P12";
    
    /**
     * Method declared in interface P12
     */
    void methodP12();
}

/**
 * Class Q implements interface P12
 * Must implement all abstract methods from P12 hierarchy:
 * - methodP() from P
 * - methodP1() from P1
 * - methodP2() from P2
 * - methodP12() from P12
 */
class Q implements P12 {
    
    /**
     * Implementation of methodP from interface P
     * Displays constant from P
     */
    @Override
    public void methodP() {
        System.out.println("\n--- Method from Interface P ---");
        System.out.println(P_CONSTANT);
    }
    
    /**
     * Implementation of methodP1 from interface P1
     * Displays constant from P1
     */
    @Override
    public void methodP1() {
        System.out.println("\n--- Method from Interface P1 ---");
        System.out.println(P1_CONSTANT);
    }
    
    /**
     * Implementation of methodP2 from interface P2
     * Displays constant from P2
     */
    @Override
    public void methodP2() {
        System.out.println("\n--- Method from Interface P2 ---");
        System.out.println(P2_CONSTANT);
    }
    
    /**
     * Implementation of methodP12 from interface P12
     * Displays constant from P12
     */
    @Override
    public void methodP12() {
        System.out.println("\n--- Method from Interface P12 ---");
        System.out.println(P12_CONSTANT);
    }
}

/**
 * Main class to demonstrate interface inheritance
 */
public class InterfaceInheritanceDemo {
    
    /**
     * Main method - Entry point of the program
     * Creates instance of Q and invokes all inherited methods
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        Q objectQ = new Q();
        
        objectQ.methodP();
        objectQ.methodP1();
        objectQ.methodP2();
        objectQ.methodP12();
        
        System.out.println("\nConstants:");
        System.out.println("P: " + P.P_CONSTANT);
        System.out.println("P1: " + P1.P1_CONSTANT);
        System.out.println("P2: " + P2.P2_CONSTANT);
        System.out.println("P12: " + P12.P12_CONSTANT);
        
        P ref1 = objectQ;
        System.out.println("\nAs P reference:");
        ref1.methodP();
        
        P1 ref2 = objectQ;
        System.out.println("As P1 reference:");
        ref2.methodP();
        ref2.methodP1();
        
        P2 ref3 = objectQ;
        System.out.println("As P2 reference:");
        ref3.methodP();
        ref3.methodP2();
        
        P12 ref4 = objectQ;
        System.out.println("As P12 reference:");
        ref4.methodP();
        ref4.methodP1();
        ref4.methodP2();
        ref4.methodP12();
    }
}
