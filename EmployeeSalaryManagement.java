/**
 * Program to demonstrate Inheritance in Java
 * 
 * This program defines a base class Employee with subclass Salary.
 * It demonstrates:
 * - Single level inheritance
 * - Constructor chaining
 * - Method overriding
 * - Arrays of objects
 * - Filtering and displaying data based on conditions
 * 
 * Author: Java Practice
 * Date: November 2025
 */

import java.util.Scanner;

/**
 * Base class Employee
 * Contains basic employee information: ID and Name
 */
class Employee {
    // Member variables
    protected int employee_id;
    protected String employee_name;
    
    /**
     * Default constructor
     */
    public Employee() {
        this.employee_id = 0;
        this.employee_name = "";
    }
    
    /**
     * Parameterized constructor
     * @param employee_id ID of the employee
     * @param employee_name Name of the employee
     */
    public Employee(int employee_id, String employee_name) {
        this.employee_id = employee_id;
        this.employee_name = employee_name;
    }
    
    /**
     * Display basic employee information
     */
    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employee_id);
        System.out.println("Employee Name: " + employee_name);
    }
}

/**
 * Subclass Salary extends Employee
 * Adds designation and monthly_salary information
 */
class Salary extends Employee {
    // Additional member variables
    protected String designation;
    protected double monthly_salary;
    
    /**
     * Default constructor
     */
    public Salary() {
        super();  // Call parent class default constructor
        this.designation = "";
        this.monthly_salary = 0.0;
    }
    
    /**
     * Parameterized constructor
     * @param employee_id ID of the employee
     * @param employee_name Name of the employee
     * @param designation Job designation
     * @param monthly_salary Monthly salary in Rs
     */
    public Salary(int employee_id, String employee_name, String designation, double monthly_salary) {
        super(employee_id, employee_name);  // Call parent class parameterized constructor
        this.designation = designation;
        this.monthly_salary = monthly_salary;
    }
    
    /**
     * Display all details including parent class details
     */
    @Override
    public void displayEmployeeDetails() {
        super.displayEmployeeDetails();  // Call parent class method
        System.out.println("Designation: " + designation);
        System.out.println("Monthly Salary: Rs " + monthly_salary);
    }
    
    /**
     * Display employee details without line breaks (for table format)
     */
    public String getDetailsAsString() {
        return "ID: " + employee_id + " | Name: " + employee_name + 
               " | Designation: " + designation + " | Salary: Rs " + monthly_salary;
    }
    
    /**
     * Get the monthly salary
     * @return monthly_salary
     */
    public double getSalary() {
        return monthly_salary;
    }
}

/**
 * Main class for Employee Salary Management System
 */
public class EmployeeSalaryManagement {
    
    /**
     * Method to find and display employees with salary more than Rs. 20000
     * @param salaryArray Array of Salary objects
     * @param size Number of employees in the array
     */
    public static void displayHighSalaryEmployees(Salary[] salaryArray, int size) {
        System.out.println("\n========== EMPLOYEES WITH SALARY > Rs. 20000 ==========");
        
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (salaryArray[i] != null && salaryArray[i].getSalary() > 20000) {
                found = true;
                System.out.println("\n--- Employee " + (i + 1) + " ---");
                salaryArray[i].displayEmployeeDetails();
            }
        }
        
        if (!found) {
            System.out.println("No employees found with salary more than Rs. 20000");
        }
        System.out.println("========================================================\n");
    }
    
    /**
     * Method to display all employee details in table format
     * @param salaryArray Array of Salary objects
     * @param size Number of employees in the array
     */
    public static void displayAllEmployees(Salary[] salaryArray, int size) {
        System.out.println("\n========== ALL EMPLOYEES ==========");
        for (int i = 0; i < size; i++) {
            if (salaryArray[i] != null) {
                System.out.println("\n--- Employee " + (i + 1) + " ---");
                salaryArray[i].displayEmployeeDetails();
            }
        }
        System.out.println("====================================\n");
    }
    
    /**
     * Main method - Entry point of the program
     * Creates employee records and demonstrates class functionality
     * @param args Command line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("===== EMPLOYEE SALARY MANAGEMENT SYSTEM =====\n");
        
        System.out.print("Enter number of employees: ");
        int numEmployees = scanner.nextInt();
        scanner.nextLine();  // Consume newline character
        
        // Create array to store employee salary records
        Salary[] employees = new Salary[numEmployees];
        
        // Input employee details
        System.out.println("\n--- ENTER EMPLOYEE DETAILS ---");
        for (int i = 0; i < numEmployees; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            
            System.out.print("  Enter Employee ID: ");
            int empId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("  Enter Employee Name: ");
            String empName = scanner.nextLine();
            
            System.out.print("  Enter Designation: ");
            String designation = scanner.nextLine();
            
            System.out.print("  Enter Monthly Salary (Rs): ");
            double salary = scanner.nextDouble();
            scanner.nextLine();
            
            // Create Salary object and store in array
            employees[i] = new Salary(empId, empName, designation, salary);
        }
        
        // Display all employees
        displayAllEmployees(employees, numEmployees);
        
        // Display employees with salary more than Rs. 20000
        displayHighSalaryEmployees(employees, numEmployees);
        
        scanner.close();
    }
}
