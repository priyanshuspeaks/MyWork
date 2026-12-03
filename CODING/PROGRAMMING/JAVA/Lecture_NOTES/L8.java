/* =============================================================================
 *  LECTURE 8: ITERATION (LOOPS) & JUMP STATEMENTS (MASTER DEEP DIVE)
 * =============================================================================
 *
 *  CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 *  1️⃣  Flow of Control:
 *      Loops bend linear execution into circular execution.
 *      Code keeps repeating until a boolean condition breaks the cycle.
 *
 *  2️⃣  Entry-Controlled vs Exit-Controlled:
 *      - for / while → Check condition BEFORE entering.
 *      - do-while    → Execute FIRST, check condition AFTER.
 *
 *  3️⃣  JVM Optimization Insight:
 *      Why use `int i = 0` instead of byte/short?
 *      Because JVM promotes byte/short to int during arithmetic (i++).
 *      Using int avoids unnecessary implicit promotion.
 * =============================================================================
 */

public class L8 {

    public static void main(String[] args) {

        System.out.println("--- 1. THE WHILE LOOP (ENTRY-CONTROLLED) ---");

        // =====================================================================
        // WHILE LOOP MECHANICS
        // =====================================================================
        /*
         * Evaluates condition FIRST.
         * If true → executes body.
         *
         * DANGER:
         * Forgetting increment/decrement causes Infinite Loop.
         * Infinite loops eventually crash program (memory/CPU exhaustion).
         */

        int w = 1;

        while (w <= 3) {
            System.out.println("While iteration: " + w);
            w++;   // Crucial to terminate loop
        }



        System.out.println("\n--- 2. THE DO-WHILE LOOP (EXIT-CONTROLLED) ---");

        // =====================================================================
        // DO-WHILE GUARANTEE
        // =====================================================================
        /*
         * Executes block FIRST.
         * Then checks condition.
         *
         * GUARANTEE:
         * Runs at least once — even if condition is false.
         *
         * REAL-WORLD USE:
         * Menu systems (Games / CLI Apps).
         * Menu must display at least once.
         */

        int dw = 11;

        do {
            System.out.println("Do-While ran at least once. Value: " + dw);
            dw++;
        } while (dw <= 3);



        System.out.println("\n--- 3. THE FOR LOOP (COMPACT ITERATION) ---");

        // =====================================================================
        // FOR LOOP EXECUTION FLOW
        // =====================================================================
        /*
         * SYNTAX:
         * for (Initialization; Condition; Update)
         *
         * JVM EXECUTION TRACE:
         * Step 1: Initialization (runs once)
         * Step 2: Condition check
         * Step 3: Execute body
         * Step 4: Update
         * Step 5: Repeat Step 2
         */

        for (int i = 1; i <= 3; i++) {
            System.out.println("For loop iteration: " + i);
        }

        /*
         * INFINITE LOOP:
         * for(;;) → Valid infinite loop.
         * All three components are optional.
         */


        // =====================================================================
        // MULTI-VARIABLE FOR LOOP
        // =====================================================================
        /*
         * Multiple variables of same type allowed.
         * Conditions can be combined using && or ||.
         */

        System.out.println("\nMulti-Variable For Loop:");

        for (int i = 1, j = 1; i <= 10 && j <= 5; i++, j += 2) {
            System.out.println("i: " + i + " | j: " + j + " | Product: " + (i * j));
        }



        System.out.println("\n--- 4. NESTED LOOPS & TIME COMPLEXITY ---");

        // =====================================================================
        // NESTED LOOPS (O(N²))
        // =====================================================================
        /*
         * For every iteration of outer loop,
         * inner loop runs completely.
         *
         * If outer runs N times
         * and inner runs M times:
         *
         * Total operations = N × M
         *
         * If N == M:
         * Time Complexity → O(N²)
         *
         * Used in:
         * - Matrix traversal
         * - Pattern printing
         */

        System.out.println("Pattern Printing (Right Angle Triangle):");

        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }



        System.out.println("\n--- 5. JUMP STATEMENTS: BREAK & CONTINUE ---");

        // =====================================================================
        // CONTINUE & BREAK
        // =====================================================================
        /*
         * continue:
         * Skips current iteration.
         * Jumps to loop update.
         *
         * break:
         * Immediately exits the loop.
         */

        System.out.println("Using Continue (Print only odd numbers):");

        for (int i = 1; i <= 5; i++) {
            if (i % 2 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();


        /*
         * REAL WORLD BREAK EXAMPLE:
         * Prime Number Checker.
         *
         * Once a factor is found,
         * no need to continue checking.
         */

        int p = 9;
        boolean isPrime = true;

        for (int i = 2; i < p; i++) {
            if (p % i == 0) {
                isPrime = false;
                break;   // Exit immediately
            }
        }

        System.out.println("\nIs " + p + " prime? " + isPrime);



        System.out.println("\n--- 6. LABELED BREAKS (ADVANCED CONTROL) ---");

        // =====================================================================
        // LABELED BREAK
        // =====================================================================
        /*
         * Problem:
         * break only exits innermost loop.
         *
         * Solution:
         * Label outer loop.
         */

        System.out.println("Labeled Break execution:");

        outerLoop:
        for (int i = 1; i <= 3; i++) {

            innerLoop:
            for (int j = 1; j <= 3; j++) {

                if (i == 2 && j == 2) {
                    System.out.println("Breaking entire outer matrix at i=2, j=2!");
                    break outerLoop;
                }

                System.out.println("i: " + i + ", j: " + j);
            }
        }


        /*
         * FREE-FLOATING BLOCKS:
         * You can label arbitrary code blocks.
         * break works on labeled blocks too.
         */

        myCustomBlock: {
            System.out.println("\nInside arbitrary block.");
            if (true) break myCustomBlock;
            System.out.println("This will never print.");
        }
    }
}