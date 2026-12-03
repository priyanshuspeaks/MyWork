
/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT II & III CORE (THE MISSING FOUNDATIONS)
 * =======================================================================================================
 * TOPICS COVERED: Exception Hierarchy, throw vs throws, Thread vs Runnable, Thread Lifecycle, 
 * Synchronization, Lambda Expressions, Method References (::), and Stream API.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: EXCEPTION HANDLING ARCHITECTURE
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 7-MARKER: Draw the Exception Hierarchy]
 * [ Throwable ]
 * /           \
 * [ Error ]         [ Exception ]
 * (Out of RAM, JVM Crash)       |
 * /           \
 * [ RuntimeException ]   [ Checked Exceptions ]
 * (Unchecked: / by zero)   (Compile-Time: IOException)
 *
 * [EXAM 10-MARKER: Differentiate between `throw` and `throws`]
 * - `throw`: Used explicitly INSIDE a method body to literally hand an exception object to the JVM 
 * (e.g., `throw new ArithmeticException("Invalid");`). It causes an immediate exit from the try block.
 * - `throws`: Used in the METHOD SIGNATURE. It doesn't throw anything; it acts as a warning to the 
 * caller: "This method might cause an error, you must handle it." (e.g., `void read() throws IOException`).
 * * [EXAM 2-MARKER: The `finally` Block]: A block of code attached to a try-catch that is GUARANTEED 
 * to execute, regardless of whether an exception occurred or not. Primarily used to close resources.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: MULTITHREADING & CONCURRENCY
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Differentiate between extending `Thread` and implementing `Runnable`]
 * 1. Extending `Thread` Class: Easy to use, but because Java does not support multiple class inheritance, 
 * your class CANNOT extend any other class if it extends `Thread`.
 * 2. Implementing `Runnable` Interface: The industry standard. Since you are implementing an interface, 
 * your class is free to extend another parent class, preserving Object-Oriented flexibility.
 * * [EXAM 7-MARKER: The Thread Lifecycle (Draw this diagram)]
 * [ New ] -> (start) -> [ Runnable ] <---> (CPU scheduler) <---> [ Running ]
 * |                                        |
 * (sleep/wait)                             (run finishes)
 * |                                        |
 * v                                        v
 * [ Blocked / Waiting ]                      [ Dead ]
 * * [EXAM 2-MARKER: `synchronized` keyword]: Used to prevent Race Conditions. It places a "lock" on a 
 * method or block of code, ensuring that only ONE thread can execute it at a time.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: JAVA 8 NEW FEATURES
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Lambda Expression]: An anonymous, shorthand function used to provide direct 
 * implementation for a Functional Interface. Syntax: `(parameters) -> { body }`.
 * * [EXAM 2-MARKER: Method Reference (`::`)]: A shorthand syntax for a Lambda Expression when the lambda 
 * does nothing but call an existing method. E.g., `System.out::println`.
 * * [EXAM 7-MARKER: The Stream API]: A Java 8 feature (`java.util.stream`) used to process collections 
 * of objects in a functional, declarative way. It does NOT store data; it simply processes it through 
 * a pipeline of operations (like `filter()` and `map()`).
 */

import java.util.*;
import java.util.stream.*;

// EXAM CODE 1: CUSTOM EXCEPTIONS & THROW/THROWS
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) { super(message); }
}

class VotingSystem {
    static void verifyAge(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be 18 or above.");
    }
}

// EXAM CODE 2: MULTITHREADING & SYNCHRONIZATION
class BankAccount {
    int balance = 1000;
    public synchronized void withdraw(int amount) {
        if (balance >= amount) balance -= amount;
    }
}

class Customer implements Runnable {
    BankAccount account;
    Customer(BankAccount acc) { this.account = acc; }
    @Override
    public void run() { account.withdraw(600); }
}

public class Xend_Unit2and3Core {
    public static void main(String[] args) {
        // 1. JAVA 8 STREAM API & LAMBDAS EXECUTION
        List<Integer> marks = Arrays.asList(45, 82, 33, 95, 60);
        
        List<Integer> passedMarks = marks.stream()
                                         .filter(mark -> mark > 50) // Lambda Expression
                                         .map(mark -> mark + 5)
                                         .collect(Collectors.toList());
                                         
        passedMarks.forEach(System.out::println); // Method Reference
    }
}