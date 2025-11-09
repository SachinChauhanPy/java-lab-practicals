/**
 * PassByDemo.java
 * 
 * Purpose: This program demonstrates the difference between pass by value 
 *          and pass by reference in Java
 * 
 * Key Concepts:
 * 
 * PASS BY VALUE:
 * - Primitive data types (int, double, boolean, char, etc.) are passed by value
 * - A copy of the variable is passed to the method
 * - Changes made inside the method do NOT affect the original variable
 * - Example: int, float, double, boolean, char
 * 
 * PASS BY REFERENCE (In Java context - Object Reference):
 * - Objects (String, array, custom classes, etc.) are passed by reference
 * - However, IMPORTANT: Java passes the reference BY VALUE
 * - This means: The reference itself is copied, but both copies point to the same object
 * - Changes made to the object's properties DO affect the original object
 * - But reassigning the reference inside method does NOT affect the original reference
 * 
 * Example 1 - Pass By Value (Primitive):
 * Original: x = 10
 * After method: x = 10 (unchanged, because copy was modified)
 * 
 * Example 2 - Pass By Reference (Object):
 * Original object properties change when modified in method
 * But if you reassign the object reference, it doesn't affect the original
 * 
 * Simple Rule:
 * - Primitives: Changes INSIDE method do NOT affect original variable
 * - Objects: Changes to object properties DO affect original object
 * - Objects: Reassignment INSIDE method does NOT affect original reference
 */

public class PassByDemo {
    
    // Simple helper class to demonstrate pass by reference
    static class Person {
        String name;
        int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        public void display() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }
    
    /**
     * Example 1: Pass By Value - Primitive Type (int)
     * Changes to the parameter do NOT affect the original variable
     */
    public static void modifyPrimitive(int num) {
        System.out.println("  Inside method - Before: num = " + num);
        num = num + 100; // Modify the copy
        System.out.println("  Inside method - After:  num = " + num);
    }
    
    /**
     * Example 2: Pass By Reference - Object (Modifying object properties)
     * Changes to object properties DO affect the original object
     */
    public static void modifyObjectProperties(Person person) {
        System.out.println("  Inside method - Before: " );
        System.out.print("    ");
        person.display();
        
        // Modify the object's properties
        person.name = "Modified Name";
        person.age = 99;
        
        System.out.println("  Inside method - After: " );
        System.out.print("    ");
        person.display();
    }
    
    /**
     * Example 3: Pass By Reference - Object (Reassigning reference)
     * Reassigning the reference INSIDE method does NOT affect the original reference
     */
    public static void reassignObjectReference(Person person) {
        System.out.println("  Inside method - Before reassignment: ");
        System.out.print("    ");
        person.display();
        
        // Reassign to a new object
        // This only changes the local parameter reference, not the original
        person = new Person("Brand New Person", 25);
        
        System.out.println("  Inside method - After reassignment: ");
        System.out.print("    ");
        person.display();
    }
    
    /**
     * Example 4: Pass By Value - Array (but array reference)
     * Arrays in Java are objects, so the reference is passed
     * Modifying array elements DOES affect the original array
     * But reassigning the array reference does NOT
     */
    public static void modifyArrayElements(int[] arr) {
        System.out.println("  Inside method - Before: arr[0] = " + arr[0]);
        arr[0] = 999; // Modify the original array element
        System.out.println("  Inside method - After:  arr[0] = " + arr[0]);
    }
    
    /**
     * Main method - Demonstrates all examples
     */
    public static void main(String[] args) {
        System.out.println("================================================");
        System.out.println("  Pass By Value vs Pass By Reference in Java");
        System.out.println("================================================");
        System.out.println();
        
        // ===== EXAMPLE 1: PRIMITIVE TYPE - PASS BY VALUE =====
        System.out.println("Example 1: Primitive Type (int) - Pass By Value");
        System.out.println("----------------------------------------------");
        int myNumber = 10;
        System.out.println("Before method call: myNumber = " + myNumber);
        modifyPrimitive(myNumber);
        System.out.println("After method call:  myNumber = " + myNumber);
        System.out.println("RESULT: Original variable is UNCHANGED");
        System.out.println();
        
        // ===== EXAMPLE 2: OBJECT - PASS BY REFERENCE (Modify Properties) =====
        System.out.println("Example 2: Object - Pass By Reference");
        System.out.println("       (Modifying Object Properties)");
        System.out.println("----------------------------------------------");
        Person person1 = new Person("John", 30);
        System.out.println("Before method call: ");
        System.out.print("  ");
        person1.display();
        modifyObjectProperties(person1);
        System.out.println("After method call: ");
        System.out.print("  ");
        person1.display();
        System.out.println("RESULT: Original object properties ARE CHANGED");
        System.out.println();
        
        // ===== EXAMPLE 3: OBJECT - PASS BY REFERENCE (Reassign Reference) =====
        System.out.println("Example 3: Object - Pass By Reference");
        System.out.println("       (Reassigning Object Reference)");
        System.out.println("----------------------------------------------");
        Person person2 = new Person("Alice", 25);
        System.out.println("Before method call: ");
        System.out.print("  ");
        person2.display();
        reassignObjectReference(person2);
        System.out.println("After method call: ");
        System.out.print("  ");
        person2.display();
        System.out.println("RESULT: Original reference is UNCHANGED");
        System.out.println("        (Still points to original object)");
        System.out.println();
        
        // ===== EXAMPLE 4: ARRAY - PASS BY REFERENCE =====
        System.out.println("Example 4: Array - Pass By Reference");
        System.out.println("       (Modifying Array Elements)");
        System.out.println("----------------------------------------------");
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Before method call: numbers[0] = " + numbers[0]);
        modifyArrayElements(numbers);
        System.out.println("After method call:  numbers[0] = " + numbers[0]);
        System.out.println("RESULT: Original array elements ARE CHANGED");
        System.out.println();
        
        // ===== SUMMARY TABLE =====
        System.out.println("================================================");
        System.out.println("  Summary Table");
        System.out.println("================================================");
        System.out.println();
        System.out.println("Data Type              | Modify Value  | Reassign Ref");
        System.out.println("---------------------------------------------------");
        System.out.println("Primitive (int, etc)   | NOT affect    | NOT affect");
        System.out.println("Object (modify props)  | AFFECTS orig  | NOT affect");
        System.out.println("Object (reassign)      | NOT affect    | NOT affect");
        System.out.println("Array (modify element) | AFFECTS orig  | NOT affect");
        System.out.println();
        
        System.out.println("================================================");
        System.out.println("  Key Takeaways:");
        System.out.println("================================================");
        System.out.println();
        System.out.println("1. Java ALWAYS passes arguments by value");
        System.out.println();
        System.out.println("2. For primitives: A copy of the VALUE is passed");
        System.out.println("   - Changes inside method do NOT affect original");
        System.out.println();
        System.out.println("3. For objects: A copy of the REFERENCE is passed");
        System.out.println("   - Both copies point to SAME object in memory");
        System.out.println("   - Modifying object properties AFFECTS the original");
        System.out.println("   - Reassigning reference does NOT affect original");
        System.out.println();
        System.out.println("================================================");
        System.out.println("  Program Completed Successfully");
        System.out.println("================================================");
    }
}
