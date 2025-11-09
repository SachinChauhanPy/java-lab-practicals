/**
 * PrimeNumberGenerator.java
 * 
 * Purpose: This program generates and displays the first n prime numbers
 * 
 * A prime number is a natural number greater than 1 that has no positive divisors other than 1 and itself.
 * 
 * Algorithm:
 * - For each number starting from 2, check if it is prime
 * - A number is prime if it is not divisible by any number from 2 to itself minus 1
 * - Continue until we have found n prime numbers and store them in an array
 * 
 * Example Output:
 * First 10 prime numbers: 2 3 5 7 11 13 17 19 23 29
 */

import java.util.Scanner;

public class PrimeNumberGenerator {

    /**
     * Method to check if a number is prime
     * 
     * @param num - the number to check
     * @return true if the number is prime, false otherwise
     */
    public static boolean isPrime(int num) {
        // Numbers less than or equal to 1 are not prime
        if (num <= 1) {
            return false;
        }
        
        // 2 is prime
        if (num == 2) {
            return true;
        }
        
        // Even numbers (except 2) are not prime
        if (num % 2 == 0) {
            return false;
        }
        
        // Check if any number from 3 to num-1 divides num
        for (int i = 3; i < num; i = i + 2) {
            if (num % i == 0) {
                return false; // Found a divisor, so num is not prime
            }
        }
        
        // If no divisors found, num is prime
        return true;
    }

    /**
     * Main method - Entry point of the program
     * Prompts user for input and displays the first n prime numbers
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  First N Prime Numbers Generator");
        System.out.println("========================================");
        System.out.println();
        
        // Create a Scanner object for reading user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user to enter the count of prime numbers
        System.out.print("Enter the number of prime numbers to generate: ");
        int n = scanner.nextInt();
        
        System.out.println();
        
        // Validate input
        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            scanner.close();
            return;
        }
        
        // Create an array to store the first n prime numbers
        int[] primes = new int[n];
        
        // Counter to track how many primes we have found
        int count = 0;
        
        // Start checking numbers from 2
        int candidate = 2;
        
        // Loop until we find n prime numbers
        while (count < n) {
            // Check if candidate is prime
            if (isPrime(candidate)) {
                // Store the prime in the array
                primes[count] = candidate;
                count = count + 1;
            }
            
            // Move to next number
            candidate = candidate + 1;
        }
        
        // Display the results
        System.out.println("First " + n + " prime numbers:");
        System.out.print("[ ");
        for (int i = 0; i < n; i++) {
            System.out.print(primes[i]);
            if (i < n - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
        System.out.println();
        System.out.println("Total count: " + n);
        
        // Close the Scanner
        scanner.close();
        
        System.out.println("\n========================================");
        System.out.println("  Program Completed Successfully");
        System.out.println("========================================");
    }
}
