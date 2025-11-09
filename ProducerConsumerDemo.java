/**
 * Producer-Consumer Problem Demonstration
 * 
 * This program demonstrates:
 * - Producer thread that produces items
 * - Consumer thread that consumes items
 * - Shared buffer between producer and consumer
 * - Synchronization using synchronized methods
 * - wait() and notify() for thread coordination
 * - Preventing buffer overflow and underflow
 * 
 * Author: Java Practice
 * Date: November 2025
 */

/**
 * Buffer class - Shared resource between Producer and Consumer
 * Uses synchronized methods to ensure thread safety
 */
class Buffer {
    private int item;
    private boolean empty = true;
    
    /**
     * Producer puts an item in the buffer
     * If buffer is full (not empty), wait for consumer to consume
     * @param value Item to be produced
     */
    public synchronized void put(int value) {
        // Wait if buffer is not empty
        while (!empty) {
            try {
                System.out.println("[Producer] Buffer full! Waiting for consumer...");
                wait();  // Release lock and wait
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        // Buffer is empty, put the item
        item = value;
        empty = false;
        System.out.println("[Producer] Produced: " + value + " | Buffer: [" + item + "]");
        
        // Notify waiting consumer
        notify();
    }
    
    /**
     * Consumer takes an item from the buffer
     * If buffer is empty, wait for producer to produce
     * @return Item consumed
     */
    public synchronized int get() {
        // Wait if buffer is empty
        while (empty) {
            try {
                System.out.println("[Consumer] Buffer empty! Waiting for producer...");
                wait();  // Release lock and wait
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        // Buffer has item, consume it
        int value = item;
        empty = true;
        System.out.println("[Consumer] Consumed: " + value + " | Buffer: [EMPTY]");
        
        // Notify waiting producer
        notify();
        
        return value;
    }
}

/**
 * Producer - Produces items and puts them in buffer
 * Implements Runnable to run as a thread
 */
class Producer implements Runnable {
    private Buffer buffer;
    private int itemCount;
    private long sleepTime;
    
    /**
     * Constructor
     * @param buffer Shared buffer
     * @param itemCount Number of items to produce
     * @param sleepTime Delay between productions in milliseconds
     */
    public Producer(Buffer buffer, int itemCount, long sleepTime) {
        this.buffer = buffer;
        this.itemCount = itemCount;
        this.sleepTime = sleepTime;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= itemCount; i++) {
            int item = i * 100;  // Produce items: 100, 200, 300, etc.
            
            buffer.put(item);
            
            try {
                // Sleep to simulate production time
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("[Producer] Production complete. Total items produced: " + itemCount);
    }
}

/**
 * Consumer - Consumes items from buffer
 * Implements Runnable to run as a thread
 */
class Consumer implements Runnable {
    private Buffer buffer;
    private int itemCount;
    private long sleepTime;
    
    /**
     * Constructor
     * @param buffer Shared buffer
     * @param itemCount Number of items to consume
     * @param sleepTime Delay between consumptions in milliseconds
     */
    public Consumer(Buffer buffer, int itemCount, long sleepTime) {
        this.buffer = buffer;
        this.itemCount = itemCount;
        this.sleepTime = sleepTime;
    }
    
    @Override
    public void run() {
        int consumedCount = 0;
        for (int i = 0; i < itemCount; i++) {
            int item = buffer.get();
            consumedCount++;
            
            try {
                // Sleep to simulate consumption time
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("[Consumer] Consumption complete. Total items consumed: " + consumedCount);
    }
}

/**
 * Main class to demonstrate Producer-Consumer Problem
 */
public class ProducerConsumerDemo {
    
    /**
     * Main method - Entry point
     * Demonstrates 3 scenarios of producer-consumer coordination
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("Producer-Consumer Problem Demonstration");
        System.out.println("=================================================\n");
        
        // Scenario 1: Producer faster than Consumer
        System.out.println("--- Scenario 1: Producer Faster than Consumer ---");
        System.out.println("Producer: 5 items, 500ms delay");
        System.out.println("Consumer: 5 items, 1500ms delay\n");
        
        Buffer buffer1 = new Buffer();
        Producer producer1 = new Producer(buffer1, 5, 500);
        Consumer consumer1 = new Consumer(buffer1, 5, 1500);
        
        Thread producerThread1 = new Thread(producer1);
        Thread consumerThread1 = new Thread(consumer1);
        
        producerThread1.start();
        consumerThread1.start();
        
        try {
            producerThread1.join();
            consumerThread1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nScenario 1 Complete\n");
        
        // Scenario 2: Consumer faster than Producer
        System.out.println("--- Scenario 2: Consumer Faster than Producer ---");
        System.out.println("Producer: 5 items, 2000ms delay");
        System.out.println("Consumer: 5 items, 800ms delay\n");
        
        Buffer buffer2 = new Buffer();
        Producer producer2 = new Producer(buffer2, 5, 2000);
        Consumer consumer2 = new Consumer(buffer2, 5, 800);
        
        Thread producerThread2 = new Thread(producer2);
        Thread consumerThread2 = new Thread(consumer2);
        
        producerThread2.start();
        consumerThread2.start();
        
        try {
            producerThread2.join();
            consumerThread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nScenario 2 Complete\n");
        
        // Scenario 3: Balanced Producer and Consumer
        System.out.println("--- Scenario 3: Balanced Producer and Consumer ---");
        System.out.println("Producer: 5 items, 1000ms delay");
        System.out.println("Consumer: 5 items, 1200ms delay\n");
        
        Buffer buffer3 = new Buffer();
        Producer producer3 = new Producer(buffer3, 5, 1000);
        Consumer consumer3 = new Consumer(buffer3, 5, 1200);
        
        Thread producerThread3 = new Thread(producer3);
        Thread consumerThread3 = new Thread(consumer3);
        
        producerThread3.start();
        consumerThread3.start();
        
        try {
            producerThread3.join();
            consumerThread3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nScenario 3 Complete\n");
        
        System.out.println("=================================================");
        System.out.println("All scenarios completed successfully");
        System.out.println("=================================================");
    }
}
