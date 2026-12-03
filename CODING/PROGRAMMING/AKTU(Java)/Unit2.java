/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT II FINAL REALIGNMENT (EXCEPTIONS & THREADING GAPS)
 * =======================================================================================================
 * TOPICS COVERED: JVM Default Exception Handler, Exception Control Flow (Stack Unwinding), 
 * Thread Priorities (1-10), and Inter-Thread Communication (wait, notify, notifyAll).
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: DEEP EXCEPTION MECHANICS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 7-MARKER: Explain the JVM Reaction to Exceptions (Default Exception Handler)]
 * If an exception is thrown and the programmer has NOT written a `try-catch` block to handle it, 
 * the JVM takes over. The JVM's "Default Exception Handler" performs three strict actions:
 * 1. It prints the Name of the Exception (e.g., `java.lang.ArithmeticException`).
 * 2. It prints the Description (e.g., `/ by zero`).
 * 3. It prints the Stack Trace (the exact line numbers and method calls that led to the crash).
 * -> Result: The JVM abruptly terminates the specific Thread where the exception occurred.
 * * [EXAM 2-MARKER: Control Flow in Exceptions (Stack Unwinding)]:
 * When an exception occurs in a method, Java looks for a `catch` block. If not found, it abruptly 
 * exits the method and passes the exception down to the caller method. If the caller doesn't have a 
 * `catch`, it passes it down again. This process of popping methods off the Call Stack until a `catch` 
 * is found (or the JVM crashes) is called "Stack Unwinding".
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: ADVANCED MULTITHREADING
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Thread Priorities]: 
 * The JVM uses a Thread Scheduler to decide which thread runs. You can influence this by assigning 
 * a priority from 1 to 10. (Higher number = higher priority).
 * Java provides 3 constants in the `Thread` class:
 * - `Thread.MIN_PRIORITY` (1)
 * - `Thread.NORM_PRIORITY` (5) - The default for all new threads.
 * - `Thread.MAX_PRIORITY` (10)
 * * [EXAM 10-MARKER: Explain Inter-Thread Communication]
 * Synchronization prevents threads from interfering, but Inter-Thread Communication allows them to 
 * actively signal each other. It is achieved using three methods: `wait()`, `notify()`, and `notifyAll()`.
 * * THE INTERVIEW TRAP: These methods belong to the `java.lang.Object` class, NOT the `Thread` class! 
 * Why? Because locks (monitors) are held on Objects, not Threads.
 * - `wait()`: Tells the current thread to release the lock and go to sleep until another thread calls notify.
 * - `notify()`: Wakes up ONE single thread that is waiting on this object's lock.
 * - `notifyAll()`: Wakes up ALL threads waiting on this object's lock.
 */

// ===============================================================================================
// EXAM CODE 1: THREAD PRIORITIES
// ===============================================================================================
class PriorityWorker extends Thread {
    public void run() {
        System.out.println(Thread.currentThread().getName() + " Priority: " + Thread.currentThread().getPriority());
    }
}

// ===============================================================================================
// EXAM CODE 2: INTER-THREAD COMMUNICATION (The Producer-Consumer Concept)
// ===============================================================================================
// This is the exact code evaluators look for when asking about wait() and notify()
class FactoryBuffer {
    int item;
    boolean hasItem = false;

    // Producer calls this
    public synchronized void produce(int item) {
        while (hasItem) {
            try { wait(); } catch (InterruptedException e) {} // Buffer full, Producer waits
        }
        this.item = item;
        hasItem = true;
        System.out.println("Produced: " + item);
        notify(); // Signals the Consumer that an item is ready
    }

    // Consumer calls this
    public synchronized void consume() {
        while (!hasItem) {
            try { wait(); } catch (InterruptedException e) {} // Buffer empty, Consumer waits
        }
        System.out.println("Consumed: " + item);
        hasItem = false;
        notify(); // Signals the Producer that there is free space
    }
}

public class Unit2 {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING THREAD PRIORITIES ===");
        
        PriorityWorker t1 = new PriorityWorker();
        PriorityWorker t2 = new PriorityWorker();
        t1.setName("Low-Priority-Thread");
        t2.setName("High-Priority-Thread");

        t1.setPriority(Thread.MIN_PRIORITY); // Set to 1
        t2.setPriority(Thread.MAX_PRIORITY); // Set to 10

        t1.start();
        t2.start();

        System.out.println("\n=== EXECUTING INTER-THREAD COMMUNICATION ===");
        
        FactoryBuffer buffer = new FactoryBuffer();

        // Producer Thread (Anonymous implementation)
        new Thread(() -> {
            for (int i = 1; i <= 3; i++) buffer.produce(i);
        }).start();

        // Consumer Thread (Anonymous implementation)
        new Thread(() -> {
            for (int i = 1; i <= 3; i++) buffer.consume();
        }).start();
    }
}