/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT II SUPPLEMENT (TRIMMED & OPTIMIZED)
 * =======================================================================================================
 * TOPICS COVERED: Packages Access Protection Table, The 3 Uses of `super`, Order of Constructor 
 * Execution, and Extending Interfaces.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: PACKAGES & ACCESS PROTECTION (HIGHLY TESTED)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Package]: A namespace that organizes a set of related classes and interfaces. 
 * It prevents naming conflicts (e.g., two classes named `Timer` can exist if they are in different 
 * packages) and provides access protection.
 *
 * [EXAM 10-MARKER: Explain Access Protection across Packages (Draw this exact table)]
 * | Visibility Context                  | public | protected | default (no modifier) | private |
 * |-------------------------------------|--------|-----------|-----------------------|---------|
 * | 1. Same Class                       |  YES   |   YES     |         YES           |   YES   |
 * | 2. Same Package Subclass            |  YES   |   YES     |         YES           |   NO    |
 * | 3. Same Package Non-Subclass        |  YES   |   YES     |         YES           |   NO    |
 * | 4. Different Package Subclass       |  YES   |   YES     |         NO            |   NO    |
 * | 5. Different Package Non-Subclass   |  YES   |   NO      |         NO            |   NO    |
 * * * Core Takeaway for AKTU: `protected` is the special key. It acts exactly like `default` (visible 
 * only inside the same package), EXCEPT it adds one superpower: it allows child classes in entirely 
 * DIFFERENT packages to access the data.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: THE `super` KEYWORD
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 7-MARKER: What are the three uses of the `super` keyword?]
 * The `super` keyword is a reference variable used to refer to the immediate parent class object.
 * 1. To invoke the immediate parent class constructor: `super()`. (Must be the first line in the child constructor).
 * 2. To invoke the immediate parent class method: Used when a child class has overridden a parent 
 * method, but still needs to trigger the original parent logic. `super.display()`.
 * 3. To access immediate parent class variables: Used when a child class has a variable with the 
 * EXACT SAME NAME as the parent (Variable Shadowing). `super.x` fetches the parent's `x`.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: CONSTRUCTOR EXECUTION & INTERFACES
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Order of Constructor Execution in Multilevel Inheritance]: 
 * In a class hierarchy, constructors are executed in the order of derivation, from the "Top-Down" 
 * (Base class to Child class). When you create an object of Class C (which extends B, which extends A), 
 * the JVM implicitly calls `super()` all the way up. Execution order: A's constructor -> B's constructor -> C's constructor.
 * * [EXAM 2-MARKER: Extending Interfaces]: A class `implements` an interface, but an interface can 
 * `extends` another interface. This allows a new interface to inherit the abstract methods of a parent 
 * interface, building a strict hierarchy of contracts.
 */

// ===============================================================================================
// EXAM CODE: THE 3 USES OF THE `SUPER` KEYWORD
// ===============================================================================================

class Parent {
    int maxSpeed = 120; // Parent Variable

    Parent() {
        System.out.println("1. Parent Constructor Executed (Top-Down Execution)");
    }

    void showSpecs() {
        System.out.println("Parent Method: Standard Engine Specs");
    }
}

class Child extends Parent {
    int maxSpeed = 200; // Variable Shadowing (Hides Parent's maxSpeed)

    Child() {
        // USE 1: Invoking Parent Constructor (Implicitly added by compiler if omitted)
        super(); 
        System.out.println("2. Child Constructor Executed");
    }

    @Override
    void showSpecs() {
        // USE 2: Invoking Parent Method explicitly
        super.showSpecs(); 
        System.out.println("Child Method: Turbocharger Specs added");
    }

    void displaySpeed() {
        System.out.println("Child Speed: " + this.maxSpeed); // Refers to 200
        
        // USE 3: Accessing hidden Parent Variable
        System.out.println("Parent Speed: " + super.maxSpeed); // Refers to 120
    }
}

public class Unit2Supplement {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING SUPER KEYWORD & CONSTRUCTOR ORDER ===");

        // Triggers the Top-Down constructor execution sequence
        Child c = new Child(); 
        
        System.out.println("\n--- Testing Super Methods ---");
        c.showSpecs(); // Will execute both parent and child logic

        System.out.println("\n--- Testing Super Variables ---");
        c.displaySpeed(); // Demonstrates escaping Variable Shadowing
    }
}