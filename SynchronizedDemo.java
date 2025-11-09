/**
 * Synchronized Keyword Demonstration
 * 
 * This program demonstrates:
 * - Synchronized methods for thread safety
 * - Synchronized blocks for critical sections
 * - Race conditions without synchronization
 * - Proper synchronization preventing race conditions
 * - Multiple threads accessing shared resources
 * 
 * Author: Java Practice
 * Date: November 2025
 */

/**
 * BankAccount class demonstrating synchronized methods
 * Prevents race conditions during deposit and withdrawal
 */
class BankAccount {
    private double balance;
    private String accountNumber;
    
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    
    /**
     * Synchronized method - only one thread can execute at a time
     * Deposits money into account
     */
    public synchronized void deposit(double amount) {
        System.out.println("[Deposit] " + Thread.currentThread().getName() + 
                         " attempting to deposit: Rs " + amount);
        
        double temp = balance;
        try {
            Thread.sleep(100);  // Simulate processing time
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        temp += amount;
        balance = temp;
        
        System.out.println("[Deposit] " + Thread.currentThread().getName() + 
                         " deposited Rs " + amount + ", Balance: Rs " + balance);
    }
    
    /**
     * Synchronized method - only one thread can execute at a time
     * Withdraws money from account
     */
    public synchronized void withdraw(double amount) {
        System.out.println("[Withdraw] " + Thread.currentThread().getName() + 
                          " attempting to withdraw: Rs " + amount);
        
        if (balance >= amount) {
            double temp = balance;
            try {
                Thread.sleep(100);  // Simulate processing time
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            temp -= amount;
            balance = temp;
            
            System.out.println("[Withdraw] " + Thread.currentThread().getName() + 
                             " withdrew Rs " + amount + ", Balance: Rs " + balance);
        } else {
            System.out.println("[Withdraw] " + Thread.currentThread().getName() + 
                             " FAILED: Insufficient balance. Balance: Rs " + balance);
        }
    }
    
    /**
     * Synchronized method to check balance
     */
    public synchronized double getBalance() {
        return balance;
    }
}

/**
 * Counter without synchronization - demonstrates race condition
 */
class UnsynchronizedCounter {
    private int count = 0;
    
    public void increment() {
        count++;
    }
    
    public int getCount() {
        return count;
    }
}

/**
 * Counter with synchronized method
 */
class SynchronizedMethodCounter {
    private int count = 0;
    
    public synchronized void increment() {
        count++;
    }
    
    public synchronized int getCount() {
        return count;
    }
}

/**
 * Counter with synchronized block
 */
class SynchronizedBlockCounter {
    private int count = 0;
    private Object lock = new Object();
    
    public void increment() {
        synchronized (lock) {
            count++;
        }
    }
    
    public int getCount() {
        synchronized (lock) {
            return count;
        }
    }
}

/**
 * Shared resource class using synchronized block
 */
class SharedResource {
    private int resourceValue = 0;
    private Object lock = new Object();
    
    /**
     * Method using synchronized block
     * Only the critical section is synchronized
     */
    public void updateResource(int newValue) {
        System.out.println("[Update] " + Thread.currentThread().getName() + 
                         " reading value");
        
        // Non-critical section - not synchronized
        int temp = newValue * 2;
        
        // Critical section - synchronized
        synchronized (lock) {
            System.out.println("[Update] " + Thread.currentThread().getName() + 
                             " entering critical section");
            
            resourceValue = temp;
            
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            System.out.println("[Update] " + Thread.currentThread().getName() + 
                             " set resource value: " + resourceValue);
        }
    }
    
    public synchronized int getResourceValue() {
        return resourceValue;
    }
}

/**
 * Producer for synchronized demonstration
 */
class SyncProducer implements Runnable {
    private BankAccount account;
    private int iterations;
    
    public SyncProducer(BankAccount account, int iterations) {
        this.account = account;
        this.iterations = iterations;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < iterations; i++) {
            account.deposit(1000);
        }
    }
}

/**
 * Consumer for synchronized demonstration
 */
class SyncConsumer implements Runnable {
    private BankAccount account;
    private int iterations;
    
    public SyncConsumer(BankAccount account, int iterations) {
        this.account = account;
        this.iterations = iterations;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < iterations; i++) {
            account.withdraw(500);
        }
    }
}

/**
 * Counter tester thread
 */
class CounterTester implements Runnable {
    private UnsynchronizedCounter unsyncCounter;
    private SynchronizedMethodCounter syncMethodCounter;
    private SynchronizedBlockCounter syncBlockCounter;
    private int iterations;
    
    public CounterTester(UnsynchronizedCounter unsyncCounter,
                        SynchronizedMethodCounter syncMethodCounter,
                        SynchronizedBlockCounter syncBlockCounter,
                        int iterations) {
        this.unsyncCounter = unsyncCounter;
        this.syncMethodCounter = syncMethodCounter;
        this.syncBlockCounter = syncBlockCounter;
        this.iterations = iterations;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < iterations; i++) {
            unsyncCounter.increment();
            syncMethodCounter.increment();
            syncBlockCounter.increment();
        }
    }
}

/**
 * Main class to demonstrate synchronized keyword
 */
public class SynchronizedDemo {
    
    public static void main(String[] args) {
        
        // Example 1: Race Condition with Unsynchronized Counter
        System.out.println("--- Example 1: Race Condition (No Synchronization) ---\n");
        
        UnsynchronizedCounter unsyncCounter = new UnsynchronizedCounter();
        SynchronizedMethodCounter syncMethodCounter = new SynchronizedMethodCounter();
        SynchronizedBlockCounter syncBlockCounter = new SynchronizedBlockCounter();
        
        Thread[] threads = new Thread[5];
        int iterations = 10000;
        
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(new CounterTester(unsyncCounter, syncMethodCounter, 
                                                      syncBlockCounter, iterations));
            threads[i].start();
        }
        
        for (int i = 0; i < threads.length; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("Expected count: " + (5 * iterations));
        System.out.println("Unsynchronized Counter: " + unsyncCounter.getCount());
        System.out.println("Synchronized Method Counter: " + syncMethodCounter.getCount());
        System.out.println("Synchronized Block Counter: " + syncBlockCounter.getCount());
        System.out.println("\nObservation: Unsynchronized counter shows race condition!");
        System.out.println("Synchronized counters show correct count.\n");
        
        // Example 2: Bank Account with Synchronized Methods
        System.out.println("--- Example 2: Bank Account (Synchronized Methods) ---\n");
        
        BankAccount account = new BankAccount("ACC001", 10000);
        System.out.println("Initial Balance: Rs " + account.getBalance() + "\n");
        
        Thread producer = new Thread(new SyncProducer(account, 3));
        Thread consumer = new Thread(new SyncConsumer(account, 3));
        
        producer.setName("Depositor");
        consumer.setName("Withdrawer");
        
        producer.start();
        consumer.start();
        
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nFinal Balance: Rs " + account.getBalance() + "\n");
        
        // Example 3: Synchronized Blocks
        System.out.println("--- Example 3: Synchronized Block ---\n");
        
        SharedResource resource = new SharedResource();
        
        Thread updater1 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                resource.updateResource(i + 1);
            }
        });
        updater1.setName("Updater-1");
        
        Thread updater2 = new Thread(() -> {
            for (int i = 0; i < 3; i++) {
                resource.updateResource(i + 10);
            }
        });
        updater2.setName("Updater-2");
        
        updater1.start();
        updater2.start();
        
        try {
            updater1.join();
            updater2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nFinal Resource Value: " + resource.getResourceValue() + "\n");
        

    }
}
