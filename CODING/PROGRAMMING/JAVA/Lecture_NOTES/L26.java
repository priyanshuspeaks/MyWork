/**
 * ========================================================================================
 * MASTER LECTURE: STRINGS PART 2 (CONSTRUCTORS, THE ARSENAL & DEEP INTERNALS)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To master the exact ways Strings can be constructed, execute the complete categorized 
 * dictionary of String operations, and completely deconstruct the JVM mechanics of 
 * `StringBuilder` (including its hidden parent class, dynamic array math, and thread safety).
 *
 * ========================================================================================
 * VISUALIZATION 1: THE INVISIBLE BUILDER HIERARCHY
 * ========================================================================================
 * You don't just use `StringBuilder`. Under the hood, Java relies on an invisible parent 
 * class to share the core logic between Builder and Buffer to avoid writing code twice.
 *
 *                  [ AbstractStringBuilder ]  <-- The hidden parent class!
 *                      /                 \
 *         [ StringBuilder ]          [ StringBuffer ]
 *       (Fast, Not Thread-Safe)    (Slow, Thread-Safe / Synchronized)
 *
 * DEEP MECHANIC: What is actually inside `AbstractStringBuilder`?
 * 1. `byte[] value`: The internal array that physically stores the characters.
 * 2. `int count`: Tracks the EXACT number of slots currently filled with characters.
 *
 * DIFFERENCE BETWEEN LENGTH AND CAPACITY (Crucial Distinction):
 * - `length()`   = The `count` variable. (How many actual letters have been typed).
 * - `capacity()` = The `value.length` variable. (The total size of the physical array in RAM).
 *
 * THE DYNAMIC RESIZING MATH:
 * When `count` reaches `capacity`, the array is completely full. The JVM must physically 
 * build a brand new array using this exact formula:
 * -> New Capacity = (Old Capacity * 2) + 2
 * 
 * 1. Default Capacity Formula: Initial String length + 16 empty slots.
 * -> "Java" is 4. Total array size = 20.
 *
 * STACK            HEAP: [StringBuilder Object] 
 * [sb] ----------> [ J, a, v, a, _, _, _, _, _, _, _, _, _, _, _, _, _, _, _, _ ]
 * Variables: count = 4 (used slots), capacity = 20 (total slots)
 *
 * 2. The Resizing Math: What if you keep appending and fill all 20 slots?
 * The JVM creates a brand new array using this exact formula: `(Old Capacity * 2) + 2`
 * New Array Size = (20 * 2) + 2 = 42 slots. It copies the old data over and deletes the old array.
 *
 * ========================================================================================
 * VISUALIZATION 2: THE "BLANK" vs "EMPTY" INTERVIEW TRAP
 * ========================================================================================
 * `String s = "     ";` (5 spaces)
 * - `s.isEmpty()` -> FALSE. (It looks at the physical length. Length is 5, not 0).
 * - `s.isBlank()` -> TRUE. (Java 11 feature. It ignores white-spaces and sees no actual text).
 *
 * ========================================================================================
 * UNIFIED EXECUTION TRACE & MASTERCLASS
 * ========================================================================================
 */

public class L26 {

    public static void main(String[] args) {

        System.out.println("==========================================================");
        System.out.println("PHASE 0: STRING CONSTRUCTOR OVERLOADING");
        System.out.println("==========================================================");
        // Constructor overloading lets you directly convert any raw format into a secure, 
        // immutable String in exactly one step.
        
        // 1. Empty Constructor: Creates a blank string "" in the Heap.
        String c1 = new String(); 
        
        // 2. String Constructor: Copies an existing literal into a NEW Heap object.
        String c2 = new String("Hello"); 
        
        // 3. Char Array Constructor: Converts raw characters into a String.
        char[] letters = {'A', 'd', 'i', 't', 'y', 'a', ' ', 'T', 'a', 'n'};
        String c3 = new String(letters); 
        
        // 3b. Char Array Sub-setter (Array, Offset, Count):
        // Offset = 0 (Start at index 0). Count = 6 (Take 6 characters).
        String c3Subset = new String(letters, 0, 6); 
        System.out.println("Extracted from char[]: " + c3Subset); // Output: Aditya
        
        // 4. Byte Array Constructor: Converts raw ASCII/Unicode numbers into characters.
        byte[] asciiBytes = {65, 66, 67}; // 65='A', 66='B', 67='C'
        String c4 = new String(asciiBytes); 
        System.out.println("Converted from byte[]: " + c4); // Output: ABC
        
        // 5 & 6. Builder/Buffer Constructors: Converts Mutable buffers back into Immutable Strings.
        StringBuilder activeBuffer = new StringBuilder("DynamicText");
        String c5 = new String(activeBuffer);


        System.out.println("\n==========================================================");
        System.out.println("CATEGORY 1: LENGTH / EMPTINESS");
        System.out.println("==========================================================");
        String str = "  Aditya  ";
        String blankStr = "   ";

        // 1. length(): Returns total characters (including spaces). 
        System.out.println("length(): " + str.length()); // Output: 10
        
        // 2. isEmpty(): TRUE only if length is EXACTLY 0.
        System.out.println("isEmpty() on blankStr: " + blankStr.isEmpty()); // FALSE (Length is 3)
        
        // 3. isBlank() (Java 11+): TRUE if string is empty OR contains ONLY white-spaces.
        System.out.println("isBlank() on blankStr: " + blankStr.isBlank()); // TRUE


        System.out.println("\n==========================================================");
        System.out.println("CATEGORY 2: CHARACTER ACCESS");
        System.out.println("==========================================================");
        String name = "Aditya";
        
        // 1. charAt(int): Grabs the exact character at the 0-based index.
        System.out.println("charAt(2): " + name.charAt(2)); // Output: 'i'
        
        // 2. toCharArray(): Breaks the immutable string back into a mutable raw char array.
        char[] charArray = name.toCharArray();
        System.out.println("toCharArray() first letter: " + charArray[0]); // Output: 'A'


        System.out.println("\n==========================================================");
        System.out.println("CATEGORY 3: COMPARISON");
        System.out.println("==========================================================");
        String cA = "JAVA";
        String cB = "java";
        
        // 1. equals(): Strict Heap value comparison (case-sensitive).
        System.out.println("equals(): " + cA.equals(cB)); // FALSE
        
        // 2. equalsIgnoreCase(): Ignores capital/lowercase differences.
        System.out.println("equalsIgnoreCase(): " + cA.equalsIgnoreCase(cB)); // TRUE
        
        // 3. compareTo(): Lexicographical (Dictionary) math. Returns 0 if identical.
        System.out.println("compareTo('A', 'B'): " + "A".compareTo("B")); // Output: -1


        System.out.println("\n==========================================================");
        System.out.println("CATEGORY 4: SEARCHING");
        System.out.println("==========================================================");
        String sentence = "Code Army Army";
        
        // 1. contains(): Checks if the exact substring exists inside.
        System.out.println("contains('Army'): " + sentence.contains("Army")); // TRUE
        
        // 2. indexOf(): Finds the FIRST occurrence. Returns -1 if not found.
        System.out.println("indexOf('Army'): " + sentence.indexOf("Army")); // Output: 5
        
        // 3. lastIndexOf(): Scans backwards to find the LAST occurrence.
        System.out.println("lastIndexOf('Army'): " + sentence.lastIndexOf("Army")); // Output: 10
        
        // 4 & 5. startsWith() / endsWith(): Checks exact prefixes and suffixes.
        System.out.println("startsWith('Code'): " + sentence.startsWith("Code")); // TRUE


        System.out.println("\n==========================================================");
        System.out.println("CATEGORY 5: EXTRACTION / TRANSFORMATION (Creates NEW Objects!)");
        System.out.println("==========================================================");
        String raw = "  Hello World  ";
        
        // 1. substring(): TRAP - Start index is INCLUSIVE, End index is EXCLUSIVE.
        System.out.println("substring(2, 7): '" + raw.substring(2, 7) + "'"); // Output: 'Hello'
        
        // 2 & 3. toUpperCase() / toLowerCase():
        System.out.println("toUpperCase(): " + raw.toUpperCase()); 
        
        // 4. trim(): Removes basic leading/trailing spaces.
        System.out.println("trim(): '" + raw.trim() + "'"); // Output: 'Hello World'
        
        // 5. strip(): Modern trim(). Unicode-aware (removes complex foreign space characters).
        System.out.println("strip(): '" + raw.strip() + "'");
        
        // 6. repeat(): Repeats the string N times.
        System.out.println("repeat(3): " + "Ha".repeat(3)); // Output: HaHaHa
        
        // 7 & 8. replace() / replaceAll():
        // replace() swaps exact chars/strings. replaceAll() uses Regex (complex patterns).
        System.out.println("replace('o', '0'): " + "Hello".replace('o', '0')); // Hell0
        
        // 9. split(): Chops a string into an Array based on a delimiter.
        String[] parts = "A-B-C".split("-"); 
        
        // 10. join(): STATIC METHOD. Glues an array together with a delimiter.
        System.out.println("join(): " + String.join(" -> ", parts)); // Output: A -> B -> C


        System.out.println("\n==========================================================");
        System.out.println("CATEGORY 6: CONVERSION & CATEGORY 7: ADVANCE");
        System.out.println("==========================================================");
        // 1. valueOf(): STATIC METHOD. Converts primitives (int, boolean) to Strings safely.
        System.out.println("valueOf(100): " + String.valueOf(100));
        
        // 2. getBytes(): Breaks the string into a raw byte array.
        byte[] bytes = "ABC".getBytes();
        System.out.println("getBytes() [0]: " + bytes[0]); // Output: 65
        
        // 3. format(): STATIC METHOD. Injects variables neatly without ugly + concatenation.
        String my_name = "Priyanshu";
        String formatted = String.format("%s -> Score: %d, Grade: %s", my_name,95, "A");
        System.out.println("format(): " + formatted);

        // 4. intern(): Forces a Heap string into the String Pool, returning the Pool address.
        String heapStr = new String("InternMe");
        String poolStr = heapStr.intern();


        System.out.println("\n==========================================================");
        System.out.println("PHASE 8: STRING-BUILDER (Constructors & Deep Internals)");
        System.out.println("==========================================================");
        
        // Constructor 1: Empty -> Capacity = 16
        StringBuilder sbEmpty = new StringBuilder(); 
        
        // Constructor 2: Explicit Capacity -> Highly optimized to avoid CPU resizing cycles.
        StringBuilder sbExplicit = new StringBuilder(50); 
        
        // Constructor 3: String -> Capacity = String Length (4) + 16 = 20.
        StringBuilder sb = new StringBuilder("Java"); 
        System.out.println("Initial Capacity: " + sb.capacity()); // 20


        System.out.println("\n==========================================================");
        System.out.println("PHASE 9: MUTABILITY & CAPACITY CONTROLS");
        System.out.println("==========================================================");
        
        sb.append(" Backend"); 
        sb.insert(4, " is"); 
        sb.delete(0, 5);     // Deletes "Java "
        sb.deleteCharAt(2);  // Precision deletion
        sb.replace(0, 2, "C"); // Replaces "is" with "C"
        sb.setCharAt(0, 'M');  // Overwrites instantly (Ultra-fast)
        sb.reverse();          // Flips array in-place
        
        System.out.println("StringBuilder Result: " + sb);
        
        // MANUAL MEMORY CONTROLS:
        StringBuilder memSb = new StringBuilder();
        
        // ensureCapacity(): Forces the JVM to guarantee a minimum array size instantly, 
        // bypassing the slow (Old * 2) + 2 formula.
        memSb.ensureCapacity(100); 
        
        memSb.append("Data"); // Used 4 slots. 96 slots are wasted RAM.
        
        // trimToSize(): Destroys unused array slots. Massive memory saver.
        memSb.trimToSize(); 
        System.out.println("Capacity after trimToSize(): " + memSb.capacity()); // Output: 4


        System.out.println("\n==========================================================");
        System.out.println("PHASE 10: THE MISSING METHODS & THREADING TRAPS");
        System.out.println("==========================================================");
        
        // NOTE: Any of the Transformation methods or Comparion methods are not applicable for String Builder / String Buffer

        // TRAP 1: Missing Extractors
        // StringBuilder does NOT have `toUpperCase()`, `toLowerCase()`, or `split()`.
        // To use them, you MUST convert it back to an immutable String first:
        System.out.println("Converted & Uppercased: " + memSb.toString().toUpperCase()); // "DATA"

        // TRAP 2: The `.equals()` Method
        // StringBuilder NEVER overrode `.equals()`. It checks memory pointer (`==`) means reference, NOT text.
        StringBuilder sbA = new StringBuilder("Java");
        StringBuilder sbB = new StringBuilder("Java");
        System.out.println("sbA.equals(sbB) : " + sbA.equals(sbB)); // Output: FALSE!
        // You MUST do: `sb1.toString().equals(sb2.toString())`!    // for comparing the text (not reference) (as it converts into imputable string now string .equals method can overide it)
        System.out.println("Fixed comparison : " + sbA.toString().equals(sbB.toString())); // TRUE
        

        // TRAP 3: StringBuffer vs StringBuilder
        // Imagine Thread 1 and Thread 2 hit `sb.append("A")` at the exact same millisecond. 
        // One letter might overwrite the other (Race Condition).
        // `StringBuffer` fixes this by making every method `synchronized` (Thread-Safe locks).
        // Reality: Locks make `StringBuffer` EXTREMELY SLOW. Modern backend systems use 
        // `StringBuilder` 99% of the time for pure speed, handling locks manually if needed.
    }
}