/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT II/III - BATCH 9 (100% BULLETPROOF EDITION)
 * =======================================================================================================
 * TOPICS COVERED: String Immutability, String Pool vs Heap, Compile-Time vs Run-Time Concatenation, 
 * StringBuilder vs StringBuffer, Generics (<T>), Type Safety, and Bounded Types.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: STRINGS & THE MEMORY POOL (HIGHLY TESTED)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: String Immutability]: In Java, Strings are 100% immutable. Once created, their actual 
 * data in memory can NEVER be changed. This guarantees Security (preventing hacking of database URLs/passwords) 
 * and ensures safe hashing in Data Structures like HashMap.
 * 
 * [EXAM 10-MARKER: String Pool vs Normal Heap Memory] 
 * Java optimizes memory by caching hardcoded Strings in a special Heap area called the "String Pool".
 * 1. The Literal Way (`String s1 = "Java";`): The JVM checks the Pool. If "Java" exists, it points `s1` 
 *    to it. If not, it creates it. (Highly optimized, reuses memory).
 * 2. The `new` Keyword (`String s2 = new String("Java");`): Explicitly forces the JVM to bypass the 
 *    Pool's reuse logic and allocate a BRAND NEW, isolated object in the Normal Heap.
 * 
 * -> Compile-Time vs Run-Time Concatenation Trap:
 *    - `String s = "JA" + "VA";` -> Hardcoded literals. Merged by the Compiler at compile-time and 
 *      placed directly into the String Pool.
 *    - `String a = "JA"; String s = a + "VA";` -> Variable math. Because `a` can theoretically change, 
 *      the compiler defers this to Run-Time. Run-time String math is ALWAYS placed in the Normal Heap.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: STRING BUILDER & BUFFER MECHANICS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Differentiate between String, StringBuilder, and StringBuffer]
 * 1. String: Immutable. Modifying it inside a loop creates thousands of abandoned objects, crashing RAM.
 * 2. StringBuilder: Mutable. Extremely fast. Modifies the internal character array directly. However, 
 *    it is NOT Thread-Safe (leads to race conditions in multi-threading).
 * 3. StringBuffer: Mutable. Thread-Safe. Every method is `synchronized` (locked), preventing race 
 *    conditions but making it extremely SLOW.
 * 
 * [EXAM 2-MARKER: Capacity vs Length]: 
 * - `length()`: The exact number of characters currently typed.
 * - `capacity()`: The total physical size of the internal array in RAM. 
 * -> Dynamic Resizing Math: When a StringBuilder gets full, the JVM creates a new array using the 
 *    exact formula: `New Capacity = (Old Capacity * 2) + 2`.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: GENERICS & TYPE SAFETY
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Generics]: Generics allow you to pass Data Types (like `Integer` or `String`) as 
 * parameters using the `<T>` placeholder. The primary goal is to shift type-checking from Run-Time 
 * (where `ClassCastException` crashes the app) to Compile-Time (where the IDE catches the error instantly).
 *
 * [EXAM 10-MARKER: Bounded Generics & Intersection Types] 
 * You can restrict a Generic placeholder so it only accepts specific family types.
 * - Simple Bound (`<T extends Number>`): The Box will only accept subclasses of `Number` (Integer, Double).
 * - Multiple Bounds / Intersection (`<T extends Animal & Swimmable & Flyable>`): You can force a Generic 
 *   to inherit from 1 Class AND multiple Interfaces. 
 *   * Exam Rule: The Class name MUST be listed first, followed by `&` and the interfaces.
 */

// ===============================================================================================
// EXAM CODE: STRING POOL VS HEAP & IMMUTABILITY
// ===============================================================================================
class StringMechanics {
    static void testPool() {
        String s1 = "Hello"; // Pool
        String s2 = "Hello"; // Pool (Reused)
        String s3 = new String("Hello"); // Normal Heap (Forced)

        System.out.println("s1 == s2 (Literal reuse): " + (s1 == s2)); // TRUE
        System.out.println("s1 == s3 (Pool vs Heap): " + (s1 == s3));  // FALSE
        System.out.println("s1.equals(s3) (Data check): " + s1.equals(s3)); // TRUE
    }
}

// ===============================================================================================
// EXAM CODE: GENERICS & BOUNDED TYPES
// ===============================================================================================
// 1. A standard Generic Class
class Box<T> {
    private T value;
    Box(T value) { this.value = value; }
    T getValue() { return value; }
}

// 2. A Bounded Generic Class (Only accepts Numbers)
class MathBox<T extends Number> {
    private T num;
    MathBox(T num) { this.num = num; }
    
    double getDouble() { 
        return num.doubleValue(); // Safe because T is mathematically guaranteed to be a Number
        // doubleValue() purpose is to convert any numeric wrapper object (like Integer, Float, Long, Short, Byte) into a primitive double.
    }
}

// AktuUnitTwoStringsAndGenerics
public class B9 {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING STRINGS, BUILDERS & GENERICS ===");

        // 1. STRING POOL EXECUTION
        StringMechanics.testPool();

        // 2. STRINGBUILDER CAPACITY EXECUTION
        StringBuilder sb = new StringBuilder("Java"); 
        // Initial Capacity = length (4) + 16 empty slots = 20
        System.out.println("\nInitial Capacity: " + sb.capacity()); 
        sb.append(" Backend Architecture"); 
        // Array was filled! JVM calculated: (20 * 2) + 2 = 42 slots.
        System.out.println("Resized Capacity: " + sb.capacity()); 

        // 3. GENERICS TYPE SAFETY EXECUTION
        Box<String> stringBox = new Box<>("Secure Data");
        // int x = (int) stringBox.getValue(); // COMPILE-TIME ERROR: Prevents ClassCastException!
        System.out.println("\nGeneric Value: " + stringBox.getValue());

        MathBox<Integer> intBox = new MathBox<>(99);
        // MathBox<String> strBox = new MathBox<>("Error"); // COMPILE-TIME ERROR: Violates boundary!
        System.out.println("Bounded Math: " + intBox.getDouble());
    }
}