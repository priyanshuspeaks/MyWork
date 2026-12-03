/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: TELUSKO TIMESTAMP 08:53:14 TO 09:45:35
 * =======================================================================================================
 * TOPICS COVERED: Functional Interfaces, Types of Interfaces, Lambda Expressions (Java 8), 
 * Types of Errors, Exception Handling (try-catch), Multiple Catch Blocks, Exception Hierarchy, 
 * The `throw` Keyword, and Custom Exceptions.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: INTERFACES & LAMBDA EXPRESSIONS (JAVA 8)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 7-MARKER: What are the 3 types of Interfaces in Java?]
 * 1. Normal Interface: An interface containing two or more abstract methods.
 * 2. Functional Interface (SAM): "Single Abstract Method" interface. It contains EXACTLY ONE 
 * abstract method. Marked with `@FunctionalInterface` to trigger compile-time validations.
 * 3. Marker Interface: An interface with NO methods (blank). Used to update the compiler or 
 * JVM about specific permissions (e.g., `Serializable` allows saving object state to a hard drive).
 *
 * [EXAM 10-MARKER: Lambda Expressions]
 * Introduced in Java 8, Lambda Expressions (`->`) provide a highly concise, syntactic sugar way to 
 * instantiate Functional Interfaces. They eliminate the bulky boilerplate of Anonymous Inner Classes.
 * - Syntax Rules: 
 * 1. Type declaration for parameters is optional.
 * 2. If there is only one parameter, round brackets `()` are optional.
 * 3. If there is only one statement, curly braces `{}` and the `return` keyword are optional.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: ERRORS & EXCEPTION HANDLING
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Types of Errors in Java]
 * 1. Compile-Time Errors: Syntax mistakes (e.g., missing semicolons). Handled by the compiler.
 * 2. Logical Errors (Bugs): Code compiles and runs but gives mathematically or structurally wrong output.
 * 3. Run-Time Errors (Exceptions): Code works, but crashes during execution due to edge cases (e.g., 
 * File not found, Divide by Zero). These MUST be handled to prevent abrupt application shutdown.
 *
 * [EXAM 7-MARKER: Exception Handling Mechanics (try, catch)]
 * - `try` block: Used to wrap "critical statements" that might generate an exception.
 * - `catch` block: Automatically catches the Exception Object thrown by the `try` block.
 * - Multiple Catch: You can stack multiple catch blocks to handle different errors specifically. 
 * *RULE:* The parent `Exception` class MUST be at the very bottom of the catch hierarchy, otherwise, 
 * it will eagerly catch everything, making subsequent blocks unreachable.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: EXCEPTION HIERARCHY, THROW & CUSTOM EXCEPTIONS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 7-MARKER: The Exception Hierarchy]
                    [ Object ]
                        |
                    [ Throwable ]
                    /           \
             [ Error ]       [ Exception ]
          (JVM/System)             |
                                   |
                    --------------------------------
                    |                              |
         [ RuntimeException ]      [ Checked Exceptions ]
            (Unchecked)               (Compile-Time)
         Example: ArithmeticException   Example: IOException
            ArrayIndexOutOfBoundException
            NullPointerException

    Checked Exception - (compalsory) Compiler forces you to handle the exception (Occur at the compile time)
    Unchecked Exception - Compiler gave you choice either to handle it or not. If not you can hit exception at the Run-Time.
    Error - ThreadDeath, IOError, OutOfMemory. (We can't handle it)
 
 * [EXAM 2-MARKER: The `throw` Keyword & Custom Exceptions]
 * - `throw`: Used to manually trigger an exception object (e.g., forcing an error for business logic).
 * - Custom Exceptions: Created by extending the `Exception` or `RuntimeException` class. You must pass 
 * your custom message to the parent class using `super(message)`.
 */

// ===============================================================================================
// EXAM CODE 1: FUNCTIONAL INTERFACES & CUSTOM EXCEPTIONS
// ===============================================================================================

// 1. Defining a Functional Interface (SAM)
@FunctionalInterface
interface Calculator {
    int add(int i, int j);
}

// 2. Defining a Custom Exception
class NaveenException extends Exception {
    public NaveenException(String message) {
        // Passes the custom message directly up to the parent Exception class
        super(message); 
    }
}

public class part1 {

    public static void main(String[] args) {

        System.out.println("=== EXECUTING LAMBDA EXPRESSIONS ===");
        
        // ===============================================================================================
        // EXAM CODE 2: LAMBDA EXPRESSION IMPLEMENTATION
        // ===============================================================================================
        /* * OLD WAY (Anonymous Inner Class):
         * Calculator obj = new Calculator() {
         * public int add(int i, int j) { 
         * return i + j; 
         * }
         * };
         */
         
        // MODERN WAY (Lambda Expression):
        // Automatically infers types. No 'return' keyword or curly braces needed for a single statement.
        Calculator calc = (i, j) -> i + j;
        int sumResult = calc.add(5, 4);
        System.out.println("Lambda Addition Result: " + sumResult);

        System.out.println("\n=== EXECUTING EXCEPTION HANDLING & CUSTOM THROWS ===");

        // ===============================================================================================
        // EXAM CODE 3: MULTIPLE CATCH BLOCKS & THROWING CUSTOM EXCEPTIONS
        // ===============================================================================================
        int i = 20; // Denominator (Setting to 20 to demonstrate manual Throw logic)
        int j = 0;  // Result
        int[] nums = new int[5]; // Array of size 5

        try {
            // Critical Statement 1: Might throw ArithmeticException if i == 0
            j = 18 / i; 
            
            // Business Logic: Manually throwing our Custom Exception if the calculation yields 0
            if (j == 0) {
                throw new NaveenException("I don't want to print zero. Executing fallback.");
            }
            
            // Critical Statement 2: Might throw ArrayIndexOutOfBoundsException
            System.out.println(nums[5]); 

        } 
        // Catching specific exceptions first (Child Classes)
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Error: Cannot divide by zero. " + e);
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Error: Stay in your limits. " + e);
        } 
        catch (NaveenException e) {
            // Catching our manually thrown Custom Exception
            System.out.println("Custom Error Handled: " + e.getMessage());
            j = 18; // Applying default fallback logic as intended by the developer
        } 
        // Parent Exception acts as the ultimate fallback (MUST be exactly at the bottom)
        catch (Exception e) {
            System.out.println("Unknown Error: Something went wrong. " + e);
        }

        System.out.println("Final Value of j: " + j);
        System.out.println("Execution completed normally without abruptly crashing the JVM.");
    }
}



// throw new NaveenException("Error")

//         ↓

// NaveenException constructor

//         ↓

// super(message)

//         ↓

// Exception class stores message

//         ↓

// catch block catches object

//         ↓

// e.getMessage()

//         ↓

// prints custom message






/* 

Collection
   |
   ├── List
   │      ├── ArrayList
   │      ├── LinkedList
   │      └── Vector
   │             └── Stack
   │
   ├── Set
   │      ├── HashSet
   │      ├── LinkedHashSet
   │      └── TreeSet
   │
   └── Queue
          ├── PriorityQueue
          └── Deque
                 └── ArrayDeque





================================================================================================

                                MAP HIERARCHY

================================================================================================

                                         Map

                                          |

            ----------------------------------------------------------------

            |                     |                    |                   |

         HashMap             LinkedHashMap          TreeMap            Hashtable

                                                                        |

                                                                   Properties

                                                                   */