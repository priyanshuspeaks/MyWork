import java.util.ArrayList;

/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT I - BATCH 6 (REVISED COMPLETE EDITION)
 * =======================================================================================================
 * TOPICS COVERED: The 4 Pillars of OOP, Types of Inheritance, Abstract Class Interview Rules, 
 * Interfaces, Autoboxing/Unboxing, The JVM Integer Cache, POJOs, and the Public Class Rule.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: ENCAPSULATION & ACCESS MODIFIERS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Encapsulation]: ⭐️ Encapsulation is the process of combining data (variables) and 
 * the methods (functions) that work on that data into a single unit (class). It helps protect data by
 * keeping variables private and allowing access only through controlled methods like getters and setters.
 * This ensures data safety and prevents direct unauthorized access from outside the class.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: INHERITANCE & THE INHERITANCE TREE
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Inheritance & Types]: The mechanism by which a child class acquires the properties and 
 * behaviors of a parent class. It helps in code reusability.
 * 
 * ⭐️👀 THE 4 TYPES OF INHERITANCE (Draw these on the exam paper):
 * 1. Single: One parent, one child. (A -> B)
 * 2. Multilevel: A chain of inheritance. (Grandparent A -> Parent B -> Child C). Child C gets everything.
 * 3. Hierarchical: One parent, multiple independent siblings. (A -> B, A -> C). B and C cannot share.
 * 4. Multiple (The Diamond Problem): BANNED IN JAVA CLASSES. (Parent A, Parent B -> Child C).
 * 
 * [EXAM 2-MARKER: ⭐️ Why is Multiple Inheritance not supported?]: To avoid "The Diamond Problem." If a 
 * child inherits from two parents who both have a `start()` method, the JVM will encounter a fatal 
 * Run-Time ambiguity, not knowing which parent's method to execute. (Solved via Interfaces).
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: ABSTRACTION & THE "GOTCHAS"
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Abstract Class vs Interface]: 
 * - Abstract Class: ⭐️⭐️ An abstract class is a class that contain abstarct method (method without defination) and 
 *  the normal methods as well. ✨Creation of Object of abstract class is not possible.
 *  It is mainly used to achieve abstraction by forcing child classes to provide implementation for its abstract methods.
 * 
 * - ⭐️⭐️ Interface: Represents a "Capability" (e.g., Flyable). All 👀methods are implicitly `public abstract` 
 *   and all 👀variables are `public static final`. A class can implement multiple interfaces.
 *
 * [EXAM 2-MARKER: ⭐️👀 Abstract Class Rules (The Interview Traps)]:
 * 1. Can it have a constructor? YES. Child classes must call `super()` to initialize inherited variables.
 * 2. Can it be marked `final`? NO. `final` means "cannot be inherited", but abstract means "MUST be inherited".
 * 3. Can it have `static` or `private` methods? YES. They just cannot be marked abstract.
 * 4. Can it have NO abstract methods? YES. You can use it just to prevent users from using `new` to instantiate it.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 4: POLYMORPHISM
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Polymorphism]: The ability of an object to take on many forms 
 * (based on how object is created) (method behave different in different situation)
 * - Compile-Time (Method Overloading): Same method name, different parameters in the same class.
 * - Run-Time (Method Overriding): Parent and Child have the exact same method signature. The JVM 
 *   decides which to execute dynamically based on the Heap Object, NOT the Stack Reference.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 5: WRAPPERS, AUTOBOXING & THE PUBLIC CLASS RULE
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Autoboxing & Unboxing]: The automatic conversion by the Java compiler between 
 * primitive types (`int`) and their wrapper objects (`Integer`). 
 * 
 * -> The JVM Cache Mechanic (Why 100==100 is true, but 500==500 is false):
 *    To save memory, the JVM pre-creates Integer objects from -128 to 127. If you autobox '100', 
 *    the JVM points your reference to the cached object. If you autobox '500', it allocates a brand 
 *    new object in the Heap. Always use `.equals()` to compare objects.
 * 
 * [EXAM 2-MARKER: The Public Class Rule]: Why only one public class per file? 
 * The name of the `public` class MUST exactly match the file name. This ensures the JVM can instantly 
 * map the filename to the class containing the `main` method in O(1) time without scanning thousands of lines.
 * 
 * [EXAM 2-MARKER: POJO (Plain Old Java Object)]: A pure, independent class used strictly to model 
 * real-world data (like a Database table). It contains private fields, constructors, and getters/setters.
 */

// ===============================================================================================
// EXAM CODE: INHERITANCE TYPES & POLYMORPHISM
// ===============================================================================================

// ✨Ex-1:
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

// ⭐️Ex-2:
class Student { // Grandparent (Multilevel) or Parent (Hierarchical)
    void markAttendance() { System.out.println("Attendance marked"); }
}

class EngineeringStudent extends Student { // Parent
    void attendLab() { System.out.println("Lab attended"); }
}

// 1. Multilevel Inheritance Demonstration (Cse inherits from Engg which inherits from Student)
class CseStudent extends EngineeringStudent { 
    @Override
    void attendLab() { 
        System.out.println("CSE Coding Lab attended"); // Run-Time Polymorphism (Overriding)
    }
}

// ===============================================================================================
// ⭐️EXAM CODE: ABSTRACT CLASSES & INTERFACES
// ===============================================================================================

interface Flyable {
    void fly(); // Implicitly public abstract
}

abstract class Vehicle {
    // Abstract classes CAN have constructors!
    Vehicle() { System.out.println("Vehicle Engine initialized"); }
    
    abstract void accelerate(); // Forced onto child
}

class FlyingCar extends Vehicle implements Flyable {
    @Override
    void accelerate() { System.out.println("Thrusters engaged"); }

    @Override
    public void fly() { System.out.println("Liftoff"); } // Must be public
}

// The single Public Class mapping exactly to the filename
// AktuUnitOnePillarsComplete
public class B6 {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING OOP ARCHITECTURE ===");

        // RUN-TIME POLYMORPHISM EXECUTION
        // Stack Reference = EngineeringStudent, Heap Object = CseStudent
        EngineeringStudent myStudent = new CseStudent(); 
        
        // JVM dynamically travels to the HEAP object to find the overridden method
        myStudent.attendLab(); // Prints: "CSE Coding Lab attended"
        myStudent.markAttendance(); // Inherited from Grandparent

        // AUTOBOXING and UNBOXING:

        // 1. Autoboxing:  The automatic conversion of a primitive type into its corresponding wrapper class object. 
        Integer obj = 100; 
        
        // 2. Unboxing: The reverse process—automatically converting an object of a wrapper class back to its corresponding primitive type.
        int num = obj; 

        // 3. Practical Example with Collections (ArrayList)
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5); // Autoboxing: 5 is primitive int, but ArrayList expects Integer

        int firstElement = list.get(0); // Unboxing: get() returns Integer, assigned to int
        
        System.out.println("Object: " + obj + ", Primitive: " + num);
    }
}