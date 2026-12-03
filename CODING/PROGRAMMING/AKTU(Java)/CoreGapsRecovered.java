/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT II, III, & IV (THE FINAL MERGE)
 * =======================================================================================================
 * TOPICS COVERED: Exception Hierarchy, throw vs throws, finally, Thread vs Runnable, Thread Lifecycle, 
 * Synchronization, Lambdas, Streams, Comparable vs Comparator, and Legacy Collections.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: EXCEPTION HANDLING ARCHITECTURE (UNIT II)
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
 * THEORY BLOCK 2: MULTITHREADING & CONCURRENCY (UNIT II)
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
 * THEORY BLOCK 3: JAVA 8 NEW FEATURES (UNIT III)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Lambda Expression]: An anonymous, shorthand function used to provide direct 
 * implementation for a Functional Interface. Syntax: `(parameters) -> { body }`.
 * * [EXAM 2-MARKER: Method Reference (`::`)]: A shorthand syntax for a Lambda Expression when the lambda 
 * does nothing but call an existing method. E.g., `System.out::println`.
 * * [EXAM 7-MARKER: The Stream API]: A Java 8 feature (`java.util.stream`) used to process collections 
 * of objects in a functional, declarative way. It does NOT store data; it simply processes it through 
 * a pipeline of operations (like `filter()` and `map()`).
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 4: SORTING IN COLLECTIONS (UNIT IV - GUARANTEED 10-MARKER)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Differentiate between Comparable and Comparator Interfaces]
 * Both are used to sort collections of custom objects, but they work differently:
 * * 1. Comparable (`java.lang`):
 * - Provides a SINGLE sorting sequence (e.g., sorting Students only by Roll Number).
 * - The class itself must implement `Comparable<T>` and override the `compareTo(T obj)` method.
 * - Modifies the original class code.
 * - Triggered by `Collections.sort(list);`.
 * * 2. Comparator (`java.util`):
 * - Provides MULTIPLE sorting sequences (e.g., sorting Students by Name, OR by Age).
 * - You create separate classes that implement `Comparator<T>` and override `compare(T obj1, T obj2)`.
 * - Does NOT modify the original class code.
 * - Triggered by `Collections.sort(list, new MyCustomComparator());`.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 5: SET VARIATIONS & LEGACY CLASSES (UNIT IV)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 7-MARKER: Differentiate HashSet and TreeSet]
 * - HashSet: Uses hashing. No guarantee of insertion order. Fastest for operations O(1).
 * - TreeSet: Internally uses a Red-Black Tree. Automatically sorts elements in ascending order. Slower O(log N).
 *
 * [EXAM 2-MARKER: Vector vs ArrayList]: Both are dynamic arrays. `Vector` is a legacy class from Java 1.0. 
 * `Vector` is synchronized (Thread-Safe) and therefore very slow. `ArrayList` is not synchronized and is fast.
 * * [EXAM 2-MARKER: Hashtable vs HashMap]: Both store Key-Value pairs. `Hashtable` is legacy, synchronized, 
 * and DOES NOT allow any null keys or values. `HashMap` is fast, not synchronized, and allows one null key.
 * * [EXAM 2-MARKER: Stack]: A legacy subclass of Vector. It implements the LIFO (Last In, First Out) 
 * data structure using methods like `push()`, `pop()`, and `peek()`.
 * * [EXAM 2-MARKER: Properties Class]: A subclass of Hashtable used to maintain lists of values in which 
 * both the key and the value are strictly Strings. Commonly used to read configuration files.
 */

import java.util.*;
import java.util.stream.*;

// ===============================================================================================
// EXAM CODE 1: CUSTOM EXCEPTIONS & THROW/THROWS
// ===============================================================================================
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) { super(message); }
}

class VotingSystem {
    static void verifyAge(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be 18 or above.");
    }
}

// ===============================================================================================
// EXAM CODE 2: MULTITHREADING & SYNCHRONIZATION
// ===============================================================================================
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

// ===============================================================================================
// EXAM CODE 3: COMPARABLE (Default Sorting inside the class)
// ===============================================================================================
class AKTUStudent implements Comparable<AKTUStudent> {
    int roll;
    String name;

    AKTUStudent(int roll, String name) { this.roll = roll; this.name = name; }

    @Override
    public int compareTo(AKTUStudent other) {
        return this.roll - other.roll; // Sorts by Roll Number
    }
    @Override
    public String toString() { return name + "(" + roll + ")"; }
}

// ===============================================================================================
// EXAM CODE 4: COMPARATOR (Custom Sorting outside the class)
// ===============================================================================================
class NameComparator implements Comparator<AKTUStudent> {
    @Override
    public int compare(AKTUStudent s1, AKTUStudent s2) {
        return s1.name.compareTo(s2.name); // Sorts alphabetically by Name
    }
}

// ===============================================================================================
// MAIN EXECUTION BLOCK
// ===============================================================================================
public class CoreGapsRecovered {
    public static void main(String[] args) {
        
        System.out.println("=== 1. EXECUTING EXCEPTIONS ===");
        try {
            VotingSystem.verifyAge(16);
        } catch (InvalidAgeException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed.");
        }

        System.out.println("\n=== 2. JAVA 8 STREAM API & LAMBDAS ===");
        List<Integer> marks = Arrays.asList(45, 82, 33, 95, 60);
        
        List<Integer> passedMarks = marks.stream()
                                         .filter(mark -> mark > 50) // Lambda Expression
                                         .map(mark -> mark + 5)
                                         .collect(Collectors.toList());
                                         
        System.out.print("Stream output: ");
        passedMarks.forEach(System.out::println); // Method Reference

        System.out.println("\n=== 3. EXECUTING SORTING (COMPARABLE VS COMPARATOR) ===");
        List<AKTUStudent> list = new ArrayList<>();
        list.add(new AKTUStudent(105, "Priyanshu"));
        list.add(new AKTUStudent(101, "Aditya"));
        list.add(new AKTUStudent(103, "Rohit"));

        // COMPARABLE EXECUTION
        Collections.sort(list);
        System.out.println("Sorted by Roll (Comparable): " + list);

        // COMPARATOR EXECUTION
        Collections.sort(list, new NameComparator());
        System.out.println("Sorted by Name (Comparator): " + list);
    }
}