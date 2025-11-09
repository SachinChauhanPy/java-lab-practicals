/**
 * Deadlock Demonstration Program
 */

class Resource {
    private String name;
    
    public Resource(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}

/**
 * Thread 1: Locks Resource A first, then tries to lock Resource B
 */
class Thread1 implements Runnable {
    private Resource resourceA;
    private Resource resourceB;
    
    public Thread1(Resource resourceA, Resource resourceB) {
        this.resourceA = resourceA;
        this.resourceB = resourceB;
    }
    
    @Override
    public void run() {
        try {
            System.out.println("[Thread-1] Attempting to lock " + resourceA.getName());
            synchronized (resourceA) {
                System.out.println("[Thread-1] Locked " + resourceA.getName());
                
                Thread.sleep(100);
                
                System.out.println("[Thread-1] Waiting for " + resourceB.getName());
                synchronized (resourceB) {
                    System.out.println("[Thread-1] Locked " + resourceB.getName());
                    System.out.println("[Thread-1] Completed");
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

/**
 * Thread 2: Locks Resource B first, then tries to lock Resource A
 * This creates opposite locking order - causing DEADLOCK
 */
class Thread2 implements Runnable {
    private Resource resourceA;
    private Resource resourceB;
    
    public Thread2(Resource resourceA, Resource resourceB) {
        this.resourceA = resourceA;
        this.resourceB = resourceB;
    }
    
    @Override
    public void run() {
        try {
            System.out.println("[Thread-2] Attempting to lock " + resourceB.getName());
            synchronized (resourceB) {
                System.out.println("[Thread-2] Locked " + resourceB.getName());
                
                Thread.sleep(100);
                
                System.out.println("[Thread-2] Waiting for " + resourceA.getName());
                synchronized (resourceA) {
                    System.out.println("[Thread-2] Locked " + resourceA.getName());
                    System.out.println("[Thread-2] Completed");
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

/**
 * Deadlock Prevention - Ordered Resource Acquisition
 * Both threads acquire resources in the same order
 */
class SafeProducer implements Runnable {
    private Resource resource1;
    private Resource resource2;
    private String threadName;
    
    public SafeProducer(Resource resource1, Resource resource2, String threadName) {
        this.resource1 = resource1;
        this.resource2 = resource2;
        this.threadName = threadName;
    }
    
    @Override
    public void run() {
        try {
            System.out.println("[" + threadName + "] Attempting to lock " + resource1.getName());
            synchronized (resource1) {
                System.out.println("[" + threadName + "] Locked " + resource1.getName());
                
                Thread.sleep(100);
                
                System.out.println("[" + threadName + "] Waiting for " + resource2.getName());
                synchronized (resource2) {
                    System.out.println("[" + threadName + "] Locked " + resource2.getName());
                    System.out.println("[" + threadName + "] Completed");
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class DeadlockDemo {
    public static void main(String[] args) {
        Resource resourceA = new Resource("Resource-A");
        Resource resourceB = new Resource("Resource-B");
        
        Thread t1 = new Thread(new Thread1(resourceA, resourceB));
        Thread t2 = new Thread(new Thread2(resourceA, resourceB));
        
        t1.start();
        t2.start();
        
        try {
            t1.join(3000);
            t2.join(3000);
            
            if (t1.isAlive() || t2.isAlive()) {
                System.out.println("\n*** DEADLOCK DETECTED ***");
                System.out.println("Thread-1 holds Resource-A and waits for Resource-B");
                System.out.println("Thread-2 holds Resource-B and waits for Resource-A");
                System.out.println("Circular dependency - neither thread can proceed");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
