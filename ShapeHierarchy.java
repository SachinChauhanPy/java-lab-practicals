/**
 * ShapeHierarchy.java - All classes in one file
 * 
 * Purpose: Demonstrate abstract class and Dynamic Method Dispatch
 *          with all classes (abstract + subclasses) in a single file
 * 
 * ABSTRACT CLASS:
 * - A class declared with 'abstract' keyword
 * - Cannot be instantiated directly
 * - Can have abstract methods (no implementation) and concrete methods
 * - Subclasses must override abstract methods
 * 
 * DYNAMIC METHOD DISPATCH (Runtime Polymorphism):
 * - The appropriate method is called at runtime based on object type
 * - Parent class reference can point to child class objects
 * - The actual method called depends on the object type, not reference type
 * 
 * File Structure:
 * 1. Abstract Shape class (lines ~30-65)
 * 2. Triangle subclass (lines ~70-110)
 * 3. Rectangle subclass (lines ~115-155)
 * 4. Circle subclass (lines ~160-200)
 * 5. Main ShapeHierarchy class with main() method (lines ~205-end)
 */

// ============================================================
// ABSTRACT CLASS: Shape
// ============================================================
abstract class Shape {
    protected String shapeName;
    
    /**
     * Constructor for Shape
     */
    public Shape(String shapeName) {
        this.shapeName = shapeName;
    }
    
    /**
     * Abstract method area()
     * Must be overridden by all subclasses
     */
    public abstract double area();
    
    /**
     * Concrete method (non-abstract)
     */
    public void display() {
        System.out.println("Shape: " + shapeName);
        System.out.println("Area: " + area());
    }
    
    /**
     * Getter for shape name
     */
    public String getShapeName() {
        return shapeName;
    }
}

// ============================================================
// SUBCLASS 1: Triangle
// ============================================================
class Triangle extends Shape {
    private double base;
    private double height;
    
    /**
     * Constructor for Triangle
     * 
     * @param base - Base of the triangle
     * @param height - Height of the triangle
     */
    public Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }
    
    /**
     * Override abstract method area()
     * Calculate area of triangle: (base × height) / 2
     */
    @Override
    public double area() {
        return (base * height) / 2.0;
    }
    
    /**
     * Override display method for triangle-specific details
     */
    @Override
    public void display() {
        System.out.println("========== Triangle ==========");
        System.out.println("Base: " + base);
        System.out.println("Height: " + height);
        super.display();
        System.out.println("==============================");
    }
}

// ============================================================
// SUBCLASS 2: Rectangle
// ============================================================
class Rectangle extends Shape {
    private double length;
    private double width;
    
    /**
     * Constructor for Rectangle
     * 
     * @param length - Length of the rectangle
     * @param width - Width of the rectangle
     */
    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }
    
    /**
     * Override abstract method area()
     * Calculate area of rectangle: length × width
     */
    @Override
    public double area() {
        return length * width;
    }
    
    /**
     * Override display method for rectangle-specific details
     */
    @Override
    public void display() {
        System.out.println("========== Rectangle ==========");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        super.display();
        System.out.println("================================");
    }
}

// ============================================================
// SUBCLASS 3: Circle
// ============================================================
class Circle extends Shape {
    private double radius;
    
    /**
     * Constructor for Circle
     * 
     * @param radius - Radius of the circle
     */
    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }
    
    /**
     * Override abstract method area()
     * Calculate area of circle: π × r²
     */
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
    
    /**
     * Override display method for circle-specific details
     */
    @Override
    public void display() {
        System.out.println("========== Circle ==========");
        System.out.println("Radius: " + radius);
        super.display();
        System.out.println("============================");
    }
}

// ============================================================
// MAIN CLASS: ShapeHierarchy (with main method)
// ============================================================
public class ShapeHierarchy {
    
    /**
     * Main method - Entry point
     * Demonstrates Dynamic Method Dispatch with all shapes
     */
    public static void main(String[] args) {
        System.out.println("================================================");
        System.out.println("  Shape Hierarchy - Single File");
        System.out.println("  Abstract Class & Dynamic Method Dispatch");
        System.out.println("================================================");
        System.out.println();
        
        // Example 1: Direct object creation and method call
        System.out.println("Example 1: Direct Method Calls");
        System.out.println("------------------------------");
        System.out.println();
        
        // Create Triangle object
        Triangle triangle = new Triangle(5, 10);
        triangle.display();
        System.out.println();
        
        // Create Rectangle object
        Rectangle rectangle = new Rectangle(4, 6);
        rectangle.display();
        System.out.println();
        
        // Create Circle object
        Circle circle = new Circle(7);
        circle.display();
        System.out.println();
        
        // Example 2: Using parent class reference (Dynamic Method Dispatch)
        System.out.println("================================================");
        System.out.println("Example 2: Dynamic Method Dispatch");
        System.out.println("         (Using Shape reference for all shapes)");
        System.out.println("------------------------------");
        System.out.println();
        
        // Array of Shape references pointing to different subclass objects
        Shape[] shapes = new Shape[3];
        
        // Store different shape objects in Shape array
        shapes[0] = new Triangle(8, 12);
        shapes[1] = new Rectangle(5, 8);
        shapes[2] = new Circle(5);
        
        // Loop through array and call area() on each shape
        System.out.println("Processing array of shapes:");
        System.out.println();
        
        for (int i = 0; i < shapes.length; i++) {
            System.out.println(shapes[i].getShapeName() + " Area: " + shapes[i].area());
        }
        System.out.println();
        
        // Example 3: Calculate total area using Dynamic Method Dispatch
        System.out.println("================================================");
        System.out.println("Example 3: Calculate Total Area");
        System.out.println("------------------------------");
        System.out.println();
        
        double totalArea = 0.0;
        for (int i = 0; i < shapes.length; i++) {
            // Dynamic dispatch - correct area() called for each shape
            totalArea = totalArea + shapes[i].area();
        }
        
        System.out.println("Total area of all shapes: " + totalArea);
        System.out.println();
        
        // Example 4: Demonstrate method overriding
        System.out.println("================================================");
        System.out.println("Example 4: Method Overriding Demonstration");
        System.out.println("------------------------------");
        System.out.println();
        
        // Create new shapes with different dimensions
        Shape shape1 = new Triangle(3, 4);
        Shape shape2 = new Rectangle(3, 4);
        Shape shape3 = new Circle(3);
        
        System.out.println("All shapes with related dimensions (3 and 4 or radius 3):");
        System.out.println();
        System.out.println("Triangle (base=3, height=4): " + shape1.area());
        System.out.println("Rectangle (length=3, width=4): " + shape2.area());
        System.out.println("Circle (radius=3): " + shape3.area());
        System.out.println();
        
        // Example 5: Detailed comparison
        System.out.println("================================================");
        System.out.println("Example 5: Detailed Comparison");
        System.out.println("------------------------------");
        System.out.println();
        
        Shape[] comparisonShapes = new Shape[3];
        comparisonShapes[0] = new Triangle(6, 8);
        comparisonShapes[1] = new Rectangle(6, 8);
        comparisonShapes[2] = new Circle(6);
        
        System.out.println("All shapes with dimension 6 (or related):");
        System.out.println();
        
        for (int i = 0; i < comparisonShapes.length; i++) {
            comparisonShapes[i].display();
            System.out.println();
        }
        
        // Summary
        System.out.println("================================================");
        System.out.println("  Key Concepts Demonstrated:");
        System.out.println("================================================");
        System.out.println();
        System.out.println("1. ABSTRACT CLASS (Shape):");
        System.out.println("   - Cannot be instantiated directly");
        System.out.println("   - Defines abstract method area()");
        System.out.println();
        System.out.println("2. SUBCLASSES (Triangle, Rectangle, Circle):");
        System.out.println("   - Extend Shape abstract class");
        System.out.println("   - Override abstract area() method");
        System.out.println("   - Each provides own implementation");
        System.out.println();
        System.out.println("3. DYNAMIC METHOD DISPATCH:");
        System.out.println("   - Shape reference used for all subclass objects");
        System.out.println("   - Correct area() called at RUNTIME");
        System.out.println("   - Based on actual object type");
        System.out.println();
        System.out.println("4. POLYMORPHISM:");
        System.out.println("   - Single interface for multiple implementations");
        System.out.println("   - Each shape calculates area differently");
        System.out.println("   - Code is flexible and extensible");
        System.out.println();
        System.out.println("================================================");
        System.out.println("  Program Completed Successfully");
        System.out.println("================================================");
    }
}
