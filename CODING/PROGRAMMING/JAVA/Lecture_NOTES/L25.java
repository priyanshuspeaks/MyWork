/**
 * ========================================================================================
 * MASTER LECTURE: JAVA STRINGS (POOL, IMMUTABILITY, AND DEEP INTERNALS)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To completely deconstruct the Java `String` class. We will move away from treating 
 * Strings as basic text and explore them as highly optimized, immutable, non-primitive 
 * data structures. We will uncover the JVM's "String Pool," the compile-time vs. run-time 
 * execution traps, and the massive internal memory upgrade introduced in Java 9.
 *
 * FIRST PRINCIPLES: WHY NOT JUST USE A CHARACTER ARRAY? (`char[]`)
 * ----------------------------------------------------------------------------------------
 * Underneath the hood, a String is just a sequence of characters. 
 * So why did Java create a whole separate `String` class? 
 * - Abstraction & Superpowers: If we only used `char[]`, we would have to manually write 
 * complex `for` loops every time we wanted to compare two names, merge them, or extract 
 * a substring. The `String` class acts as a powerful "wrapper" that provides built-in 
 * algorithms (methods) to do this instantly.
 *
 * ========================================================================================
 * CONCEPT 1: IMMUTABILITY (The Unbreakable Rule)
 * ========================================================================================
 * A Java String is 100% Immutable. Once a String object is created in memory, its 
 * actual contents can NEVER be changed.
 *
 * WHY DID JAVA DESIGNERS DO THIS? (Highly tested concept)
 * 1. Security: Strings store database URLs, usernames, and passwords. If a malicious 
 * piece of code could secretly change the internal text of a String reference, the entire 
 * application could be hacked.
 * 2. Hashing (Data Structures): HashMaps and HashSets rely on the "Hash Code" of an object 
 * never changing. If a String mutated, its locker ID (Hash Code) would change, and the 
 * HashMap would instantly break and lose the data.
 *
 * ========================================================================================
 * CONCEPT 2: STRING POOL vs. HEAP MEMORY (Literal vs `new` Keyword)
 * ========================================================================================
 * Because Strings are used millions of times in an app, creating a brand-new object 
 * every single time would crash the RAM. Java invented the "String Pool" to reuse them.
 *
 * * THE TWO WAYS TO CREATE A STRING:
 * * 1. The Literal Way: `String s1 = "Hello";`
 * - Mechanic: The JVM checks a special area in the Heap called the "String Pool".
 * - If "Hello" exists? It just points `s1` to the existing object.
 * - If not? It creates "Hello" in the Pool. (Highly optimized, saves memory).
 *
 * 2. The `new` Operator Way: `String s2 = new String("Hello");`
 * - Mechanic: The `new` keyword explicitly forces the JVM to create a BRAND NEW, isolated 
 * object in the normal Heap memory, completely bypassing the Pool's reuse logic.
 *
 * ASCII MEMORY DIAGRAM: Literal vs New Operator
 * +--------------------+           +---------------------------------------------+
 * | STACK MEMORY       |           | HEAP MEMORY                                 |
 * |--------------------|           |                                             |
 * | reference 's1'     | --------> | [String Pool Region]                        |
 * | reference 's2'     | --------> | --> { Object 1: "Hello" }                   |
 * |                    |           |                                             |
 * | reference 's3'     | ----+     | [Normal Heap Region]                        |
 * +--------------------+     +---> | --> { Object 2: "Hello" }  (Forced by `new`)|
 * +---------------------------------------------+
 * Logical Proof: `s1 == s2` is TRUE (same physical object). 
 * Logical Proof: `s1 == s3` is FALSE (different physical objects, even if text matches).
 *
 * ========================================================================================
 * CONCEPT 3: COMPILE-TIME vs. RUN-TIME CONSTANTS (The Tricky Interview Trap)
 * ========================================================================================
 * TRAP 1: `String s1 = "JA" + "VA";`
 * - Mindset: Both pieces are "Literals" (hardcoded text). 
 * - Mechanic: The Java Compiler is smart. Before the code even runs, it merges them 
 * into `"JAVA"` and puts it directly into the String Pool.
 *
 * TRAP 2: `String a = "JA"; String s2 = a + "VA";`
 * - Mindset: `a` is a variable. Variables can theoretically change.
 * - Mechanic: The Compiler cannot guarantee what `a` holds until the code is actually 
 * running. Therefore, this calculation happens at Run-Time. 
 * - RULE: Any string calculation that happens at Run-Time is automatically placed in the 
 * Normal Heap, NOT the String Pool.
 *
 * ========================================================================================
 * CONCEPT 4: THE PROBLEM WITH IMMUTABILITY (The Memory Leak)
 * ========================================================================================
 * Imagine a loop:
 * String s = "";
 * for(int i=0; i<5; i++) { s = s + i; }
 * * You might think `s` is just updating. FALSE. 
 * Because Strings are immutable, `s` cannot change. Instead, the JVM creates:
 * "0", then "01", then "012", then "0123", then "01234".
 * It creates 5 separate objects in the Heap, abandoning the old ones to become garbage. 
 * This is why we use `StringBuilder` for loops (to be covered in the next lecture).
 *
 * ========================================================================================
 * CONCEPT 5: INTERNAL ARCHITECTURE (The Java 9 Optimization Masterstroke)
 * ========================================================================================
 * Pre-Java 9: `private final char[] value;`
 * - Flaw: In Java, a `char` takes 2 bytes (to support all world languages - UNICODE). But 95% of 
 * standard code uses basic English/Numbers (ASCII), which only need 1 byte.
 * - Result: Every standard String wasted 50% of its memory. "JAVA" took 8 bytes instead of 4.
 *
 * Java 9+ Upgrade: `private final byte[] value;` and `private final byte coder;`
 * - The fix: Java shifted to a `byte[]` array (1 byte per slot). 
 * - The `coder` flag: A tiny variable acting as a format switch. Its work is to tell compiler either to read 1 or 2 bytes at a time.
 * * If `coder == 0` (Latin-1): Standard English. The JVM reads 1 byte per character.
 * * If `coder == 1` (UTF-16): Complex symbols (like Hindi 'क' or Emojis). The JVM 
 * groups 2 bytes together to read the character (For each character now it reads 2 byte)
 *
 * The Hash Cache Optimization: `private int hash;`
 * - Because Strings never change, their mathematical Hash Code never changes. 
 * - Instead of recalculating the heavy math every time required to calculate hash which a HashMap asks for it,
 *   the String calculates it ONCE, saves it in the `hash` variable, and instantly returns it forever.
 *
 * ========================================================================================
 * EXECUTABLE PROOF & MEMORY TRACE
 * ========================================================================================
 */

public class L25 {

    public static void main(String[] args) {

        System.out.println("==========================================================");
        System.out.println("PHASE 1: STRING POOL vs HEAP MEMORY");
        System.out.println("==========================================================");
        
        // Creates "Hello" in the String Pool
        String s1 = "Hello"; 
        
        // JVM sees "Hello" already exists in the Pool. Points s2 to the exact same object.
        String s2 = "Hello"; 
        
        // Forces a BRAND NEW isolated object in the normal Heap.
        // (Note: It also passes the literal "Hello" to the pool, but s3 points to the Heap object).
        String s3 = new String("Hello"); 

        // Critical Proof: '==' compares physical memory addresses, NOT text.
        System.out.println("s1 == s2 (Literal vs Literal) : " + (s1 == s2)); // TRUE. Same Pool Object.
        System.out.println("s1 == s3 (Literal vs New)     : " + (s1 == s3)); // FALSE. Pool vs Heap.
        
        // To compare the actual text data, we MUST use .equals()
        System.out.println("s1.equals(s3) (Text Data)     : " + s1.equals(s3)); // TRUE.

        // NOTE: 👉 “By default .equals() compares references (in object classes), 
        // but classes like String override it to compare values.”


        System.out.println("\n==========================================================");
        System.out.println("PHASE 2: COMPILE-TIME vs RUN-TIME CONCATENATION");
        System.out.println("==========================================================");

        // ✨ Compile-Time wale string pool m jate h and Run-Time wale Heap m jate h
        // In short agar direct literal likhenge to string Pool m jayega and agar string ko variable se use krke agar
        // calculation (not assignment) hoga (on variables, not literals) to Heap m jayega (as wo dynamiaclly decide ho payega)
        // And new se to Heap m jayege he

        // literals and assignment Compile-time pe and Calculation Run-time pe jate h
        
        // Hardcoded literals. Merged by Compiler before running -> Placed in String Pool.
        String t1 = "JA" + "VA"; 
        
        // Exact literal match. Points to the same Pool object as t1.
        String t2 = "JAVA"; 
        
        // 'a' is a variable. Compiler defers math to Run-Time -> Placed in Normal Heap.
        String a = "JA";
        String t3 = a + "VA"; 

        System.out.println("t1 == t2 (Compile-Time merge) : " + (t1 == t2)); // TRUE. Both in Pool.
        System.out.println("t1 == t3 (Run-Time merge)     : " + (t1 == t3)); // FALSE. Pool vs Heap.

        // NOTE: ALL possible cases and for better understanding it is covered at the bottom of page.


        System.out.println("\n==========================================================");
        System.out.println("PHASE 3: IMMUTABILITY REASSIGNMENT PROOF");
        System.out.println("==========================================================");
        
        String word = "Hello";
        // Attempting to alter the String using a built-in method.
        word.concat(" World"); 
        
        // Deep Mechanic: The concat() method created a completely NEW object "Hello World" 
        // in the memory, but because we didn't reassign the remote control (`word = word.concat(...)`), 
        // that new object is lost, and `word` still points to the original unaltered object.
        System.out.println("Original String after concat() without reassignment: " + word); // Output: Hello
    }
}


// .equals() to waise reference compare krte h but hum usko overide kr skte h jaise ke String class esko overide
// krke value ko compare krwate h na ke reference ko 

// String literals compile time pe ho jate h literal m (in the heap) but new String() se wo runtime pe cretae hote h heap me



// ⭐️⭐️Phase-1 complete Understading And all possible covered cases:

/*
System.out.println("==========================================================");
        System.out.println("CASE 1: COMPILE-TIME CONSTANTS (The + Operator)");
        System.out.println("==========================================================");
        
        // Mechanic: Because both "JA" and "VA" are hardcoded literals, the compiler is smart.
        // It merges them into "JAVA" BEFORE the code even runs, and puts it in the Pool.
        String s1 = "JA" + "VA"; 
        
        // Mechanic: JVM checks the Pool. "JAVA" already exists! s2 simply points to it.
        String s2 = "JAVA"; 

        /* * LIVE MEMORY STATE:
         * [STRING POOL] : { "JAVA" } <-- Both s1 and s2 point here.
         * [NORMAL HEAP] : (Empty)
    
        System.out.println("Case 1 (s1 == s2) : " + (s1 == s2)); // Output: TRUE


        System.out.println("\n==========================================================");
        System.out.println("CASE 2: RUN-TIME CALCULATIONS (Variables)");
        System.out.println("==========================================================");
        
        String s3 = "JA"; // Goes to Pool.
        
        // Mechanic: 's3' is a variable. The compiler cannot guarantee what 's3' holds 
        // until the code is actively running. Any string created at RUN-TIME is forced 
        // into the Normal Heap.
        // Note: The literal "VA" used in this calculation is sent to the Pool independently!
        String s4 = s3 + "VA"; 
        
        String s5 = "JAVA"; // Checks Pool. "JAVA" already exists from Case 1. Points to Pool.

        /* * LIVE MEMORY STATE:
         * [STRING POOL] : { "JAVA", "JA", "VA" } <-- s3 points to "JA", s5 points to "JAVA".
         * [NORMAL HEAP] : { "JAVA" }             <-- s4 points here!
        
        System.out.println("Case 2 (s4 == s5) : " + (s4 == s5)); // Output: FALSE


        System.out.println("\n==========================================================");
        System.out.println("CASE 3: DIRECT ASSIGNMENT (Reference Sharing)");
        System.out.println("==========================================================");
        
        String s6 = "Hello"; 
        
        // Mechanic: No calculation happens here. It is a simple assignment. 
        // Resolved at compile-time. s7 just copies the memory address inside s6.
        String s7 = s6; 

        /* * LIVE MEMORY STATE:
         * [STRING POOL] : { "JAVA", "JA", "VA", "Hello" } <-- s6 and s7 point to "Hello".
         * [NORMAL HEAP] : { "JAVA" }
         
        System.out.println("Case 3 (s6 == s7) : " + (s6 == s7)); // Output: TRUE


        System.out.println("\n==========================================================");
        System.out.println("CASE 4: REASSIGNMENT (The Abandoned Object)");
        System.out.println("==========================================================");
        
        String s8 = "Hello"; // Points to the existing "Hello" in the Pool.
        
        // Mechanic: Strings are IMMUTABLE. Java does not change "Hello" into "World".
        // Instead, it creates a brand new "World" object in the Pool, and s8 abandons 
        // the "Hello" object to point to "World".
        s8 = "World"; 

        /* * LIVE MEMORY STATE:
         * [STRING POOL] : { "JAVA", "JA", "VA", "Hello", "World" } <-- s8 points to "World".
         * (Note: "Hello" is still in the pool, safely waiting. It is never overwritten).

        System.out.println("Case 4 (s8 value) : " + s8); // Output: World


        System.out.println("\n==========================================================");
        System.out.println("CASE 5: THE DUAL CREATION (The `new` Keyword Trap)");
        System.out.println("==========================================================");
        // This is the most famous Java Interview Question.
        
        // Mechanic: When you type `new String("Hello")`, TWO things happen:
        // 1. The literal inside the brackets `"Hello"` is processed FIRST. 
        //    Java places `"Hello"` into the String Pool (if it isn't there already).
        // 2. The `new` keyword executes SECOND. It forces the JVM to create a completely 
        //    isolated clone of that string in the Normal Heap.
        // 3. The reference 's9' points ONLY to the Heap object.
        String s9 = new String("Hello"); 
        
        // Mechanic: Looks in the pool. "Hello" was already placed there by step 1 above!
        String s10 = "Hello"; 

        /* * LIVE MEMORY STATE (Final View):
         * [STRING POOL] : { "JAVA", "JA", "VA", "Hello", "World" } <-- s10 points to "Hello".
         * [NORMAL HEAP] : { "JAVA", "Hello" }                      <-- s9 points to "Hello".
    
        System.out.println("Case 5 (s9 == s10): " + (s9 == s10)); // Output: FALSE
*/