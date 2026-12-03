/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT I - BATCH 3 (REVISED 100% BULLETPROOF EDITION)
 * =======================================================================================================
 * TOPICS COVERED: Control Flow (Selection Statements), Iteration (Entry vs Exit Loops), 
 * Jump Statements, Arrays (1D, 2D, Jagged), Array Memory Mechanics, Strings Intro.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: SELECTION STATEMENTS & JVM OPTIMIZATION
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Selection Statements]: Statements that alter the sequential flow of execution in 
 * Java based on the evaluation of a boolean expression (e.g., `if-else`, `switch`).
 *
 * [EXAM 10-MARKER: Differentiate between Switch and If-Else]:
 * - If-Else Ladder: Evaluates conditions sequentially from top to bottom. The JVM must check every 
 *   single false condition until it finds a true one. Time Complexity is O(n).
 * - Switch Statement: Highly optimized by the compiler. Instead of checking sequentially, the compiler 
 *   builds a "Jump Table" or "Lookup Table". It mathematically calculates the target address and jumps 
 *   directly to the matching case in memory. Time Complexity is ideally O(1).
 *   * Fall-Through Mechanic: If a `break` statement is omitted in a switch case, the JVM will 
 *     "fall through" and execute all subsequent cases until it hits a break or the switch ends.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: ITERATION & JUMP STATEMENTS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Entry-Controlled vs Exit-Controlled Loops]:
 * - Entry-Controlled (`for`, `while`): The test condition is checked BEFORE entering the loop body. 
 *   If the condition is false initially, the loop body executes zero times.
 * - Exit-Controlled (`do-while`): The loop body is executed FIRST, and then the test condition is 
 *   checked. GUARANTEE: The loop will always execute at least once, regardless of the condition.
 *
 * [EXAM 2-MARKER: Differentiate between Break and Continue]:
 * - `continue`: Instantly skips the remaining code in the *current* iteration and jumps straight to 
 *   the next iteration/update statement of the loop.
 * - `break`: Instantly terminates the *entire* loop and transfers execution to the statement immediately 
 *   following the loop.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: ARRAYS & MEMORY ARCHITECTURE (HIGHLY TESTED)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Array]: A statically-sized, contiguous block of memory used to store multiple 
 * values of the exact same data type.
 *
 * [EXAM 10-MARKER: Explain Array Memory Allocation (Stack vs Heap)]:
 * When you write: `int[] arr = new int[5];`
 * 1. `int[] arr`: Creates a reference variable (pointer) in the STACK memory.
 * 2. `new int[5]`: Carves out a contiguous block of 5 integers in the HEAP memory.
 * 3. `=`: Stores the starting address of the Heap block inside the Stack pointer.
 * -> O(1) Random Access: The JVM fetches `arr[3]` instantly using the formula: 
 *    Base_Address + (Data_Type_Size * Index).
 * 
 * [EXAM 2-MARKER: 2D Arrays vs Jagged Arrays]:
 * - 2D Arrays: Java does NOT physically store true matrix grids. A 2D array is an "Array of Arrays". 
 *   The main array stores references pointing to separate row arrays in the heap.
 * - Jagged Arrays: Because a 2D array is just an array of arrays, each inner row array can have a 
 *   DIFFERENT column length to save memory. This is called a Jagged Array.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 4: STRINGS (PREVIEW)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: String Immutability]: Strings in Java are Objects, not primitives. They are 
 * IMMUTABLE. Once a String object is created in memory, its data cannot be altered. If you concatenate 
 * two strings, the JVM creates a brand new third String object in memory, leaving the originals untouched.
 */

// AktuUnitOneRevisedArraysAndFlow
public class B3 {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING REVISED ARRAYS & FLOW ===");

        // ===============================================================================================
        // EXAM CODE: JUMP STATEMENTS & LABELED BREAK
        // ===============================================================================================
        System.out.println("--- Labeled Break Demonstration ---");
        // To break out of deeply nested loops instantly, Java provides Labeled Breaks.
        outerLoop: // The Label - To break all the loops simultaneously
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Breaking BOTH loops from the inside at i=2, j=2");
                    break outerLoop; // Destroys the entire outerLoop block.
                }
            }
        }

        // ===============================================================================================
        // EXAM CODE: CREATING & TRAVERSING A JAGGED ARRAY
        // ===============================================================================================
        System.out.println("\n--- Jagged Array Demonstration ---");
        
        // Step 1: 💫Declare the main array with 3 rows, but leave columns blank.
        int[][] jagged = new int[3][]; 
        
        // Step 2: ⭐️⭐️👀 Initialize individual rows with DIFFERENT lengths.
        jagged[0] = new int[2]; // Row 0 has 2 columns
        jagged[1] = new int[4]; // Row 1 has 4 columns
        jagged[2] = new int[3]; // Row 2 has 3 columns

        // Filling the array with dummy data
        int count = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {     // 💫👀 jagged[i].length
                jagged[i][j] = count++;
            }
        }

        // Outputting the jagged structure
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println(); // Drops to next line after each row finishes
        }
    }
}