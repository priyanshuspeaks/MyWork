/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: EXCEPTION DUCKING & ADVANCED MULTITHREADING (DEEP DIVE)
 * =======================================================================================================
 * TOPICS COVERED: 'throws' keyword (Exception Ducking), try-with-resources, Multitasking vs Multithreading,
 * Thread Creation (Thread vs Runnable), Thread Priorities, Sleep, Race Conditions, Synchronization, 
 * join(), and Thread Lifecycle States.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: EXCEPTION DUCKING USING `throws`
 * -------------------------------------------------------------------------------------------------------
 * [THEORY: The 'throws' Keyword & Responsibility]
 * - When a method contains a critical statement (e.g., `Class.forName("calc")` which may throw a 
 * `ClassNotFoundException` - a Checked Exception), the compiler forces you to handle it.
 * - You have two choices:
 * 1. Handle it yourself using `try-catch`.
 * 2. "Duck" the exception (pass the buck) using the `throws` keyword in the method signature.
 * - By declaring `throws Exception`, the method says, "I will not handle this; whoever calls me must handle it."
 * * * ASCII VISUALIZATION: EXCEPTION DUCKING (THE CALL STACK)
 * [JVM] --> calls --> [main()] --> calls --> [Method B()] --> calls --> [Method C()]
 * | (Critical Statement throws Exception)
 * | `throws Exception` <------- (Ducks to B)
 * | `throws Exception` <-- (Ducks to main)
 * | (MUST handle with try-catch!)
 * * * WARNING: Never `throws Exception` from `main()`. If main ducks it, the JVM handles it, resulting in 
 * abrupt execution termination and stack trace printing via the Default Exception Handler.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: RESOURCE MANAGEMENT (`finally` & try-with-resources)
 * -------------------------------------------------------------------------------------------------------
 * [THEORY: The `finally` Block]
 * - A `finally` block executes GUARANTEED, regardless of whether an exception occurred or not.
 * - Primary Use Case: Closing external resources (Network connections, Database links, File I/O like `BufferedReader`).
 * - If you open a resource, it is your absolute responsibility to close it, otherwise it causes memory/resource leaks.
 *
 * [THEORY: `try-with-resources` (Java 7+)]
 * - Replaces the bulky `finally` block for closing resources.
 * - Any resource declared inside `try( ... )` will automatically be closed the moment the `try` block finishes.
 * - Rule: The resource class MUST implement the `AutoCloseable` or `Closeable` interface.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: FIRST PRINCIPLES OF MULTITHREADING
 * -------------------------------------------------------------------------------------------------------
 * [THEORY: Software, OS, and CPU Threads]
 * - OS handles Multitasking (running multiple applications simultaneously) via Time-Sharing.
 * - Inside a single Task (Process), we can have multiple Threads (the smallest unit of execution).
 * - Why? To execute logic in parallel (e.g., executing typing events while running an active spell-checker).
 * * * [THEORY: Creating Threads (Thread vs Runnable)]
 * - Approach 1: `extends Thread`. Override the `run()` method. Call `start()`.
 * * Limitation: Java doesn't support multiple inheritance. If you extend `Thread`, you cannot extend any other class.
 * - Approach 2: `implements Runnable`. `Runnable` is a Functional Interface with one method: `run()`.
 * * You create a `Runnable` object, pass it to a `Thread` constructor, and call `start()`.
 * * Since it's a Functional Interface, we can powerfully optimize it using Lambda Expressions `() -> { ... }`.
 *
 * [THEORY: The `start()` vs `run()` Mechanic]
 * - When you call `start()`, you are registering the thread with the OS/JVM Thread Scheduler. The Scheduler 
 * determines when to assign CPU time. Once assigned, the Scheduler internally calls your `run()` method.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 4: THREAD CONTROL, RACE CONDITIONS & SYNCHRONIZATION
 * -------------------------------------------------------------------------------------------------------
 * [THEORY: Thread Priority & Sleep]
 * - `Thread.sleep(ms)`: Forces the current thread to pause execution for 'ms' milliseconds. It throws `InterruptedException`.
 * - Priorities: MIN_PRIORITY(1), NORM_PRIORITY(5), MAX_PRIORITY(10). 
 * * Priority is just a *suggestion* to the Scheduler. The Scheduler's algorithm dictates actual execution.
 *
 * [THEORY: The Race Condition (Mutation + Threads)]
 * - A Race Condition occurs when multiple threads attempt to read and mutate (change) a shared variable simultaneously.
 * - `count++` is not an atomic operation. It is 3 steps at the CPU level: 1. Fetch, 2. Add, 3. Assign.
 * - If Thread 1 and Thread 2 fetch `count=0` simultaneously, both calculate `1` and assign `1`. Two increments happened, 
 * but the value only increased by 1!
 * - Solution: The `synchronized` keyword. It locks the method (via the object's intrinsic monitor lock) so only ONE 
 * thread can execute it at a time.
 * - `join()`: Used by the main thread to wait for other threads to finish execution before continuing.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 5: THREAD LIFECYCLE (STATES)
 * -------------------------------------------------------------------------------------------------------
 * ASCII VISUALIZATION: THREAD STATES
 * * [ NEW ] ----( start() )----> [ RUNNABLE ] <----( Scheduler assigns CPU )----> [ RUNNING ]
 * ^                               |                                               |
 * | ( notify() / sleep ends )     |                                               | ( sleep() / wait() )
 * |                               V                                               V
 * --------- [ WAITING / BLOCKED ] <------------------------------------------------
 * |
 * | ( run() completes or stop() )
 * V
 * [ DEAD ]
 * * - NEW: Thread object created, `start()` not yet called.
 * - RUNNABLE: Waiting for CPU time from the Scheduler.
 * - RUNNING: Actively executing on the CPU.
 * - WAITING/BLOCKED: Paused via `sleep()` or `wait()`.
 * - DEAD: Execution finished.
 */

import java.io.BufferedReader;
import java.io.InputStreamReader;

// ===============================================================================================
// EXECUTABLE MASTER SNIPPET CODE
// ===============================================================================================

// -------------------------------------------------------------------------
// COMPONENT 1: THE RACE CONDITION & SYNCHRONIZATION
// -------------------------------------------------------------------------
class Counter {
    int count = 0; // Shared Resource in Heap Memory

    // 'synchronized' prevents the Race Condition by ensuring thread-safety.
    // If T1 is inside this method holding the lock, T2 must wait outside in the BLOCKED state.
    public synchronized void increment() {
        count++; 
    }
}

// -------------------------------------------------------------------------
// COMPONENT 2: EXCEPTION DUCKING
// -------------------------------------------------------------------------
class ExceptionDuck {
    // This method ducks the exception to its caller using 'throws'
    public void loadClass() throws ClassNotFoundException {
        // Critical statement that throws a checked exception
        System.out.println("Attempting to load a missing class...");
        Class.forName("calc"); 
    }
}

public class ThreadAndExceptionMaster {

    public static void main(String[] args) {
        
        System.out.println("=== 1. EXCEPTION DUCKING & TRY-WITH-RESOURCES ===");
        
        // 1A: Handling Ducked Exceptions
        ExceptionDuck duck = new ExceptionDuck();
        try {
            // main() is the caller, so it MUST handle the exception ducked by loadClass()
            duck.loadClass();
        } catch (ClassNotFoundException e) {
            System.out.println("Caught the ducked exception: Class not found! Stack Unwinding stopped here.");
        }

        // 1B: Try-with-resources (Auto-closes BufferedReader)
        // No need for a bulky 'finally { br.close(); }' block
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            // Because BufferedReader implements AutoCloseable, it will silently close at the end of this block.
            System.out.println("BufferedReader initialized safely via try-with-resources.");
            // (Simulated read skipped for automated execution)
        } catch (Exception e) {
            System.out.println("IO Exception handled.");
        }


        System.out.println("\n=== 2. THREAD CREATION, PRIORITIES & LAMBDAS ===");

        // Using Runnable functional interface with Lambda Expressions
        Runnable task1 = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Hi (Task 1)");
                try { Thread.sleep(10); } catch (InterruptedException e) {} // Pausing thread
            }
        };

        Runnable task2 = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Hello (Task 2)");
                try { Thread.sleep(10); } catch (InterruptedException e) {}
            }
        };

        // Passing Runnable implementations to Thread constructors
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);

        // Setting Priorities (Advisory to JVM Scheduler)
        t1.setPriority(Thread.MIN_PRIORITY); // Value: 1
        t2.setPriority(Thread.MAX_PRIORITY); // Value: 10

        // Moves threads from NEW -> RUNNABLE state
        t1.start(); 
        t2.start();

        // Join: Main thread pauses and waits for t1 and t2 to finish their lifecycles (DEAD state)
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {}


        System.out.println("\n=== 3. RACE CONDITIONS & SYNCHRONIZATION ===");

        Counter c = new Counter();

        Runnable incTask = () -> {
            for(int i = 1; i <= 1000; i++) {
                c.increment(); // Mutating shared data
            }
        };

        Thread t3 = new Thread(incTask);
        Thread t4 = new Thread(incTask);

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {}

        // Because increment() is synchronized, the final count will exactly be 2000.
        // Without synchronized, thread interleaving would randomly drop values (e.g., 1746).
        System.out.println("Final Count (Strictly Thread-Safe): " + c.count);
    }
}