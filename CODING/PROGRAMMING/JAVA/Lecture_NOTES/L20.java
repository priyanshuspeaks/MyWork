// System (class)
//    |
//    └── out (reference variable inside class)
//            |
//            ▼
//      PrintStream type object (created in heap)
//            |
//            ▼
//      println() method  (defined in PrintStream class)

// Static mthod ya class ko access krne k liye object bnanae ke koi jarurat nhi h to access it jisme wo method ya object h 
// But non static method ya class jiske bhe andar h uska phyle object bnana prega tb he hum uss class ya method tk pahuch payenge.

/**
 * ========================================================================================
 * MASTER LECTURE: DEEP DIVE INTO JAVA I/O MECHANICS (STREAMS, BUFFERS & SCANNERS)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To completely deconstruct Java's Standard I/O system from the ground up. We will 
 * journey from raw Byte Streams (System.in), to manual string construction via loops, 
 * to the evolutionary bridge of Character Streams (InputStreamReader), through 
 * performance optimization (BufferedReader), and finally arrive at the modern Scanner.
 *
 * FIRST PRINCIPLES: WHAT IS A STREAM?
 * ----------------------------------------------------------------------------------------
 * 1. The Pipe Mental Model: A Stream is a continuous, unidirectional flow of data.
 * 2. The Abstract Base Classes: 
 * - `InputStream`: Reads data INTO the program (Stream of Bytes). Contains `read()`.
 * - `OutputStream`: Writes data OUT of the program. Contains `write()`.
 *
 * THE PACKAGE DISTINCTION (CRITICAL CONCEPT):
 * - `java.io.*` (Input/Output): Contains System.in, BufferedReader, InputStreamReader. 
 * These interact directly with OS hardware and CAN FAIL. Hence, they strictly 
 * require `throws IOException` or try/catch blocks.
 * - `java.util.Scanner` (Utility): A modern wrapper class. It handles its own internal 
 * exceptions, so you don't need to throw IOException when using it.
 *
 * ========================================================================================
 * ASCII MEMORY DIAGRAM 1: `System` CLASS OUTPUT ARCHITECTURE
 * ========================================================================================
 * +-------------------------+       +-----------------------------------------+
 * | java.lang.System Class  |       | PrintStream Object (Console Destination)|
 * |-------------------------|       |-----------------------------------------|
 * | static final out ------ | ----> | + print(String s)   (No newline)        |
 * | static final err ------ | ----> | + println(String s) (Appends \n)        |
 * +-------------------------+       | + printf(...)       (Formatted)         |
 * +-----------------------------------------+
 *
 * ASCII MEMORY DIAGRAM 2: THE BUFFERED READER OS-TO-RAM PIPELINE
 * ========================================================================================
 * +----------------+     +-------------------+     +--------------------+     +----------------+
 * | Keyboard (OS)  | --> | System.in         | --> | InputStreamReader  | --> | BufferedReader |
 * | User types "A" |     | (Byte Stream)     |     | (Byte->Char Bridge)|     | (RAM Chunk)    |
 * | "D" "I" "T"... |     | Returns: 65, 68.. |     | Returns: 'A', 'D'  |     | Returns String |
 * +----------------+     +-------------------+     +--------------------+     +----------------+
 *
 * ========================================================================================
 * EXECUTION TRACE & MIND-SHARPENING CODE PROOFS
 * ========================================================================================
 */

// Teacher's explicit import strategy:
import java.io.*; // Imports everything for raw streams (InputStreamReader, BufferedReader, IOException)
import java.util.Scanner; // Utility package, explicitly NOT in java.io

public class L20 {

    // Throws IOException is required for the OS-level stream interactions in Phases 1 & 2.
    public static void main(String[] args) throws IOException {

        System.out.println("==========================================================");
        System.out.println("PHASE 0: OUTPUT STREAMS (System.out vs System.err)");
        System.out.println("==========================================================");
        
        int testAge = -3;
        
        // Teacher's Implementation: Separation of Concerns
        if (testAge < 0) {
            // Sends data to the Error Stream. The OS/IDE flags this differently (often red text).
            System.err.println("ERROR: Invalid Age Detected!"); 
        } else {
            // Sends data to the Standard Output Stream.
            System.out.println("Age is valid.");
        }


        System.out.println("\n==========================================================");
        System.out.println("PHASE 1: THE RAW BYTE STREAM (System.in.read() - Single Byte)");
        System.out.println("==========================================================");
        
        System.out.print("Type the letter 'A' and press Enter: ");
        
        // Execution: Blocks thread until keyboard input is buffered by OS.
        // Deep Mechanic: Reads EXACTLY ONE BYTE. Returns the ASCII integer representation.
        int rawByte = System.in.read(); 
        
        System.out.println("Raw Integer returned by System.in: " + rawByte); // Output: 65
        System.out.println("Manually casted back to char: " + (char) rawByte); // Output: 'A'
        
        // Critical Step: The 'Enter' key (\n) is still sitting in the OS buffer!
        // We must flush/consume it so it doesn't instantly trigger the next phase.
        System.in.read(); 


        System.out.println("\n==========================================================");
        System.out.println("PHASE 1.5: THE MANUAL STRING BUILDER (The while-loop workaround)");
        System.out.println("==========================================================");
        
        System.out.print("Enter your first name (e.g., Aditya): ");
        String manualString = "";
        int c;
        
        // Logical Step: Continuously fetch 1 byte at a time until we hit Line Feed (10 or '\n').
        // CPU Mechanic: Extremely slow. Triggers a hardware OS interrupt for every single character.
        while ((c = System.in.read()) != '\n') {
            manualString = manualString + (char) c; 
        }
        
        System.out.println("Manually constructed string: " + manualString);


        System.out.println("\n==========================================================");
        System.out.println("PHASE 2: BUFFERED READER (The High-Performance Evolution)");
        System.out.println("==========================================================");
        
        // Step 1: The Raw Byte Source (System.in)
        // Step 2: The Bridge (InputStreamReader)
        // Step 3: The Optimizer (BufferedReader)
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Enter your full name: ");
        
        // Execution: Makes ONE OS call, pulls a massive chunk of data into Java RAM, 
        // and reads the whole line instantly. Highly optimized.
        String fullName = br.readLine(); 
        System.out.println("BufferedReader Read: " + fullName);
        
        // Teacher's Limitation Proof: BufferedReader ONLY reads Strings. 
        // To get an integer, we must use the wrapper class parsing mechanism.
        System.out.print("Enter your exact age again for BufferedReader parsing: ");
        int ageFromBuffer = Integer.parseInt(br.readLine());
        System.out.println("Parsed Age: " + ageFromBuffer);


        System.out.println("\n==========================================================");
        System.out.println("PHASE 3: SCANNER CLASS (The Universal Utility Wrapper)");
        System.out.println("==========================================================");
        
        // CONSTRUCTOR PROOFS (Scanner can wrap almost anything):
        
        // 1. Wrapping the Keyboard (System.in)
        Scanner scKeyboard = new Scanner(System.in);
        
        // 2. Wrapping a File (Teacher's explicit example, commented out to prevent execution error without file)
        // Scanner scFile = new Scanner(new File("temp.txt")); 
        
        // 3. Wrapping a raw String (Proves Tokenization behavior)
        String rawData = "Aditya Tandon 28 50000.5 true";
        Scanner scString = new Scanner(rawData);
        
        System.out.println("--- Extracting Tokens from Direct String ---");
        
        // Method 1: next() -> Reads exactly ONE word until the next whitespace (Delimiter).
        String firstName = scString.next(); 
        
        // Method 2: next() again -> Reads the next available word token.
        String lastName = scString.next(); 
        
        // Method 3: nextInt() -> Reads the next token and auto-parses it into an integer.
        int age = scString.nextInt(); 
        
        // Method 4: nextDouble() -> Reads the next token and auto-parses it into a double.
        double salary = scString.nextDouble(); 
        
        // Method 5: nextBoolean() -> Reads "true"/"false" and auto-parses to boolean.
        boolean isEmployed = scString.nextBoolean(); 
        
        System.out.println("First Name : " + firstName);
        System.out.println("Last Name  : " + lastName);
        System.out.println("Age        : " + age);
        System.out.println("Salary     : " + salary);
        System.out.println("Employed?  : " + isEmployed);
        
        // Teacher's Final Conclusion on Performance:
        // Scanner is SLOW because it performs Regex (Regular Expression) matching, 
        // whitespace tokenization, and dynamic type parsing under the hood.
        // BufferedReader is FAST because it directly reads raw characters from a RAM array. 
        // RULE: Use Scanner for standard Enterprise dev. Use BufferedReader for Competitive Programming.
        
        // Always close resources to release OS file/stream handlers and prevent memory leaks.
        scKeyboard.close();
        scString.close();
    }
}