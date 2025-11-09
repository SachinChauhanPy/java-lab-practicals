/**
 * Package: pack1
 * Class: packclass
 * 
 * This class belongs to pack1 package and contains public methods
 * that can be accessed from other packages.
 * 
 * Purpose: Demonstrate package creation and member function access
 * Author: Java Practice
 * Date: November 2025
 */

package pack1;

/**
 * packclass - Contains various public methods accessible from other packages
 * Demonstrates different types of member functions and variables
 */
public class packclass {
    
    // Public member variables
    public String companyName = "Tech Solutions Inc.";
    public int companyYear = 2020;
    
    // Private member variables (not accessible from other packages)
    private double totalRevenue = 50000000.50;
    
    /**
     * Default constructor
     */
    public packclass() {
        System.out.println("packclass object created from pack1");
    }
    
    /**
     * Method to display company information
     * This public method can be accessed from other packages
     */
    public void displayCompanyInfo() {
        System.out.println("\n========== Company Information ==========");
        System.out.println("Company Name: " + companyName);
        System.out.println("Year Established: " + companyYear);
        System.out.println("Total Revenue: Rs " + totalRevenue);
        System.out.println("=========================================");
    }
    
    /**
     * Method to get company name
     * @return company name
     */
    public String getCompanyName() {
        System.out.println("getCompanyName() called from pack1.packclass");
        return companyName;
    }
    
    /**
     * Method to get company year
     * @return year when company was established
     */
    public int getCompanyYear() {
        System.out.println("getCompanyYear() called from pack1.packclass");
        return companyYear;
    }
    
    /**
     * Method to set company name
     * @param name new company name
     */
    public void setCompanyName(String name) {
        System.out.println("setCompanyName() called from pack1.packclass");
        this.companyName = name;
        System.out.println("Company name updated to: " + this.companyName);
    }
    
    /**
     * Method to set company year
     * @param year year of establishment
     */
    public void setCompanyYear(int year) {
        System.out.println("setCompanyYear() called from pack1.packclass");
        this.companyYear = year;
        System.out.println("Company year updated to: " + this.companyYear);
    }
    
    /**
     * Method to calculate bonus based on revenue
     * @param percentage bonus percentage
     * @return calculated bonus amount
     */
    public double calculateBonus(double percentage) {
        System.out.println("calculateBonus() called from pack1.packclass");
        double bonus = (totalRevenue * percentage) / 100;
        System.out.println("Bonus calculated: " + bonus + " (based on " + percentage + "% of revenue)");
        return bonus;
    }
    
    /**
     * Method to get employee count (dummy method)
     * @return employee count
     */
    public int getEmployeeCount() {
        System.out.println("getEmployeeCount() called from pack1.packclass");
        int employees = 250;
        System.out.println("Total employees: " + employees);
        return employees;
    }
    
    /**
     * Method to display all departments
     */
    public void displayDepartments() {
        System.out.println("\nDepartments available:");
        System.out.println("  1. Software Development");
        System.out.println("  2. Quality Assurance");
        System.out.println("  3. Human Resources");
        System.out.println("  4. Finance");
        System.out.println("  5. Marketing");
    }
    
    /**
     * Method to check if company is profitable
     * @return profitability status
     */
    public boolean isProfitable() {
        System.out.println("isProfitable() called from pack1.packclass");
        boolean profitable = totalRevenue > 0;
        System.out.println("Profitability status: " + (profitable ? "YES" : "NO"));
        return profitable;
    }
    
    /**
     * Private method - cannot be accessed from other packages
     */
    private void displayInternalData() {
        System.out.println("This is a private method and cannot be accessed from other packages");
    }
}
