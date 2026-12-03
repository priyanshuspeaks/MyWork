/* ============================================================================
 * LECTURE 18: AUTOBOXING, Integer Wrapper Class Architecture, ABSTRACT CLASSES DEEP DIVE & POJOS
 * ============================================================================
 * CORE PHILOSOPHY & FIRST PRINCIPLES:
 * 1. The Entry Point Mapping Rule: Why only one public class per file? 
 * To ensure the JVM can instantly map the filename (e.g., Demo.java) to the 
 * public class (public class Demo) and find the `main` method without 
 * scanning thousands of lines of code. It enforces strict architectural order.
 * 2. Primitives vs Wrappers: Primitives (int) are lightning-fast because they 
 * live directly in the Stack. Wrappers (Integer) are slow (Heap allocation, 
 * metadata overhead), but mandatory because Advanced Java (Collections) 
 * ONLY accepts Objects.
 * ============================================================================
 */

// ====================================================================
// SECTION 1: THE PUBLIC CLASS RULE
// ====================================================================
/*
 * RULE 1: Only ONE `public` class is allowed per .java file.
 * RULE 2: The name of the `public` class MUST exactly match the file name.
 * WHY? If a file had 5 public classes, and you told the JVM to run it, the 
 * JVM would be hopelessly confused about WHICH class holds the master `main` 
 * method. By forcing a 1:1 mapping, JVM class-loading becomes O(1) fast.
 */

public class L18 {

    public static void main(String[] args) {

        System.out.println("--- SECTION 2: AUTOBOXING & UNBOXING (THE BEHIND THE SCENES) ---");

        // ---------------------------------------------------------
        // SCENARIO A: ASSIGNMENT AUTOBOXING & UNBOXING
        // ---------------------------------------------------------
        int primitiveX = 10;
        
        // --- AUTOBOXING HAPPENS HERE ---
        Integer wrapperY = primitiveX; 
        /*
         * BEHIND THE SCENES (COMPILER MAGIC):
         * The compiler silently intercepts the code above and rewrites it as:
         * Integer wrapperY = Integer.valueOf(primitiveX);
         * * MECHANICS: `valueOf()` is a static method inside the Integer class. 
         * It takes the primitive '10', creates an object in the HEAP memory, 
         * and assigns the memory address to the reference variable 'wrapperY'.
         * (Old Java used `new Integer(primitiveX)`, but `valueOf()` is optimized).
         */

        // NOTE:
        System.out.println(wrapperY); // Unboxing here bcoz from inside it is doing this:
        System.out.println(wrapperY.intValue()); 

        // --- UNBOXING HAPPENS HERE ---
        int primitiveZ = wrapperY;
        /*
         * BEHIND THE SCENES (COMPILER MAGIC):
         * The compiler silently rewrites this as:
         * int primitiveZ = wrapperY.intValue();
         * * MECHANICS: The JVM goes to the Heap using the 'wrapperY' reference, 
         * enters the Integer object, calls the `intValue()` getter method, 
         * extracts the raw primitive '10', and stores it directly in the Stack.
         */

        
        // ---------------------------------------------------------
        // SCENARIO B: ARITHMETIC OPERATIONS (THE HIDDEN CONVERSIONS)
        // ---------------------------------------------------------
        Integer objA = 50;  // Autoboxing (Integer.valueOf(50))
        Integer objB = 100; // Autoboxing (Integer.valueOf(100))

        // --- UNBOXING AND AUTOBOXING HAPPEN TOGETHER HERE ---
        Integer objSum = objA + objB; 
        /*
         * BEHIND THE SCENES EXECUTION STEPS:
         * 1. UNBOXING: JVM calls `objA.intValue()` to get primitive 50.
         * 2. UNBOXING: JVM calls `objB.intValue()` to get primitive 100.
         * 3. MATH: The CPU Arithmetic Logic Unit adds 50 + 100 = 150.
         * 4. AUTOBOXING: JVM calls `Integer.valueOf(150)` to convert the result 
         * back into a Heap object, and assigns the reference to `objSum`.
         */


        // ---------------------------------------------------------
        // SCENARIO C: METHOD CALL AUTOBOXING & UNBOXING
        // ---------------------------------------------------------
        int rawNumber = 99;
        
        // --- AUTOBOXING HAPPENS HERE ---
        // Passing a primitive `int` to a method expecting an `Integer` object.
        printIntegerObject(rawNumber); 
        /* BEHIND THE SCENES: printIntegerObject(Integer.valueOf(rawNumber)); */

        
        // ---------------------------------------------------------
        // SCENARIO D: THE NULL POINTER DANGER (INTERVIEW TRAP)
        // ---------------------------------------------------------
        Integer nullObj = null; // Valid, because Objects can point to nothing.
        
        try {
            // --- UNBOXING HAPPENS HERE (AND CRASHES) ---
            int crashedPrimitive = nullObj; 
            /*
             * BEHIND THE SCENES:
             * JVM attempts: int crashedPrimitive = nullObj.intValue();
             * MECHANICS: Because `nullObj` is pointing to `null`, calling 
             * `.intValue()` triggers a fatal NullPointerException at run-time.
             * Primitives CANNOT hold null!
             */
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException during unboxing!");
        }


        System.out.println("\n--- SECTION 3: THE INTEGER CACHE (== vs .equals()) ---");

        // ---------------------------------------------------------
        // THE -128 TO 127 CACHING OPTIMIZATION
        // ---------------------------------------------------------
        Integer num1 = 100;
        Integer num2 = 100;
        
        // Comparing REFERENCES (Memory Addresses), NOT values!
        System.out.println("100 == 100 ? : " + (num1 == num2)); // Prints: TRUE!
        
        Integer num3 = 200;
        Integer num4 = 200;
        System.out.println("200 == 200 ? : " + (num3 == num4)); // Prints: FALSE!
        
        /*
         * WHY DID 100 RETURN TRUE BUT 200 RETURN FALSE?!
         * * FIRST PRINCIPLES (The Cache):
         * To save memory, Java pre-creates and caches all Integer objects from 
         * -128 to 127 inside the Heap the moment the JVM boots up.
         * * FOR `num1` & `num2` (100):
         * `Integer.valueOf(100)` checks the cache. 100 is there! It points both 
         * num1 and num2 to the EXACT SAME memory address in the cache. 
         * Therefore, num1 == num2 is TRUE.
         * * FOR `num3` & `num4` (200):
         * `Integer.valueOf(200)` checks the cache. 200 is out of bounds! 
         * It is forced to trigger `new Integer(200)` twice. 
         * Two completely different Heap addresses are generated. 
         * And you did num3==num4, you re comparing address stored in these two variable and not the value they are pointing.
         * Therefore, num3 == num4 is FALSE.
         * if you do num3.intValue() == num4.intValue(); -> Than actual value get compared -> so now True
         * ✨SOLUTION: Always use `.equals()` for Objects! It checks the actual data 
         * (by going into the heap using ref variable and than it compare the actual value).
         */
        System.out.println("200.equals(200) ? : " + num3.equals(num4)); // TRUE
    }

    // Helper method for Method Call Autoboxing
    static void printIntegerObject(Integer obj) {
        System.out.println("Method received Integer Object: " + obj);
    }
}


// ====================================================================
// SECTION 4: ABSTRACT CLASSES (INTERVIEW DEEP DIVE)
// ====================================================================
/*
// Abstract classes concept:
// 1. Cannot be instantiated directly
// 2. Can contain abstract method (method without implementations/defination)
// 3. Can also contain normal methods.
// 4. Is meant to be extended (as we can take use of their child by creating their object).

 * RAPID-FIRE INTERVIEW QUESTIONS:
 * * 1. Can Abstract Classes have Constructors? 
 * YES. Even though we can't write `new Animal()`, child classes (like Dog) 
 * MUST call `super()` when they are created to initialize inherited variables.
 * * 2. Can Abstract Classes be marked `final`?
 * NO. `final` means "Cannot be inherited". `abstract` means "MUST be inherited". 
 * Combining them is a fatal compiler contradiction.
 * * 3. Can Abstract Classes have `static` methods?
 * YES. Static methods belong to the class, not the object. Since we don't 
 * need an object to call a static method, this is perfectly valid.
 * * 4. Can Abstract Classes have `private` methods?
 * YES. As long as the private method is NOT abstract. (An abstract method 
 * must be overridden by a child, but a private method is invisible to children. 
 * Therefore, `private abstract` is a compiler error).
 * * 5. Can Abstract Classes have NO abstract methods at all?
 * YES. You might want a fully defined class that simply shouldn't be 
 * instantiated directly by users. Marking it abstract achieves this.
 * 6. Can abstract class have no any abstract methods?
 * YES, bcoz we want to define method but don,t want to make object of the class.
 */
abstract class Animal {
    String name;

    // YES: Constructor allowed
    Animal(String name) { this.name = name; }

    // YES: Static method allowed
    static void breathe() { System.out.println("Breathing..."); }

    // YES: Private concrete method allowed
    private void sleep() { System.out.println("Sleeping..."); }
    
    // Abstract method (Forced onto children)
    abstract void makeSound();
}


// ====================================================================
// SECTION 5: POJOs (Plain Old Java Objects)
// ====================================================================
/*
 * WHAT IS A POJO?
 * A pure, independent class used strictly to model Real-World data. 
 * It extends no frameworks, implements no special external interfaces.
 * Used heavily in Databases (SQL tables map directly to POJOs).
 */

// 1. ANEMIC DOMAIN MODEL (The strict POJO)
// Contains ONLY Data (Fields), Constructors, and Getters/Setters.
// Zero business logic. It is just a dumb container.
class AnemicStudentPojo {
    private String name;
    
    public AnemicStudentPojo(String name) { this.name = name; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

// 2. RICH DOMAIN MODEL (The advanced POJO)
// Contains Fields, Getters/Setters, AND intrinsic Business Logic.
class RichStudentPojo {
    private String name;
    private int attendanceCount;

    public RichStudentPojo(String name) { this.name = name; }
    
    // Business Logic integrated directly into the model!
    public void markAttendance() {
        this.attendanceCount++;
        System.out.println(name + " is present.");
    }
}


// /**
//  * ========================================================================================
//  * MASTER LECTURE: INTERNAL ARCHITECTURE OF java.lang.Integer
//  * ========================================================================================
//  * CORE OBJECTIVE: 
//  * To deconstruct the exact source code logic of the Integer wrapper class, revealing 
//  * how it enforces immutability, handles boxing/unboxing, and implements the JVM's 
//  * silent memory optimization (The Cache).
//  *
//  * FIRST PRINCIPLES: 
//  * This class exists solely to wrap a 4-byte primitive `int` inside a 16-byte Heap 
//  * Object, allowing it to bypass Java's Type Erasure constraints for Generics.
//  * ========================================================================================
//  */
// public final class Integer extends Number implements Comparable<Integer> {
    
//     /**
//      * 1. IMMUTABILITY & THE RAW PAYLOAD
//      * ------------------------------------------------------------------------------------
//      * DEEP MECHANICS: The primitive value is hidden and finalized. 
//      * Because there are no "setter" methods and the field is `final`, the object is 
//      * inherently thread-safe. Once an Integer object is allocated on the Heap, 
//      * the 4 bytes representing this value can NEVER mutate.
//      */
//     private final int value;

//     /**
//      * 2. THE CONSTRUCTOR (Deprecated)
//      * ------------------------------------------------------------------------------------
//      * COMPILER LOGIC: In modern Java (9+), this is explicitly deprecated. 
//      * Forcing developers to use `Integer.valueOf()` guarantees that the JVM has a 
//      * chance to intercept the creation and return a cached pointer instead of 
//      * wasting 16 bytes on a new Heap allocation.
//      */
//     public Integer(int value) {
//         this.value = value;
//     }

//     /**
//      * 3. UNBOXING MECHANISM
//      * ------------------------------------------------------------------------------------
//      * COMPILER LOGIC: When you write `int x = new Integer(5);`, the compiler secretly 
//      * translates it to `int x = new Integer(5).intValue();`. This method is the bridge 
//      * back to the raw, CPU-efficient primitive.
//      */
//     public int intValue() {
//         return value;
//     }

//     /**
//      * 4. THE CACHE (The JVM's Secret Memory Optimizer)
//      * ------------------------------------------------------------------------------------
//      * DEEP MECHANICS: A private static nested class. Because it is static, it is loaded 
//      * into the JVM Metaspace exactly ONCE during the classloading phase of `Integer`.
//      * * SPACE COMPLEXITY: O(N) where N is 256. 
//      * * ASCII MEMORY DIAGRAM: THE CACHE UPON JVM STARTUP
//      * +-----------------------------------------------------------------------+
//      * | HEAP MEMORY: IntegerCache.cache (Array Object)                        |
//      * +-----------------------------------------------------------------------+
//      * | Index 0   (Value -128) -----> [Header: 12B | value: -128 | Pad: 0B]   |
//      * | Index 1   (Value -127) -----> [Header: 12B | value: -127 | Pad: 0B]   |
//      * | ...                                                                   |
//      * | Index 128 (Value 0) --------> [Header: 12B | value: 0    | Pad: 0B]   |
//      * | ...                                                                   |
//      * | Index 255 (Value 127) ------> [Header: 12B | value: 127  | Pad: 0B]   |
//      * +-----------------------------------------------------------------------+
//      */
//     private static class IntegerCache {
//         static final int low = -128;
//         static final int high = 127;
//         static final Integer[] cache; // Pre-instantiated Array of reference pointers

//         static {
//             // When the Integer class is loaded, immediately loop from -128 to 127 
//             // and fill this array with pre-made, immutable Integer objects.
//             cache = new Integer[(high - low) + 1];
//             int j = low;
//             for(int k = 0; k < cache.length; k++) {
//                 cache[k] = new Integer(j++); // Fills the heap diagram shown above
//             }
//         }
//     }

//     /**
//      * 5. AUTOBOXING CONTROLLER
//      * ------------------------------------------------------------------------------------
//      * COMPILER LOGIC: When you write `Integer x = 10;`, the compiler injects a call 
//      * to `Integer.valueOf(10)`. 
//      * * TIME COMPLEXITY: O(1) constant time lookup via array index math.
//      */
//     public static Integer valueOf(int i) {
        
//         // STEP 1: Check if the requested primitive falls within the cached range.
//         if (i >= IntegerCache.low && i <= IntegerCache.high) {
            
//             // STEP 2: Pointer Math. If i is 10, index = 10 - (-128) = 138.
//             // Return the memory address pointer of the ALREADY EXISTING object 
//             // from the static cache array. No 'new' keyword is executed!
//             return IntegerCache.cache[i + (-IntegerCache.low)];
//         }
        
//         // STEP 3: If outside the cache range (e.g., 500), suffer the performance 
//         // penalty and allocate a brand new 16-byte Object on the Heap.
//         return new Integer(i);
//     }
// }
