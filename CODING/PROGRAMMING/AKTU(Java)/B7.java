
/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT I / II - BATCH 7 (100% BULLETPROOF EDITION)
 * =======================================================================================================
 * TOPICS COVERED: Nested Classes (Static, Inner, Local, Anonymous), Java I/O Architecture 
 * (Streams, BufferedReader, Scanner), Immutable Classes & Defensive Copying.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: NESTED CLASSES (THE 4 TYPES)
 * -------------------------------------------------------------------------------------------------------
 
/* 
// ⭐️⭐️ Inner Class (Non-static)

// Inner class is connected to an object of Outer class. So first create Outer object:
// It has a hidden reference (`Outer.this`) to the Outer object and can access all private and non-static members of the Outer class directly.

// ✨An instance of Outer and an instance of Inner are two completely separate objects residing at different memory locations in the Heap.

class Outer {
    private int x = 10;

    class Inner {
        void display() {
            System.out.println(x);
        }
    }
}
// ⚡️⚡️
Outer out = new Outer();
Outer.Inner in = out.new Inner();



// ⭐️⭐️ Static Nested Class (Static Inner class)

It can only access static members of the Outer class directly. It is NOT tied to an Outer class object.

class Outer{
    static class Nested {

    }
}

You can create object directly:

Outer.Nested obj = new Outer.Nested();


// ⭐️⭐️Anonymous Class

Runnable r = new Runnable() {
    public void run() {
        System.out.println("Running");
    }
};

// anonymous class creates object instantly without making separate class. Used only once


⭐️ Local Class & Effectively Final]: 
 *  A class declared inside a code block (like a method). 
 * If it accesses local variables from that method, those variables must be `final` or "effectively final" 
 * (never modified). The JVM secretly copies these variables to the Heap to survive the method's termination.


-------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: JAVA I/O MECHANICS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Stream]: A continuous, unidirectional flow of data. An `InputStream` reads data INTO 
 * the program, and an `OutputStream` writes data OUT of the program.
 *
 * [EXAM 10-MARKER: Differentiate between BufferedReader and Scanner]
 * - BufferedReader (`java.io`): Reads raw character streams in large chunks into a RAM buffer. It is 
 *   extremely fast but only reads Strings. It is Synchronized (thread-safe) and throws `IOException`.
 *   Take input from keyboard, file and network as well.
 * 
 * - Scanner (`java.util`): A modern utility wrapper. It is slower because it parses data dynamically 
 *   using Regular Expressions (Regex) and tokenizes input (e.g., `nextInt()`, `nextDouble()`). It hides 
 *   IOExceptions natively and is not thread safe.
 * 
 
// ⭐️⚡️BUFFERED READER EXECUTION:

BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
System.out.print("Enter your name for BufferedReader: ");
String input = br.readLine();

// ⭐️⚡️ SCANNER EXECUTION

Scanner sc = new Scanner(System.in);
System.out.print("Enter your age for Scanner: ");
int age = sc.nextInt(); // Scans and parses to int instantly

*/


import java.io.*; // Required for Scanner
import java.util.Scanner;         // Required for BufferedReader and IOException

public class B7 {
    public static void main(String[] args) throws IOException {
        
        // --- METHOD 1: Using Scanner (No 'throws' required) ---
        Scanner sc = new Scanner(System.in);
        System.out.print("Scanner - Enter your name: ");
        String name1 = sc.nextLine();
        System.out.println("Hello, " + name1);

        // --- METHOD 2: Using BufferedReader (Requires 'throws IOException') ---
        // Setup: Stream -> Bridge (Reader) -> Buffer
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("BufferedReader - Enter your name: ");
        String name2 = br.readLine(); // Reads the whole line
        System.out.println("Welcome, " + name2);
    }
}


/* 

// ⭐️✨ Common Scanner Methods:

sc.next(): Reads a single word (stops at space).
sc.nextLine(): Reads a whole line (including spaces).
sc.nextInt() / sc.nextLong(): For whole numbers.
sc.nextFloat() / sc.nextDouble(): For decimal numbers.
sc.nextBoolean(): For true or false.


// ⭐️✨ The BufferedReader Difference:

BufferedReader only has readLine(). To read any other type, you must use Wrapper Class Parsing:
Integer: Integer.parseInt(br.readLine())
Double: Double.parseDouble(br.readLine())
Float: Float.parseFloat(br.readLine())



👀⭐️ NOTE: Whenever you take input using scanner and first you take integer as input than just after if you 
take string as input it will not read the string as it read the previous Enter you pressed and therefore stops.

To avoid this:

System.out.print("Enter Age: ");
int age = Integer.parseInt(sc.nextLine()); // Reads the number AND the newline

System.out.print("Enter Name: ");
String name = sc.nextLine(); // No leftovers to skip!


*/




























































































































































// /* 

// * [EXAM 10-MARKER: Differentiate between Static Nested Class and Inner Class]
//  * 1. Static Nested Class: Marked with `static`. It acts like a normal top-level class but is packaged 
//  *    inside another class. It is NOT tied to an Outer class object. It can only access static members 
//  *    of the Outer class directly. 
//  *    - Instantiation: `Outer.Nested obj = new Outer.Nested();`
//  * 2. Inner Class (Non-Static): Strictly tied to a specific INSTANCE (object) of the Outer class. 
//  *    It has a hidden reference (`Outer.this`) to the Outer object and can access all private and 
//  *    non-static members of the Outer class directly.
//  *    - Instantiation: `Outer out = new Outer(); Outer.Inner in = out.new Inner();`
//  * 
//  * [EXAM 2-MARKER: Anonymous Class]: A nested class without a name that is instantiated exactly once. 
//  * It is used primarily to instantiate an interface or override a parent class method on the fly. 
//  * Because it has no name, it CANNOT have a constructor.
//  *
//  * [EXAM 2-MARKER: Local Class & Effectively Final]: A class declared inside a code block (like a method). 
//  * If it accesses local variables from that method, those variables must be `final` or "effectively final" 
//  * (never modified). The JVM secretly copies these variables to the Heap to survive the method's termination.
//  *
//  * -------------------------------------------------------------------------------------------------------
//  * THEORY BLOCK 2: JAVA I/O MECHANICS
//  * -------------------------------------------------------------------------------------------------------
//  * [EXAM 2-MARKER: Stream]: A continuous, unidirectional flow of data. An `InputStream` reads data INTO 
//  * the program, and an `OutputStream` writes data OUT of the program.
//  *
//  * [EXAM 10-MARKER: Differentiate between BufferedReader and Scanner]
//  * - BufferedReader (`java.io`): Reads raw character streams in large chunks into a RAM buffer. It is 
//  *   extremely fast but only reads Strings. It is Synchronized (thread-safe) and throws `IOException`.
//  * - Scanner (`java.util`): A modern utility wrapper. It is slower because it parses data dynamically 
//  *   using Regular Expressions (Regex) and tokenizes input (e.g., `nextInt()`, `nextDouble()`). It hides 
//  *   IOExceptions natively.
//  * 
//  * ASCII VISUALIZATION: THE BUFFERED READER OS-TO-RAM PIPELINE
//  * [Keyboard] -> [System.in (Byte Stream)] -> [InputStreamReader (Bridge)] -> [BufferedReader (RAM Chunk)]
//  *
//  * -------------------------------------------------------------------------------------------------------
//  * THEORY BLOCK 3: IMMUTABLE CLASSES & DEFENSIVE COPYING (HIGHLY TESTED)
//  * -------------------------------------------------------------------------------------------------------
//  * [EXAM 2-MARKER: Immutable Class]: A class whose state (data) cannot be modified after it is created. 
//  * E.g., Java's `String` class. They are natively Thread-Safe.
//  * 
//  * [EXAM 10-MARKER: Steps to create a Custom Immutable Class]:
//  * 1. Mark the class as `final` so it cannot be inherited/overridden.
//  * 2. Mark all instance variables as `private` and `final`.
//  * 3. Provide NO setter methods.
//  * 4. Initialize all variables solely via the constructor.
//  * 5. [CRITICAL] Defensive Copying: If the class holds a reference to a mutable object (like an Array 
//  *    or a custom object), DO NOT assign the reference directly in the constructor or return it in the 
//  *    getter. Create a DEEP COPY (a brand new object in the Heap) to isolate the internal memory.
//  */

// import java.io.*;
// import java.util.Scanner;

// // ===============================================================================================
// // EXAM CODE: NESTED CLASSES
// // ===============================================================================================
// class Outer {
//     private int x = 10;

//     class Inner {
//         void display() {
//             System.out.println("Inner accessing Outer's private data: " + x);
//         }
//     }
// }

// // ===============================================================================================
// // EXAM CODE: THE IMMUTABLE CLASS PATTERN (DEFENSIVE COPYING)
// // ===============================================================================================
// class MutableEngine {
//     int horsepower;
//     MutableEngine(int hp) { this.horsepower = hp; }
// }

// final class ImmutableCar {
//     private final String model;
//     private final MutableEngine engine;

//     // Defensive Copying in Constructor
//     ImmutableCar(String model, MutableEngine externalEngine) {
//         this.model = model;
//         // DO NOT DO: this.engine = externalEngine; (This is a shallow copy vulnerability)
//         this.engine = new MutableEngine(externalEngine.horsepower); // DEEP COPY
//     }

//     // Defensive Copying in Getter
//     MutableEngine getEngine() {
//         // DO NOT DO: return this.engine;
//         return new MutableEngine(this.engine.horsepower); // Returns an isolated clone
//     }
// }

// public class B7 {

//     public static void main(String[] args) throws IOException {
        
//         System.out.println("=== EXECUTING ADVANCED OOP & I/O ===");

//         // 1. INNER CLASS EXECUTION
//         Outer out = new Outer();
//         Outer.Inner in = out.new Inner(); // Instantiation requires Outer object
//         in.display();

//         // 2. ANONYMOUS CLASS EXECUTION
//         Runnable r = new Runnable() {
//             @Override
//             public void run() {
//                 System.out.println("Anonymous interface implementation running.");
//             }
//         };
//         r.run();

//         // 3. BUFFERED READER EXECUTION
//         // The bridge from Raw Bytes to Characters to Buffered Strings
//         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//         System.out.print("Enter your name for BufferedReader: ");
//         // String input = br.readLine(); // Uncomment to test

//         // 4. SCANNER EXECUTION
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter your age for Scanner: ");
//         // int age = sc.nextInt(); // Scans and parses to int instantly
        
//         // 5. IMMUTABILITY PROOF
//         MutableEngine rawEngine = new MutableEngine(500);
//         ImmutableCar myCar = new ImmutableCar("Mustang", rawEngine);
        
//         // Hacking Attempt: Modifying the external reference
//         rawEngine.horsepower = 900; 
        
//         // Output remains 500. The internal engine was deeply copied and memory-isolated!
//         System.out.println("Immutable Car HP remains safe: " + myCar.getEngine().horsepower);
//     }
// }

