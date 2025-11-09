/**
 * StudentPercentage.java
 * 
 * Purpose: This program calculates the percentage marks of a student 
 *          given the marks of 6 subjects
 * 
 * Formula:
 * Percentage = (Total Marks / Maximum Marks) * 100
 * 
 * Assumptions:
 * - Each subject has a maximum of 100 marks
 * - Total maximum marks = 6 * 100 = 600 marks
 * - Percentage = (Sum of all 6 subject marks / 600) * 100
 * 
 * Example:
 * Input marks for 6 subjects: 85, 90, 78, 92, 88, 95
 * Total marks: 85 + 90 + 78 + 92 + 88 + 95 = 528
 * Percentage: (528 / 600) * 100 = 88.0%
 * 
 * The program will also display:
 * - Marks of each subject
 * - Total marks obtained
 * - Maximum marks (600)
 * - Percentage marks
 */

import java.util.Scanner;

public class StudentPercentage {

    /**
     * Main method - Entry point of the program
     * Reads marks for 6 subjects and calculates percentage
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Student Percentage Calculator");
        System.out.println("  (6 Subjects)");
        System.out.println("========================================");
        System.out.println();
        
        // Create a Scanner object for reading user input
        Scanner scanner = new Scanner(System.in);
        
        // Declare variables to store marks of 6 subjects
        int subject1;
        int subject2;
        int subject3;
        int subject4;
        int subject5;
        int subject6;
        
        // Declare variables for total and maximum marks
        int totalMarks = 0;
        int maximumMarks = 600; // 6 subjects * 100 marks each
        double percentage = 0.0;
        
        // Input marks for all 6 subjects
        System.out.println("Enter marks for all 6 subjects (out of 100):");
        System.out.println();
        
        System.out.print("Subject 1: ");
        subject1 = scanner.nextInt();
        
        System.out.print("Subject 2: ");
        subject2 = scanner.nextInt();
        
        System.out.print("Subject 3: ");
        subject3 = scanner.nextInt();
        
        System.out.print("Subject 4: ");
        subject4 = scanner.nextInt();
        
        System.out.print("Subject 5: ");
        subject5 = scanner.nextInt();
        
        System.out.print("Subject 6: ");
        subject6 = scanner.nextInt();
        
        System.out.println();
        
        // Calculate total marks by adding all subject marks
        totalMarks = subject1 + subject2 + subject3 + subject4 + subject5 + subject6;
        
        // Calculate percentage using the formula: (Total / Maximum) * 100
        percentage = (totalMarks * 100.0) / maximumMarks;
        
        // Display the results in a formatted table
        System.out.println("========================================");
        System.out.println("  Results");
        System.out.println("========================================");
        System.out.println();
        
        System.out.println("Marks Obtained:");
        System.out.println("  Subject 1: " + subject1);
        System.out.println("  Subject 2: " + subject2);
        System.out.println("  Subject 3: " + subject3);
        System.out.println("  Subject 4: " + subject4);
        System.out.println("  Subject 5: " + subject5);
        System.out.println("  Subject 6: " + subject6);
        System.out.println();
        
        System.out.println("Summary:");
        System.out.println("  Total Marks Obtained: " + totalMarks);
        System.out.println("  Maximum Marks:        " + maximumMarks);
        System.out.println("  Percentage:           " + percentage + "%");
        System.out.println();
        
        // Display grade based on percentage
        String grade = "";
        if (percentage >= 90) {
            grade = "A+ (Excellent)";
        } else if (percentage >= 80) {
            grade = "A (Very Good)";
        } else if (percentage >= 70) {
            grade = "B (Good)";
        } else if (percentage >= 60) {
            grade = "C (Fair)";
        } else if (percentage >= 50) {
            grade = "D (Pass)";
        } else {
            grade = "F (Fail)";
        }
        
        System.out.println("Grade: " + grade);
        System.out.println();
        System.out.println("========================================");
        System.out.println("  Program Completed Successfully");
        System.out.println("========================================");
        
        // Close the Scanner
        scanner.close();
    }
}
