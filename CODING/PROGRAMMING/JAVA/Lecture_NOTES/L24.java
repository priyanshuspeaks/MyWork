/**
 * ========================================================================================
 * MASTER LECTURE: JAVA INTERFACES (THE "CONTRACT" OF BEHAVIOR)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To completely deconstruct Java Interfaces using simple, precise language. We will move 
 * from basic "contracts" to the massive architecture shifts in Java 8 & 9 (Default, 
 * Static, Private methods), conquer the infamous Diamond Problem, and understand the 
 * secret Compiler mechanics behind it all.
 *
 * FIRST PRINCIPLES: ABSTRACT CLASSES vs. INTERFACES (The "Why")
 * ----------------------------------------------------------------------------------------
 * Beginners often ask: "If both hide implementation details, why do we need both?"
 * * 1. Abstract Class (The "IS-A" Relationship / The Family Tree):
 * - Intent: Groups classes that share the exact same DNA or Family.
 * - Example: `Dog extends Animal`. A Dog IS AN Animal. 
 * 
 * * 2. Interface (The "CAN-DO" Relationship / The Superpower):
 * - Intent: Gives a specific behavior/superpower to completely unrelated classes.
 * - Interface provide functionality to the class or to follow the contrac/Roles.
 * - Example: `Bird implements Runnable`, `Car implements Runnable`. A Bird and a Car 
 * are not in the same biological family, but they both CAN RUN.
 * - An Interface is a strict CONTRACT. It tells a class: "If you claim you can run, 
 * you MUST write the exact code for HOW you run."
 *
 * THE COMPILER'S SECRET (What happens behind your back):
 * When you compile an interface, Java still generates a `.class` file! The JVM treats it 
 * exactly like a regular class, but it silently adds a special hidden tag: `ACC_INTERFACE`. 
 * This tag tells the JVM, "Treat this differently—it's a contract, not a blueprint."
 *
 * ========================================================================================
 * VISUALIZATION 1: THE DIAMOND PROBLEM (Why Multiple Inheritance was Banned)
 * ========================================================================================
 * In C++, a class can inherit from two parent classes. Java banned this because of the 
 * "Diamond Problem."
 * *        [Class A: fun()]
 *            /          \
 * [Class B: fun()]  [Class C: fun()]  <-- Both parents provide different code for fun().
 *              \      /
 *            [ Class D ]                 <-- If D calls fun(), whose code runs? B's or C's?
 * * THE INTERFACE SOLUTION:
 * Java allows a class to implement multiple INTERFACES because, historically, interfaces 
 * had NO CODE. If B and C were interfaces, they just said, "You must have a fun() method." 
 * Since neither provided the actual code, there was no confusion. Class D simply writes 
 * the code once. Confusion destroyed!
 *
 * ========================================================================================
 * VISUALIZATION 2: THE JAVA 8 "DEFAULT" METHOD REVOLUTION & COLLISION
 * ========================================================================================
 * In Java 8, creators allowed Interfaces to finally have actual code using the `default` keyword.
 * WHY? Imagine Java creators wanted to add a new `sort()` method to the massive `List` interface. 
 * If they added it as an empty abstract method, MILLIONS of existing codebases worldwide 
 * would instantly crash because they weren't providing the code for `sort()`. 
 * Solution: Java allowed `default` methods to provide a free, fallback implementation.
 *
 * BUT WAIT! The Diamond Problem returned!
 * What if Interface B and Interface C both have a `default` method called `fun()`?
 * JAVA'S STRICT RULE: Class D *MUST* override the method. It forces the programmer to 
 * manually resolve the collision so the compiler doesn't have to guess.
 * 
 * // =====================================================================
// 📌 DIAMOND PROBLEM — 3 CASES (CONCEPT REVISION)
// ========================================================================

// 🔴 CASE 1: CLASS (NOT ALLOWED)
// A extends B and C, and both B & C extend D
// → Two paths to D → ambiguity (which fun()?) ❌
// → Java does NOT allow multiple inheritance of classes


// 🟢 CASE 2: INTERFACE (ABSTRACT) — NO PROBLEM
// A has fun() → B & C inherit → D implements B & C
// → D MUST implement fun() as defination of fun() due to implementing a interface.
// → No confusion ✔


// 🟡 CASE 3: DEFAULT METHODS (JAVA 8) — PROBLEM RETURNS
// B & C both have default fun()
// → D implements B & C → conflict (which fun()?) ❌

// ✔ Java rule:
// D MUST override fun() → ambiguity resolved manually

// ✔ Optional:
// B.super.fun(); or C.super.fun();

// Another case would come when a class extend another class as well as implement an interface and if both have fun().
// Now Java Resolution priority rule came into place : "Class will get more priority than interface" 
 *
 * ========================================================================================
 * VISUALIZATION 3: JAVA RESOLUTION PRIORITY RULE (Crucial Interview Concept)
 * ========================================================================================
 * What if Class C extends Class B AND implements Interface A, and BOTH have `fun()`?
 *
 * [Interface A: default fun()]     [Class B: fun()]
 * \             /
 * [ Class C extends B implements A ]
 * * RULE: "CLASS ALWAYS WINS." Class C will completely ignore Interface A's default method 
 * and automatically execute Class B's method. You are not forced to override it.
 *
 * ========================================================================================
 * EXECUTABLE PROOF & ADVANCED INTERFACE MASTERCLASS
 * ========================================================================================
 */

// ----------------------------------------------------------------------------------------
// PHASE 1: THE MODERN INTERFACE (Variables & Methods)
// ----------------------------------------------------------------------------------------
interface Vehicle {
    
    // 1. VARIABLES (The Compiler's Secret):
    // You type: `int WHEELS = 4;`
    // The compiler secretly injects: `public static final int WHEELS = 4;`
    // Why? Interfaces cannot have objects, so variables MUST be static (belong to the interface).
    // They MUST be final (constants) because a contract cannot change its terms.
    int MAX_SPEED = 120; 

    // 2. ABSTRACT METHODS:
    // You type: `void drive();`
    // The compiler secretly injects: `public abstract void drive();`
    void drive();

    // 3. DEFAULT METHODS (Java 8):
    // Provides a fallback implementation so older classes don't crash when this is added.
    default void honk() {
        System.out.println("Vehicle is honking! (Default Interface Implementation)");
        // Java 9 allowed Private Methods to help organize code inside default methods:
        triggerHornHardware(); 
    }

    // 4. PRIVATE METHODS (Java 9):
    // Hidden helper methods. Cannot be called by the implementing class.
    private void triggerHornHardware() {
        System.out.println("Beep Beep! (Private Helper Method Executed)");
    }

    // 5. STATIC METHODS (Java 8):
    // Utility methods. Called exactly like `Vehicle.service()`. 
    // They are NOT inherited by the implementing class!
    static void service() {
        System.out.println("Vehicle is being serviced. (Static Interface Method)");
    }
}

// ----------------------------------------------------------------------------------------
// PHASE 2: SPECIAL INTERFACE TYPES (Marker & Functional)
// ----------------------------------------------------------------------------------------

// A. THE MARKER INTERFACE:
// An interface with ZERO methods. 
// Why? It acts as a "VIP Tag" for the JVM. For example, implementing `Cloneable` tells 
// the Java security manager: "It is safe to duplicate this object in memory."
// If you call `clone()` without this empty tag, Java throws an error.
interface MyMarkerTag {} 

// B. THE FUNCTIONAL INTERFACE:
// An interface with EXACTLY ONE abstract method. 
// Why? This unlocks Lambda Expressions & Functional Programming (coming in future lectures).
// Standard Java Examples: Runnable, Comparable.
@FunctionalInterface
interface Payment {
    void pay(); 
    // You can have default/static methods here, but strictly ONLY ONE abstract method!
}

// ----------------------------------------------------------------------------------------
// PHASE 3: POLYMORPHISM & MULTIPLE INHERITANCE IN ACTION
// ----------------------------------------------------------------------------------------

// Class implementing multiple interfaces
class SmartCar implements Vehicle, Payment, MyMarkerTag {
    
    // We MUST override the abstract methods. They MUST be public because we cannot shrink 
    // the access level from the Interface's implicit `public`.
    @Override
    public void drive() {
        System.out.println("SmartCar is driving autonomously.");
    }

    @Override
    public void pay() {
        System.out.println("SmartCar paid the toll automatically via digital wallet.");
    }

    // We CAN override the default method to resolve collisions or add custom logic.
    @Override
    public void honk() {
        // Teacher's Trick: How to explicitly call the Interface's default method?
        // We use the special syntax: InterfaceName.super.methodName()
        Vehicle.super.honk();
        System.out.println("SmartCar adds a custom electronic melody to the honk!");
    }
}

public class L24 {

    public static void main(String[] args) {
        
        System.out.println("==========================================================");
        System.out.println("PHASE 4: DYNAMIC METHOD DISPATCH (Polymorphism)");
        System.out.println("==========================================================");
        // This is the backbone of Spring Boot, Clean Architecture, and Dependency Injection!
        // We store the object in a Reference Variable of the INTERFACE type.
        
        Vehicle myCar = new SmartCar();
        myCar.drive(); // Executes SmartCar's specific implementation
        
        // myCar.pay(); // COMPILER ERROR! 
        // Why? The Reference Variable is `Vehicle`. The compiler only looks at the Vehicle 
        // contract, which has no `pay()` method, even though the actual Heap object does!
        
        // To use pay(), we need a Payment reference mapping to the exact same object:
        Payment myWallet = new SmartCar();
        myWallet.pay();

        System.out.println("\n==========================================================");
        System.out.println("PHASE 5: EXECUTING JAVA 8/9 FEATURES");
        System.out.println("==========================================================");
        
        // 1. Static Interface Variable
        System.out.println("Max Speed Constant: " + Vehicle.MAX_SPEED);
        
        // 2. Static Interface Method (Called directly on the Interface Name)
        Vehicle.service();
        
        // 3. Default & Private Methods (Triggered via the object)
        myCar.honk();
    }
}


// Dynamic polymorphism = Same method call → different behavior based on object at runtime


// ========================================================================================
// 📌 INTERFACE vs ABSTRACT CLASS (REVISION TABLE)
// ========================================================================================

// Feature            | Interface                          | Abstract Class
// -------------------|------------------------------------|------------------------------
// Fields             | ❌ Not normal fields               | ✔ Allowed
//                    | → implicitly public static final   | → instance variables allowed
//                    | int x = 4;                         | int x;

// Constructors       | ❌ Not allowed                     | ✔ Allowed

// Inheritance        | ✔ Multiple inheritance             | ❌ Single inheritance only

// Methods            | ✔ public (default abstract)        | ✔ public / protected / private / default
//                    | ✔ default (Java 8+)                | ✔ static methods 
//                    | ✔ static                           | ✔ instance methods
//                    | ✔ private (Java 9+)                |



