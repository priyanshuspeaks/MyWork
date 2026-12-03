/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT II - BATCH 8 (100% BULLETPROOF EDITION)
 * =======================================================================================================
 * TOPICS COVERED: java.lang.Object Class (equals, hashCode, clone), Enums (Internal Architecture & 
 * Type Safety), Modern Interfaces (Java 8 Default/Static methods, Marker vs Functional Interfaces).
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: THE `java.lang.Object` CLASS (THE ROOT)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Object Class]: The `Object` class is the ultimate parent class of all classes in Java. 
 * By default, every class automatically inherits from `Object`, granting it built-in methods like 
 * `toString()`, `equals()`, `hashCode()`, and `clone()`.
 *
 * [EXAM 10-MARKER: Differentiate between `==` and `.equals()`]
 * - `==` Operator: Compares the memory addresses (Reference Pointers) in the Stack. It asks, "Are these 
 *   two variables pointing to the exact same physical object in the Heap?"
 * - `.equals()` Method: A method from the `Object` class meant to be overridden. It compares the 
 *   ACTUAL DATA (state) inside the objects. It asks, "Do these two distinct Heap objects hold the same values?"
 * 
 * [EXAM 2-MARKER: The hashCode() Golden Rule]: If two objects are equal according to the `.equals()` 
 * method, they MUST return the exact same integer value when `.hashCode()` is called. This is critical 
 * for data structures like HashMap to function correctly.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: ENUMS (ARCHITECTURE & TYPE SAFETY)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Enum]: A special Java type used to define a collection of constants. It guarantees 
 * 100% Type Safety by restricting variables to a pre-defined list of values, eliminating the bugs 
 * caused by using raw integers or Strings.
 *
 * [EXAM 10-MARKER: Internal Architecture of an Enum & Private Constructors]:
 * Behind the scenes, the JVM translates an Enum into a `final class` that extends `java.lang.Enum`.
 * - The constants (e.g., NORTH, SOUTH) are translated into `public static final` objects.
 * - [CRUCIAL]: The compiler forces the Enum's constructor to be `private`. This ensures that NO ONE 
 *   can use the `new` keyword to create fake constants at runtime. The JVM instantiates the objects 
 *   exactly once during class loading, guaranteeing the Singleton pattern for each constant.
 * - Because only one physical object exists per constant, using `==` to compare Enums is 100% safe and fast.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: MODERN INTERFACES & MULTIPLE INHERITANCE
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Java 8 Default Methods & The Diamond Problem]: Java 8 allowed Interfaces to have 
 * concrete code using the `default` keyword. If a class implements two interfaces that both have a 
 * default method with the same name, the "Diamond Problem" returns. Java resolves this by FORCING 
 * the child class to `@Override` the method manually to remove the JVM's ambiguity.
 * 
 * [EXAM 2-MARKER: Resolution Priority Rule ("Class Wins")]: If a class inherits a method from a Parent 
 * Class AND a default method from an Interface with the same name, the Class's method ALWAYS gets 
 * priority. The interface method is ignored.
 *
 * [EXAM 2-MARKER: Marker vs Functional Interface]:
 * - Marker Interface: An interface with ZERO methods (e.g., `Cloneable`). It acts as a security tag 
 *   to give special permissions to the JVM.
 * - Functional Interface: An interface with EXACTLY ONE abstract method (e.g., `Runnable`). Used 
 *   heavily for Lambda Expressions. (Annotated with `@FunctionalInterface`).
 */

// ===============================================================================================
// EXAM CODE: OBJECT CLASS OVERRIDES (EQUALS & HASHCODE)
// ===============================================================================================
import java.util.Objects;

class Student {
    String name;
    int roll;

    Student(String name, int roll) { this.name = name; this.roll = roll; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Step 1: Same memory address
        if (obj == null || this.getClass() != obj.getClass()) return false; // Step 2: Type safety
        
        Student other = (Student) obj; // Step 3: Safe cast
        return this.roll == other.roll && Objects.equals(this.name, other.name); // Step 4: Data check
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, roll); // Generates identical ID if equals() is true
    }
}

// ===============================================================================================
// EXAM CODE: ENUM WITH CUSTOM STATE
// ===============================================================================================
enum Direction {
    NORTH(0), SOUTH(180); // These call the private constructor

    private final int degree; // Custom State

    // Implicitly private constructor. Prevents 'new Direction()' elsewhere.
    Direction(int degree) { this.degree = degree; }

    public int getDegree() { return this.degree; }
}

// ===============================================================================================
// EXAM CODE: MODERN INTERFACES & DIAMOND PROBLEM RESOLUTION
// ===============================================================================================
interface EngineA {
    default void start() { System.out.println("Engine A starting..."); }
}

interface EngineB {
    default void start() { System.out.println("Engine B starting..."); }
}

// Implementing both forces manual resolution of the Diamond Problem
class HybridCar implements EngineA, EngineB {
    @Override
    public void start() {
        // Explicitly choosing which Interface's default method to execute
        EngineA.super.start(); 
        System.out.println("Hybrid system engaged.");
    }
}

public class B8 {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING OBJECT, ENUM & INTERFACES ===");

        // 1. EQUALS VS == DEMONSTRATION
        Student s1 = new Student("Aditya", 101);
        Student s2 = new Student("Aditya", 101);
        
        System.out.println("s1 == s2 (Physical Memory): " + (s1 == s2)); // FALSE
        System.out.println("s1.equals(s2) (Actual Data): " + s1.equals(s2)); // TRUE

        // 2. ENUM EXECUTION
        Direction dir = Direction.SOUTH;
        System.out.println("Direction: " + dir.name() + " is " + dir.getDegree() + " degrees.");
        
        // 3. INTERFACE COLLISION RESOLUTION
        HybridCar car = new HybridCar();
        car.start(); // Resolves ambiguity safely
    }
}