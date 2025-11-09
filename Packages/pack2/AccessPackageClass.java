/**
 * Package: pack2
 * Class: AccessPackageClass
 * 
 * This class belongs to pack2 package and demonstrates how to:
 * - Import classes from another package (pack1)
 * - Access public member functions from imported class
 * - Create and use objects from imported package
 * 
 * Purpose: Demonstrate package import and inter-package communication
 * Author: Java Practice
 * Date: November 2025
 */

package pack2;

// Import the packclass from pack1
import pack1.packclass;

/**
 * AccessPackageClass - Accesses members of packclass from pack1
 * Demonstrates how to use imported package members
 */
public class AccessPackageClass {
    
    /**
     * Method to demonstrate basic access of packclass members
     */
    public void demonstrateBasicAccess() {
        System.out.println("\n========== BASIC ACCESS FROM pack2 ==========");
        
        // Create an instance of packclass from pack1
        packclass obj = new packclass();
        
        // Access public member variables
        System.out.println("\nAccessing public member variables:");
        System.out.println("Company Name: " + obj.companyName);
        System.out.println("Company Year: " + obj.companyYear);
    }
    
    /**
     * Method to demonstrate getter method access
     */
    public void demonstrateGetters() {
        System.out.println("\n========== TESTING GETTER METHODS ==========");
        
        packclass obj = new packclass();
        
        String name = obj.getCompanyName();
        System.out.println("Retrieved name: " + name);
        
        int year = obj.getCompanyYear();
        System.out.println("Retrieved year: " + year);
    }
    
    /**
     * Method to demonstrate setter method access
     */
    public void demonstrateSetters() {
        System.out.println("\n========== TESTING SETTER METHODS ==========");
        
        packclass obj = new packclass();
        
        // Call setter methods
        obj.setCompanyName("Global Tech Services");
        obj.setCompanyYear(2018);
        
        // Verify the changes
        System.out.println("\nVerifying updated values:");
        System.out.println("Updated Name: " + obj.companyName);
        System.out.println("Updated Year: " + obj.companyYear);
    }
    
    /**
     * Method to demonstrate business logic methods
     */
    public void demonstrateBusinessMethods() {
        System.out.println("\n========== TESTING BUSINESS METHODS ==========");
        
        packclass obj = new packclass();
        
        // Call methods that perform calculations and logic
        double bonus = obj.calculateBonus(5);
        System.out.println("Calculated bonus: " + bonus);
        
        int employees = obj.getEmployeeCount();
        System.out.println("Total employees: " + employees);
        
        boolean profitable = obj.isProfitable();
        System.out.println("Is company profitable? " + profitable);
    }
    
    /**
     * Method to demonstrate display methods
     */
    public void demonstrateDisplayMethods() {
        System.out.println("\n========== TESTING DISPLAY METHODS ==========");
        
        packclass obj = new packclass();
        
        // Display company information
        obj.displayCompanyInfo();
        
        // Display departments
        obj.displayDepartments();
    }
    
    /**
     * Method to demonstrate multiple object creation
     */
    public void demonstrateMultipleObjects() {
        System.out.println("\n========== WORKING WITH MULTIPLE OBJECTS ==========");
        
        // Create first object
        packclass obj1 = new packclass();
        obj1.setCompanyName("Alpha Corporation");
        System.out.println("Object 1 - " + obj1.companyName);
        
        // Create second object
        packclass obj2 = new packclass();
        obj2.setCompanyName("Beta Technologies");
        System.out.println("Object 2 - " + obj2.companyName);
        
        // Create third object
        packclass obj3 = new packclass();
        obj3.setCompanyName("Gamma Industries");
        System.out.println("Object 3 - " + obj3.companyName);
        
        System.out.println("\nAll objects created and their values stored independently");
    }
    
    /**
     * Main method - Entry point
     * Demonstrates all functionality of importing and accessing pack1.packclass
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        AccessPackageClass accessor = new AccessPackageClass();
        
        accessor.demonstrateBasicAccess();
        accessor.demonstrateGetters();
        accessor.demonstrateSetters();
        accessor.demonstrateBusinessMethods();
        accessor.demonstrateDisplayMethods();
        accessor.demonstrateMultipleObjects();
    }
}
