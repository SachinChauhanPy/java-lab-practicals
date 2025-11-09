/**
 * Multithreading Application - Runnable Interface Implementation
 * 
 * This program demonstrates:
 * - Creating threads by implementing Runnable interface
 * - Running multiple threads concurrently
 * - Using Thread.sleep() for timing
 * - Thread execution and synchronization
 * - Daemon threads vs non-daemon threads
 * 
 * Author: Java Practice
 * Date: November 2025
 */

/**
 * MorningThread - Displays "Good Morning" every 1000 milliseconds
 * Implements Runnable interface to be executed in a thread
 */
class MorningThread implements Runnable {
    private int count;
    private long sleepTime;
    
    /**
     * Constructor
     * @param count Number of times to display the message
     * @param sleepTime Time interval in milliseconds between displays
     */
    public MorningThread(int count, long sleepTime) {
        this.count = count;
        this.sleepTime = sleepTime;
    }
    
    /**
     * run() method - executed when thread starts
     * Displays "Good Morning" at specified intervals
     */
    @Override
    public void run() {
        for (int i = 1; i <= count; i++) {
            System.out.println("[Morning Thread] Good Morning - " + i);
            
            try {
                // Sleep for specified milliseconds
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                System.out.println("[Morning Thread] Interrupted: " + e.getMessage());
                break;
            }
        }
        System.out.println("[Morning Thread] Completed");
    }
}

/**
 * AfternoonThread - Displays "Good Afternoon" every 3000 milliseconds
 * Implements Runnable interface to be executed in a thread
 */
class AfternoonThread implements Runnable {
    private int count;
    private long sleepTime;
    
    /**
     * Constructor
     * @param count Number of times to display the message
     * @param sleepTime Time interval in milliseconds between displays
     */
    public AfternoonThread(int count, long sleepTime) {
        this.count = count;
        this.sleepTime = sleepTime;
    }
    
    /**
     * run() method - executed when thread starts
     * Displays "Good Afternoon" at specified intervals
     */
    @Override
    public void run() {
        for (int i = 1; i <= count; i++) {
            System.out.println("[Afternoon Thread] Good Afternoon - " + i);
            
            try {
                // Sleep for specified milliseconds
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                System.out.println("[Afternoon Thread] Interrupted: " + e.getMessage());
                break;
            }
        }
        System.out.println("[Afternoon Thread] Completed");
    }
}

/**
 * Main class to execute multithreading application
 */
public class MultiThreadingDemo {
    
    /**
     * Main method - Entry point
     * Creates and starts two threads
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("Multithreading Demo - Runnable Interface");
        System.out.println("=================================================\n");
        
        System.out.println("Starting two concurrent threads:");
        System.out.println("  Thread 1: Displays 'Good Morning' every 1000ms");
        System.out.println("  Thread 2: Displays 'Good Afternoon' every 3000ms");
        System.out.println("\nExecution in progress:\n");
        
        // Create instances of Runnable implementations
        Runnable morningTask = new MorningThread(5, 1000);
        Runnable afternoonTask = new AfternoonThread(5, 3000);
        
        // Create threads from Runnable instances
        Thread morningThread = new Thread(morningTask);
        Thread afternoonThread = new Thread(afternoonTask);
        
        // Set thread names for better identification
        morningThread.setName("MorningThread");
        afternoonThread.setName("AfternoonThread");
        
        // Start both threads
        morningThread.start();
        afternoonThread.start();
        
        // Wait for both threads to complete
        try {
            morningThread.join();
            afternoonThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted: " + e.getMessage());
        }
        
        System.out.println("\n=================================================");
        System.out.println("Both threads have completed execution");
        System.out.println("=================================================");
    }
}
