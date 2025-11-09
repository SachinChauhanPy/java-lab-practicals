/**
 * Program to demonstrate Multipath Inheritance (Diamond Inheritance Problem)
 * 
 * Class Hierarchy: A -> (B, C) -> D
 * 
 * This program illustrates:
 * - Multipath inheritance where class D inherits from both B and C
 * - Both B and C inherit from base class A
 * - This creates a diamond-shaped inheritance pattern
 * - How Java resolves the diamond problem through method resolution order
 * - Constructor chaining through multiple paths
 * - Method overriding and super keyword usage
 * 
 * Author: Java Practice
 * Date: November 2025
 */

/**
 * Base class A
 * Top of the inheritance hierarchy
 */
class A {
    protected String dataA;
    
    /**
     * Default constructor of class A
     */
    public A() {
        this.dataA = "Data from Class A";
        System.out.println("Constructor A called");
    }
    
    /**
     * Parameterized constructor of class A
     * @param dataA Data value for class A
     */
    public A(String dataA) {
        this.dataA = dataA;
        System.out.println("Constructor A (parameterized) called with: " + dataA);
    }
    
    /**
     * Method in class A
     */
    public void displayA() {
        System.out.println("Class A - " + dataA);
    }
    
    /**
     * Method to be overridden in subclasses
     */
    public void show() {
        System.out.println("Show method from Class A");
    }
}

/**
 * Class B extends A
 * First path in multipath inheritance
 */
class B extends A {
    protected String dataB;
    
    /**
     * Default constructor of class B
     */
    public B() {
        super();  // Calls A's default constructor
        this.dataB = "Data from Class B";
        System.out.println("Constructor B called");
    }
    
    /**
     * Parameterized constructor of class B
     * @param dataA Data for class A
     * @param dataB Data for class B
     */
    public B(String dataA, String dataB) {
        super(dataA);  // Calls A's parameterized constructor
        this.dataB = dataB;
        System.out.println("Constructor B (parameterized) called with: " + dataB);
    }
    
    /**
     * Display method in class B
     */
    public void displayB() {
        System.out.println("Class B - " + dataB);
    }
    
    /**
     * Override show method from class A
     */
    @Override
    public void show() {
        System.out.println("Show method from Class B");
    }
}

/**
 * Class C extends A
 * Second path in multipath inheritance
 */
class C extends A {
    protected String dataC;
    
    /**
     * Default constructor of class C
     */
    public C() {
        super();  // Calls A's default constructor
        this.dataC = "Data from Class C";
        System.out.println("Constructor C called");
    }
    
    /**
     * Parameterized constructor of class C
     * @param dataA Data for class A
     * @param dataC Data for class C
     */
    public C(String dataA, String dataC) {
        super(dataA);  // Calls A's parameterized constructor
        this.dataC = dataC;
        System.out.println("Constructor C (parameterized) called with: " + dataC);
    }
    
    /**
     * Display method in class C
     */
    public void displayC() {
        System.out.println("Class C - " + dataC);
    }
    
    /**
     * Override show method from class A
     */
    @Override
    public void show() {
        System.out.println("Show method from Class C");
    }
}

/**
 * Class D extends both B and C
 * This is NOT ALLOWED in Java - demonstrates the issue
 * Java uses Interfaces to resolve diamond inheritance
 * 
 * For this demonstration, we create D extending B
 * and show how interfaces would solve this problem
 */
class D extends B {
    protected String dataD;
    
    /**
     * Default constructor of class D
     */
    public D() {
        super();  // Calls B's default constructor (which calls A's)
        this.dataD = "Data from Class D";
        System.out.println("Constructor D called");
    }
    
    /**
     * Parameterized constructor of class D
     * @param dataA Data for class A
     * @param dataB Data for class B
     * @param dataD Data for class D
     */
    public D(String dataA, String dataB, String dataD) {
        super(dataA, dataB);  // Calls B's parameterized constructor
        this.dataD = dataD;
        System.out.println("Constructor D (parameterized) called with: " + dataD);
    }
    
    /**
     * Display method in class D
     */
    public void displayD() {
        System.out.println("Class D - " + dataD);
    }
    
    /**
     * Override show method - demonstrates method resolution
     */
    @Override
    public void show() {
        System.out.println("Show method from Class D");
    }
    
    /**
     * Call specific method from each class in hierarchy
     */
    public void displayAll() {
        displayA();
        displayB();
        displayD();
    }
}

/**
 * Interface I1 - demonstrates resolving diamond problem
 */
interface I1 {
    String I1_DATA = "Data from Interface I1";
    void methodI1();
}

/**
 * Interface I2 - demonstrates resolving diamond problem
 */
interface I2 {
    String I2_DATA = "Data from Interface I2";
    void methodI2();
}

/**
 * Class E extends B and implements I1, I2
 * This shows how interfaces solve the diamond problem
 * while still maintaining multipath inheritance
 */
class E extends B implements I1, I2 {
    protected String dataE;
    
    /**
     * Default constructor of class E
     */
    public E() {
        super();
        this.dataE = "Data from Class E";
        System.out.println("Constructor E called");
    }
    
    /**
     * Parameterized constructor of class E
     * @param dataA Data for class A
     * @param dataB Data for class B
     * @param dataE Data for class E
     */
    public E(String dataA, String dataB, String dataE) {
        super(dataA, dataB);
        this.dataE = dataE;
        System.out.println("Constructor E (parameterized) called with: " + dataE);
    }
    
    /**
     * Implement methodI1 from interface I1
     */
    @Override
    public void methodI1() {
        System.out.println("Method from Interface I1: " + I1_DATA);
    }
    
    /**
     * Implement methodI2 from interface I2
     */
    @Override
    public void methodI2() {
        System.out.println("Method from Interface I2: " + I2_DATA);
    }
    
    /**
     * Display all data from class hierarchy and interfaces
     */
    public void displayAll() {
        displayA();
        displayB();
        System.out.println("Class E - " + dataE);
        methodI1();
        methodI2();
    }
}

/**
 * Main class to demonstrate multipath inheritance
 */
public class MultiPathInheritanceDemo {
    
    /**
     * Main method - Entry point of the program
     * Demonstrates multipath inheritance concepts
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        D objD = new D("Base Data", "B Data", "D Data");
        objD.displayAll();
        objD.show();
        
        A refA = objD;
        System.out.println("D object as A: ");
        refA.show();
        
        B refB = objD;
        System.out.println("D object as B: ");
        refB.show();
        
        C objC = new C("Base Data", "C Data");
        objC.displayA();
        objC.displayC();
        objC.show();
        
        E objE = new E("Base Data", "B Data", "E Data");
        objE.displayAll();
        
        I1 refI1 = objE;
        System.out.println("E object as I1: ");
        refI1.methodI1();
        
        I2 refI2 = objE;
        System.out.println("E object as I2: ");
        refI2.methodI2();
    }
}
