/**
 * Student.java
 * 
 * Purpose: This class represents a student and computes their SPI (Semester Performance Index)
 *          following GTU (Gujarat Technological University) conventions
 * 
 * GTU SPI Calculation Method:
 * - SPI = (Sum of (Grade Point * Credit)) / (Total Credits)
 * - Each subject carries 5 credits
 * - 6 subjects are registered (Total 30 credits)
 * 
 * GTU Grade Point Scale (Standard):
 * Grade    Grade Point
 * A+       10
 * A        9
 * B+       8
 * B        7
 * C+       6
 * C        5
 * D+       4
 * D        3
 * F        0 (Fail)
 * 
 * Example SPI Calculation:
 * Subject 1: A  (9 points) * 5 credits = 45
 * Subject 2: B+ (8 points) * 5 credits = 40
 * Subject 3: A+ (10 points) * 5 credits = 50
 * Subject 4: B  (7 points) * 5 credits = 35
 * Subject 5: A  (9 points) * 5 credits = 45
 * Subject 6: B+ (8 points) * 5 credits = 40
 * --------------------------------------------------------
 * Total = 45 + 40 + 50 + 35 + 45 + 40 = 255
 * Total Credits = 30
 * SPI = 255 / 30 = 8.5
 * 
 * Data Members:
 * - id_no: Student ID number
 * - grades_obtained: Array of 6 grades (A+, A, B+, B, C+, C, D+, D, F)
 * - spi: Calculated semester performance index
 * 
 * Methods:
 * - Constructor: Initialize student with ID and grades
 * - calculate_spi(): Calculate SPI based on grades and credits
 * - display(): Display student information including SPI
 * - getGradePoint(): Convert letter grade to numeric grade point
 */

import java.util.Scanner;

public class Student {
    
    // Data Members
    private int id_no;
    private String[] grades_obtained;
    private double spi;
    
    // Constants
    private static final int NUM_SUBJECTS = 6;
    private static final int CREDITS_PER_SUBJECT = 5;
    private static final int TOTAL_CREDITS = NUM_SUBJECTS * CREDITS_PER_SUBJECT; // 30
    
    /**
     * Constructor to initialize a student object
     * 
     * @param id_no - Student ID number
     * @param grades_obtained - Array of 6 grades
     */
    public Student(int id_no, String[] grades_obtained) {
        this.id_no = id_no;
        this.grades_obtained = grades_obtained;
        this.spi = 0.0;
    }
    
    /**
     * Method to convert letter grade to GTU grade point
     * 
     * @param grade - Letter grade (A+, A, B+, B, C+, C, D+, D, F)
     * @return - Corresponding grade point (0-10)
     */
    public int getGradePoint(String grade) {
        // Convert grade to uppercase for comparison
        grade = grade.toUpperCase().trim();
        
        if (grade.equals("A+")) {
            return 10;
        } else if (grade.equals("A")) {
            return 9;
        } else if (grade.equals("B+")) {
            return 8;
        } else if (grade.equals("B")) {
            return 7;
        } else if (grade.equals("C+")) {
            return 6;
        } else if (grade.equals("C")) {
            return 5;
        } else if (grade.equals("D+")) {
            return 4;
        } else if (grade.equals("D")) {
            return 3;
        } else if (grade.equals("F")) {
            return 0;
        } else {
            System.out.println("Invalid grade: " + grade);
            return 0;
        }
    }
    
    /**
     * Method to calculate SPI for the student
     * Formula: SPI = (Sum of (Grade Point * Credit)) / Total Credits
     */
    public void calculate_spi() {
        int totalGradePoints = 0;
        
        // Calculate sum of grade points for all 6 subjects
        for (int i = 0; i < NUM_SUBJECTS; i++) {
            int gradePoint = getGradePoint(grades_obtained[i]);
            // Multiply by credits for this subject (5 credits each)
            totalGradePoints = totalGradePoints + (gradePoint * CREDITS_PER_SUBJECT);
        }
        
        // Calculate SPI: divide total grade points by total credits
        this.spi = (double) totalGradePoints / TOTAL_CREDITS;
    }
    
    /**
     * Method to display student information and SPI
     */
    public void display() {
        System.out.println("----------------------------------------");
        System.out.println("Student ID: " + id_no);
        System.out.println();
        
        System.out.println("Grades obtained in 6 subjects:");
        for (int i = 0; i < NUM_SUBJECTS; i++) {
            int gradePoint = getGradePoint(grades_obtained[i]);
            System.out.println("  Subject " + (i + 1) + ": " + grades_obtained[i] + " (Grade Point: " + gradePoint + ")");
        }
        
        System.out.println();
        System.out.println("Semester Performance Index (SPI): " + spi);
        System.out.println("----------------------------------------");
    }
    
    /**
     * Main method - Entry point of the program
     * Processes data for n students
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  SPI Calculator for Students");
        System.out.println("  (GTU Convention)");
        System.out.println("========================================");
        System.out.println();
        
        // Create a Scanner object for reading user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user for number of students
        System.out.print("Enter the number of students: ");
        int numStudents = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        System.out.println();
        
        // Array to store student objects
        Student[] students = new Student[numStudents];
        
        // Input data for each student
        for (int i = 0; i < numStudents; i++) {
            System.out.println("========== Student " + (i + 1) + " ==========");
            System.out.print("Enter Student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            // Create array to store 6 grades
            String[] grades = new String[NUM_SUBJECTS];
            
            System.out.println("Enter grades for 6 subjects (A+, A, B+, B, C+, C, D+, D, F):");
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                System.out.print("  Subject " + (j + 1) + " grade: ");
                grades[j] = scanner.nextLine();
            }
            
            // Create student object
            students[i] = new Student(id, grades);
            
            // Calculate SPI
            students[i].calculate_spi();
            
            System.out.println();
        }
        
        // Display all students' information
        System.out.println();
        System.out.println("========================================");
        System.out.println("  All Students' SPI Report");
        System.out.println("========================================");
        System.out.println();
        
        double totalSPI = 0.0;
        for (int i = 0; i < numStudents; i++) {
            students[i].display();
            System.out.println();
        }
        
        // Calculate and display average SPI
        if (numStudents > 0) {
            for (int i = 0; i < numStudents; i++) {
                totalSPI = totalSPI + students[i].spi;
            }
            double averageSPI = totalSPI / numStudents;
            
            System.out.println("========================================");
            System.out.println("  Class Summary");
            System.out.println("========================================");
            System.out.println("Total Students: " + numStudents);
            System.out.println("Average SPI of Class: " + averageSPI);
            System.out.println("========================================");
        }
        
        // Close the Scanner
        scanner.close();
        
        System.out.println();
        System.out.println("Program Completed Successfully");
    }
}
