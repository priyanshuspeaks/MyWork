/* =============================================================================
 *  LECTURE 7: CONDITIONAL STATEMENTS & FLOW OF CONTROL (MASTER DEEP DIVE)
 * =============================================================================
 *
 *  CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 *  1️⃣  Flow of Control:
 *      By default, JVM executes code sequentially (line-by-line).
 *
 *  2️⃣  Selection Statements (Branching):
 *      `if`, `else`, `switch` break linear flow
 *      and create logical forks in execution.
 *
 *  3️⃣  JVM Switch Optimization:
 *      A `switch` is NOT just cleaner syntax.
 *      Compiler converts it into optimized Jump Tables.
 *      → Reduces Time Complexity from O(n) to O(1) (in ideal cases).
 * =============================================================================
 */

public class L7 {

    public static void main(String[] args) {

        System.out.println("--- 1. BASIC IF, ELSE & NESTED IF ---");

        // =====================================================================
        // IF / ELSE — THE BINARY FORK
        // =====================================================================
        /*
         * LOGIC:
         * - `if` evaluates a boolean expression.
         * - If TRUE → block executes.
         * - `else` runs ONLY if `if` is FALSE.
         */

        int i = 6;

        if (i % 2 == 0) {
            System.out.println("i is Even");   // Executed
        } else {
            System.out.println("i is Odd");    // Skipped
        }

        /*
         * NESTED IF AVOIDANCE (Best Practice):
         *
         * Instead of:
         * if(i > 5) {
         *     if(i < 10) { ... }
         * }
         *
         * Use:
         * if(i > 5 && i < 10) { ... }
         *
         * Avoid deep nesting (> 2 levels).
         */


        System.out.println("\n--- 2. IF-ELSE-IF LADDER ---");

        // =====================================================================
        // MULTIPLE CHOICE LADDER
        // =====================================================================
        /*
         * LOGIC:
         * JVM evaluates conditions top → bottom.
         *
         * CRITICAL MECHANIC:
         * The moment one condition is TRUE,
         * JVM executes that block and exits entire ladder.
         *
         * Remaining conditions are NOT evaluated.
         * → Saves CPU cycles.
         */

        int age = 50;

        if (age > 80) {
            System.out.println("Very Old");
        } else if (age > 60) {
            System.out.println("Old");
        } else if (age > 40) {
            System.out.println("Becoming Old");  // Executes & exits
        } else if (age > 20) {
            System.out.println("Young");         // Skipped
        } else {
            System.out.println("Child");
        }



        System.out.println("\n--- 3. SWITCH STATEMENTS (BASICS) ---");

        // =====================================================================
        // SWITCH & FALL-THROUGH MECHANIC
        // =====================================================================
        /*
         * LOGIC:
         * `switch` compares ONE variable against multiple exact case values.
         *
         * LIMITATIONS:
         * 1️⃣  Cannot use boolean logic (case > 5 is illegal).
         * 2️⃣  Traditional switch supports:
         *      byte, short, int, char
         *      (String & Enums after JDK 7).
         * 3️⃣  Duplicate cases → Compiler Error.
         */

        int choice = 2;

        switch (choice) {

            case 1:
                System.out.println("Choice is 1");
                break;

            case 2:
                System.out.println("Choice is 2");  // JVM jumps directly here
                break;  // Without break → fall-through happens

            case 3:
                System.out.println("Choice is 3");
                break;

            default:
                System.out.println("Choice not found");
                break;
        }



        System.out.println("\n--- 4. JVM MAGIC: WHY SWITCH IS FASTER ---");

        // =====================================================================
        // UNDER THE HOOD: TABLE SWITCH vs LOOKUP SWITCH
        // =====================================================================
        /*
         * PROBLEM WITH IF-ELSE LADDER:
         *
         * If 1000 conditions exist and match is last,
         * JVM evaluates 999 false conditions first.
         *
         * Time Complexity → O(n)
         *
         *
         * HOW SWITCH FIXES THIS:
         * Compiler builds a Jump Table instead of sequential checks.
         *
         *
         * SCENARIO A: TABLE SWITCH (Dense Values)
         * Example:
         * case 1, case 2, case 3, case 4
         *
         * JVM builds array-like structure.
         *
         * To find case 3:
         * (Target_Value - Offset)
         *
         * Direct jump to memory index.
         *
         * Time Complexity → O(1)
         *
         *
         * SCENARIO B: LOOKUP SWITCH (Sparse Values)
         * Example:
         * case 1, case 1000, case 100000
         *
         * Large gaps → Array wastes memory.
         *
         * JVM builds compact sorted lookup table.
         *
         * Uses Binary Search to find case.
         *
         * Time Complexity → O(log n)
         *
         *
         * CONCLUSION:
         * `switch` is mechanically superior to `if-else`
         * when checking ONE variable against multiple fixed values.
         */

        int sparseValue = 3000;

        switch (sparseValue) {

            case 1:
                System.out.println("One");
                break;

            case 1000:
                System.out.println("Thousand");
                break;

            case 3000:   // Binary search finds this in O(log n)
                System.out.println("Three Thousand");
                break;

            case 100000:
                System.out.println("Hundred Thousand");
                break;
        }

        /*
         * NOTE ON MODERN JAVA:
         *
         * After JDK 14:
         * "Enhanced Switch" introduced.
         *
         * Uses arrow syntax (->).
         * Prevents accidental fall-through.
         *
         * HOWEVER:
         * Underlying JVM optimizations (Table/Lookup Switch)
         * remain exactly the same.
         */
    }
}