/* ============================================================================
 * LECTURE 3: JAVA VARIABLES, DATA TYPES, IDENTIFIERS & LITERALS
 * ============================================================================
 * * CORE CONCEPTS:
 * 1. Variable: A named container in memory holding a value.
 * 2. Identifier: The name of the variable (e.g., 'firstNumber').
 * 3. Literal: The actual raw data stored (e.g., '10').
 * 4. Statically Typed: You MUST declare
 *  a variable's data type before using it.
 * 5. Keywords: Reserved words (like int, public, class) that cannot be used as names.
 */

public class L3 {

    public static void main(String[] args) {

        // ====================================================================
        // 1. DECLARATION VS DEFINITION
        // ====================================================================
        
        // Declaration: Reserving the container in memory without a value yet.
        int myNumber; 
        
        // Definition (Initialization): Putting a value into that container.
        myNumber = 10; 
        
        // Doing both at the same time:
        int myOtherNumber = 20;


        // ====================================================================
        // 2. PRIMITIVE DATA TYPES: INTEGERS (Whole Numbers)
        // ====================================================================
        
        // byte: 8 bits. Range: -128 to +127.
        byte b = 5;
        
        // short: 16 bits. Range: -32,768 to +32,767.
        short s = 10;
        
        // int: 32 bits. Default integer type. Range: ~ -2.1 Billion to +2.1 Billion.
        int i = 4000;
        
        // long: 64 bits. Used for massive numbers. 
        long l = 10000;


        // ====================================================================
        // 3. PRIMITIVE DATA TYPES: REAL NUMBERS (Floating Point)
        // ====================================================================
        
        // float: 32 bits (Single Precision). 
        // NOTE: You MUST append 'f' or 'F' to the literal, otherwise Java 
        // assumes it is a double, which will cause a compilation error.
        float f = 10.54f; 
        
        // double: 64 bits (Double Precision). Default decimal type.
        // Highly preferred over float in modern hardware and production.
        double d = 23.0987;


        // ====================================================================
        // 4. PRIMITIVE DATA TYPES: CHARACTERS & BOOLEANS
        // ====================================================================
        
        // char: 16 bits. Stores a single Unicode character.
        // MUST use single quotes! (e.g., 'A', not "A")
        // Uses Unicode to support characters from almost any language.
        char c = 'A'; 
        
        // boolean: Holds exactly two values: true or false.
        // (Note for C/C++ users: 0 and 1 are NOT booleans in Java).
        boolean isJavaFun = true;


        // ====================================================================
        // 5. NUMBER SYSTEMS & READABILITY
        // ====================================================================
        
        // You can represent numbers in different bases. 
        // These all print the decimal value '5'.
        int decimalValue = 5;          // Standard Base 10
        int binaryValue = 0b101;       // Base 2: Prefix with '0b'
        int octalValue = 05;           // Base 8: Prefix with '0'
        int hexValue = 0x5;            // Base 16: Prefix with '0x'
        int hexFifteen = 0xF;          // Prints 15 (A=10, B=11 ... F=15)

        // Scientific Notation (used with doubles)
        // Represents 6.022 * 10^23
        double avogadro = 6.022e23;

        // Underscores for Readability:
        // The compiler ignores underscores. Great for making large numbers readable.
        long bigNumber = 12_34_56_000L; // Represents 123,456,000
 

        // ====================================================================
        // 6. OUTPUTTING THE VALUES
        // ====================================================================
        
        System.out.println("--- Variables & Data Types Output ---");
        System.out.println("Integers: " + b + ", " + s + ", " + i + ", " + l);
        System.out.println("Floats & Doubles: " + f + ", " + d);
        System.out.println("Character: " + c);
        System.out.println("Boolean: " + isJavaFun);
        System.out.println("Binary (0b101) printed as Decimal: " + binaryValue);
        System.out.println("Hexadecimal (0xF) printed as Decimal: " + hexFifteen);
        System.out.println("Scientific Notation (6.022e23): " + avogadro);
        System.out.println("Big Number with Underscores: " + bigNumber);



        // Three ways to print anything:
        // 1. System.out.println("Any string" + value); // (Next line automatically applied) Concetation works using '+' to combine multiple string or values
        // 2. System.out.print("Any string" + value) // exactly as println but only next line not appplied  // Best for loops and pattern printing
        // 3. System.out.printf("Anything to print %d %f %c %s",int,float,char,string);
        
    }
}