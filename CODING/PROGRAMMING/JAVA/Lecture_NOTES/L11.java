/* =============================================================================
 *  LECTURE 11: FUNCTIONS, OVERLOADING & RECURSION (MASTER DEEP DIVE)
 * =============================================================================
 *
 *  CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 *  1️⃣  DRY Principle (Don't Repeat Yourself)
 *      Functions encapsulate reusable logic into isolated, independent 
 *      "mini-programs" stored in memory.
 *
 *  2️⃣  The Call Stack (LIFO Structure)
 *      When a function is called:
 *      - JVM pauses current execution.
 *      - Saves the exact return line (bookmark).
 *      - Pushes new function frame on stack.
 *      - Jumps to that function.
 *
 *      When `return` executes:
 *      - JVM pops the current stack frame.
 *      - Jumps back to bookmarked location.
 *
 *  3️⃣  Scope Lifecycle
 *      Variables created inside `{}` live only within that block.
 *      When the block ends → they are instantly wiped from Stack Memory.
 * =============================================================================
 */

public class L11 {

    // =========================================================================
    // GLOBAL SCOPE (CLASS LEVEL)
    // =========================================================================
    /*
     * Declared outside all methods but inside class.
     * Accessible by all methods.
     * Must be `static` to be accessed inside static methods like main().
     */
    static String globalName = "Aditya";


    public static void main(String[] args) {

        System.out.println("--- 1. FUNCTION CALLS & ARGUMENTS ---");

        /*
         * '4' and '5' are ARGUMENTS
         * (The actual physical values passed into parameters).
         */
        int result = addNumbers(4, 5);

        System.out.println("Sum: " + result);



        System.out.println("\n--- 2. METHOD OVERLOADING (COMPILE-TIME POLYMORPHISM) ---");

        /*
         * LOGIC:
         * JVM identifies methods by SIGNATURE.
         *
         * Signature =
         * Method Name + (Number of Parameters + Type + Order)
         */

        System.out.println(addNumbers(10, 20));        // 2-int version
        System.out.println(addNumbers(10, 20, 30));    // 3-int version
        System.out.println(addNumbers(10.5, 20.5));    // 2-double version


        /*
         * RETURN TYPE ANOMALY (Interview Classic):
         *
         * Q: Can we overload by ONLY changing return type?
         *
         * Example:
         * int getNum()
         * void getNum()
         *
         * A: NO.
         *
         * Because when you write:
         * getNum();
         *
         * The compiler cannot decide which version to call.
         * This causes an Ambiguity Error at compile-time.
         */



        System.out.println("\n--- 3. FUNCTION CHAINING & CALL STACK ---");

        functionA();   // Trace stack behavior carefully



        System.out.println("\n--- 4. RECURSION (THE INFINITE MIRROR) ---");

        System.out.println("Counting down via Recursion:");
        printNumbers(3);

        System.out.println("\nFibonacci of 4 is: " + fibonacci(4));
    }



    // =========================================================================
    // 1️⃣ FUNCTION ANATOMY
    // =========================================================================
    /*
     * static  → Belongs to class.
     * int     → Return Type (What comes out).
     * a, b    → PARAMETERS (Empty containers waiting for arguments).
     */
    static int addNumbers(int a, int b) {
        return a + b;  // Instantly exits and passes value back to caller.
    }



    // =========================================================================
    // 2️⃣ OVERLOADED METHODS
    // =========================================================================

    // 1. Different number of parameters
    static int addNumbers(int a, int b, int c) {
        return a + b + c;
    }

    // 2. Different data types
    static double addNumbers(double a, double b) {
        return a + b;
    }

    // 3. Different order of parameters



    // =========================================================================
    // 3️⃣ FUNCTION CHAINING — CALL STACK UNWINDING
    // =========================================================================
    /*
     * UNDER THE HOOD (Call Stack Flow):
     *
     * Step 1: main() calls functionA()
     *         Stack → [main, A]
     *
     * Step 2: functionA() calls functionB()
     *         Stack → [main, A, B]
     *
     * Step 3: functionB() finishes.
     *         Stack → [main, A]
     *
     * Step 4: functionA() resumes execution.
     *
     * Step 5: functionA() finishes.
     *         Stack → [main]
     *
     * LIFO (Last In First Out).
     */

    static void functionA() {
        System.out.println("Entered A. Calling B...");
        functionB();
        System.out.println("Back in A! Exiting A.");
    }

    static void functionB() {
        System.out.println("Hello from B!");
    }



    // =========================================================================
    // 4️⃣ RECURSION (FUNCTION CALLING ITSELF)
    // =========================================================================

    /* -------------------------------------------------------------------------
     * LINEAR RECURSION (Single Recursive Call)
     *
     * RULE #1:
     * Every recursive function MUST have a BASE CASE.
     *
     * Without base case:
     * Infinite calls → StackOverflowError.
     * -------------------------------------------------------------------------
     */

    static void printNumbers(int n) {

        // BASE CASE (Exit Door)
        if (n == 0) {
            return;
        }

        System.out.println(n);

        // Recursive Call (Digging deeper)
        printNumbers(n - 1);
    }



    /* -------------------------------------------------------------------------
     * TREE RECURSION (Multiple Recursive Calls)
     *
     * Fibonacci Formula:
     * Fib(n) = Fib(n-1) + Fib(n-2)
     *
     * RECURSIVE TREE FOR fibonacci(4):
     *
     *                Fib(4)
     *               /       \
     *           Fib(3)      Fib(2)
     *          /     \      /     \
     *      Fib(2)  Fib(1) Fib(1) Fib(0)
     *      /    \
     *   Fib(1) Fib(0)
     *
     * JVM explores LEFT subtree fully first,
     * reaches base cases,
     * then bubbles values UP the stack.
     *
     * This creates exponential calls.
     * Time Complexity ≈ O(2^n)
     * -------------------------------------------------------------------------
     */

    static int fibonacci(int n) {

        // BASE CASE
        if (n == 0 || n == 1) {
            return 1;
        }

        int x = fibonacci(n - 1);
        int y = fibonacci(n - 2);

        return x + y;   // Bubble up
    }
}