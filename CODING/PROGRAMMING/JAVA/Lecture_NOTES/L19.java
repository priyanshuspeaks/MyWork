// 30:00
// outer class k andar jake hume inner class milegi uska object bnana h using new. 
// Direct new inner() nhi likh skte as compiler ko pta he nhi chalega inner h kya kyuki wo outer k andar h

// Static vs normal nested class
// in static nested -> It shares to all the outer class object.
// in inner nested -> Every outer class object have saperate nested class object.


/**
 * ========================================================================================
 * MASTER LECTURE: JAVA NESTED CLASSES (THE COMPLETE MENTAL MODEL)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To completely deconstruct the 4 types of Nested Classes in Java: Static Nested, Inner, 
 * Local, and Anonymous. We will analyze the compiler logic, Heap/Stack memory mechanics, 
 * variable shadowing, and the exact workarounds taught to handle every edge case.
 *
 * FIRST PRINCIPLES: WHY NEST CLASSES?
 * ----------------------------------------------------------------------------------------
 * 1. Logical Grouping: If Class B is entirely dependent on Class A and makes zero sense 
 * existing independently in the real world (e.g., an `InterestCalculator` inside a 
 * `BankAccount`), we nest them to keep the namespace clean.
 * 2. Superior Encapsulation (Bypassing Getters/Setters): A nested class inherently has 
 * direct access to the private members of its outer class, allowing tight coupling 
 * without exposing private fields to the rest of the application.
 *
 * ========================================================================================
 * TYPE 1: STATIC NESTED CLASS
 * ========================================================================================
 * MECHANICS:
 * - Behaves exactly like a normal, top-level class. It just happens to be packaged inside 
 * another class.
 * - Associated with the Outer CLASS itself, NOT a specific Outer Object. Means Inner class can access directly by outer class without object creation.
 * - Does NOT have an implicit reference to the Outer object. 
 * - It CANNOT access non-static variables/methods directly. Because it lacks this reference 
 * means static variable/method is object specific but static class don't have ref to any object.
 * 
 * ✨Doubt Clearation : 
 * An inner (non-static) class gets a reference to the outer class ONLY when an outer class object is created (bcoz it is always tied to a specific outer object).
 * Static nested class does NOT have a reference because it is NOT tied to any outer object as it is class specific.
 * Inner → has hidden reference of → Outer object
 * Inner class -> Needs outer object → tied to object → gets reference
 * Static nested class -> No object needed → not tied to object → no reference
 */
class BankAccount {
    
    private static String bankName = "Global Bank"; // Static: Class level
    private double nonStaticBalance = 1000.0;       // Non-Static: Object level

    // STATIC NESTED CLASS
    public static class InterestCalculator {
        
        // 1. Can contain static and non-static fields itself
        public static final double RATE = 0.05;

        public void calculateStatic() {
            // Can access Outer's static variables directly (even private ones)
            System.out.println("Calculating for bank: " + bankName); 
            
            // System.out.println(nonStaticBalance); // COMPILER ERROR!
            // WHY? We never instantiated a BankAccount. The JVM does not know 
            // *which* BankAccount's balance to read.
        }

        // --------------------------------------------------------------------------------
        // THE TEACHER'S TECHNIQUE: Accessing Non-Static from Static Nested
        // --------------------------------------------------------------------------------
        // ✨NOTE: A static nested class can access non-static members ONLY through an object reference.
        // Since we don't have an implicit reference, we explicitly pass one!

        // Technique A: Pass via Method Parameter
        public void calculateViaParam(BankAccount account) {
            System.out.println("Balance via Param: " + account.nonStaticBalance);
        }

        // Technique B: Pass via Constructor Injection
        private BankAccount internalRef;
        public InterestCalculator(BankAccount account) {
            this.internalRef = account;
        }

        

        public void calculateViaConstructor() {
            System.out.println("Balance via Constructor: " + internalRef.nonStaticBalance);
        }

        // In both Technique A and Technique B, an object of the outer class must be created; the only difference is that
        //  in Technique B the reference is stored once inside the static nested class instead of being passed repeatedly.

        public InterestCalculator() {} // default constructer just for the use in main funcn code
    }
}

/**
 * ========================================================================================
 * TYPE 2: INNER CLASS (Non-Static)
 * ========================================================================================
 * MECHANICS:
 * - Strictly associated with an INSTANCE (object) of the Outer class.
 * - You CANNOT instantiate an Inner class without an existing Outer class object.
 * - The compiler secretly injects a hidden reference (`Outer.this`) pointing to the 
 * Outer object.
 * * ASCII MEMORY DIAGRAM: INNER CLASS INSTANTIATION
 * ----------------------------------------------------------------------------------------
 * Code: `Outer out = new Outer(); Outer.Inner in = out.new Inner();`
 *
 * STACK MEMORY                       HEAP MEMORY
 * +--------------------+         +------------------------------------------------+
 * | reference 'out'    | ------> | [Outer Object]                                 |
 * |                    |         | -> int x = 10 (4 bytes)                        |
 * +--------------------+         +------------------------------------------------+
 * ^ (Implicit 'Outer.this' Reference)
 * +--------------------+         +-|----------------------------------------------+
 * | reference 'in'     | ------> | [Inner Object] (Distinct Heap Allocation)      |
 * |                    |         | -> Outer this$0 (8-byte pointer to Outer)      |
 * |                    |         | -> int x = 20 (4 bytes)                        |
 * +--------------------+         +------------------------------------------------+
 * CONCLUSION: They are two separate objects on the Heap. The Inner object survives as 
 * long as `in` is active, and it keeps the `Outer` object alive via `this$0`.
 */
class Outer {
    private int x = 10;

    class Inner {
        private int x = 20; // Variable Shadowing

        public void display() {
            int x = 30; // Local variable shadowing

            System.out.println("Local x: " + x);              // Output: 30
            System.out.println("Inner Instance x: " + this.x); // Output: 20
            
            // ----------------------------------------------------------------------------
            // THE TEACHER'S TECHNIQUE: Accessing Outer Shadowed Variables
            // ----------------------------------------------------------------------------
            // Using the compiler's implicit reference explicitly!
            System.out.println("Outer Instance x: " + Outer.this.x); // Output: 10
        }
    }
    
    // PRE-JAVA 16 RULE: Why couldn't Inner classes have static members?
    // Deep Mechanics: Static means "shared across all instances of the class". 
    // But `Inner` itself is tied to *multiple distinct* Outer objects.
    // If we have 100 Outer objects, we have 100 Inner objects. If an Inner class 
    // had a static variable, should it be shared across all 100 Inner objects globally, 
    // or just per Outer instance? 
    // This ambiguity caused Java to completely ban static members in Inner classes.
    // (Note: Java 16+ relaxed this, allowing static members globally shared, but you must 
    // understand the older restriction for complete mastery).
}

/**
 * ========================================================================================
 * TYPE 3: LOCAL CLASS & THE "EFFECTIVELY FINAL" RULE
 * ========================================================================================
 * MECHANICS:
 * - A class declared entirely inside a code block (e.g., inside a method, if-block, loop).
 * - Scope is heavily restricted to that block.
 * - THE MASSIVE CATCH: Accessing local variables of the enclosing method.
 *
 * WHY MUST LOCAL VARIABLES BE FINAL (OR EFFECTIVELY FINAL)?
 * ----------------------------------------------------------------------------------------
 * When a method executes, its local variables live on the STACK. When the method ends, 
 * the Stack frame is destroyed. 
 * HOWEVER, an object created from the Local Class lives on the HEAP. If this Heap object 
 * is returned (e.g., returning an `Object` reference), it OUTLIVES the method!
 * * To fix this, the JVM compiler secretly COPIES the local variable directly into the 
 * Local Class object on the Heap. 
 * If you were allowed to mutate the variable (e.g., `y++`), the Stack value and the Heap 
 * copy would fall out of sync. To prevent this severe ambiguity, Java enforces that the 
 * variable must NEVER change (Effectively Final).
 */
class BlockScopeDemo {
    
    public Object createLocalClass() {
        int y = 5; // Lives on the Stack. Effectively Final (we never mutate it).
        // y++; // If we uncomment this, the compiler throws an error immediately!

        class Local {
            // JVM SECRET COMPILER ACTION:
            // int val$y = 5; (A hidden copy of 'y' is embedded in this Heap Object)
            
            public void print() {
                System.out.println("Accessing Local Variable: " + y);
            }
        }

        Local l = new Local();
        return l; // We return the Object. The Method ends. The Stack pops. 
                  // But 'l' lives on in the Heap, safely holding its copied 'val$y'.
    }
}

/**
 * ========================================================================================
 * TYPE 4: ANONYMOUS CLASS
 * ========================================================================================
 * MECHANICS:
 * - A class without a name, instantiated exactly once.
 * - Used exclusively to override methods of a Parent Class or Interface on the fly.
 * - ✨CANNOT HAVE A CONSTRUCTOR. (A constructor must match the class name, but this has no name).
 */
class Person {
    public void introduce() {
        System.out.println("Hi, I am a Person");
    }
}

public class L19 {

    public static void main(String[] args) {
        
        System.out.println("--- 1. STATIC NESTED EXECUTION ---");
        // Instantiated directly using Class Name. No Outer object needed.
        BankAccount.InterestCalculator calc = new BankAccount.InterestCalculator(new BankAccount());
        calc.calculateStatic();
        calc.calculateViaConstructor();

        BankAccount.InterestCalculator calc2 = new BankAccount.InterestCalculator();
        calc2.calculateViaParam(new BankAccount());


        System.out.println("\n--- 2. INNER CLASS EXECUTION ---");
        // Must instantiate Outer first.
        Outer out = new Outer();
        // Dot-New Syntax: Bridging the Outer Object to the Inner Instantiation.
        Outer.Inner in = out.new Inner();
        in.display();

        // 🌟The Teacher's One-Liner Technique (If Outer reference is not needed elsewhere):
        Outer.Inner in2 = new Outer().new Inner();

        
        System.out.println("\n--- 3. ANONYMOUS CLASS EXECUTION & EDGE CASES ---");
        // We override the Person class dynamically in a single statement.
        Person guest = new Person() {
            String name = "Aditya"; // We can declare variables

            // The Teacher's Edge Case: We can declare new methods!
            public void greet() {
                System.out.print("Hello, ");
            }

            @Override
            public void introduce() {
                greet(); // We CAN call custom methods internally
                System.out.println("I am a Guest named " + name);
            }
        };

        guest.introduce();
        
        // guest.greet(); // COMPILER ERROR!
        // WHY? 'guest' is a Reference Pointer of type `Person`. 
        // The `Person` class structure has no knowledge of the `greet()` method.
        // Due to polymorphism, you can only invoke methods defined in the Reference Type,
        // even though the underlying Anonymous Object on the Heap has the method!
    }
}


// ⭐️⭐️Extra Learnings: 

// 🌟Neither static nested class objects nor inner class objects are physically inside the outer object.
// 👉 In both cases: All objects live separately in heap memory
// 🧠 Then what is the REAL difference?
// ✨Static Nested Class : Not physically inside outer object. Not tied to any outer object.
// ✨Inner Class : Not physically inside outer object. BUT tightly tied to a specific outer object via hidden reference

// ✨A static nested class does not require an outer class object to create inner object because it is associated with the outer class itself, not with any specific object.

// Final Conclusion:
// Both static nested and inner class objects are separate in heap memory, but inner class objects are tied
//  to a specific outer object through a hidden reference, while static nested class objects are completely independent.

// ⚖️ Inner Class vs Static Nested Class (KEY DIFFERENCE)

/*
⚖️ Inner Class vs Static Nested Class (KEY DIFFERENCE)

Feature                | Inner Class (non-static)        | Static Nested Class
-----------------------|--------------------------------|----------------------
Physical location      | Separate object (heap)         | Separate object (heap)
Needs outer object     | ✔ YES                          | ❌ NO
Hidden reference       | ✔ YES (this$0)                 | ❌ NO
Tied to outer object   | ✔ YES                          | ❌ NO
Access non-static data | ✔ Directly                     | ❌ Not directly
Instantiation          | outer.new Inner()              | new Outer.Nested()
 */

