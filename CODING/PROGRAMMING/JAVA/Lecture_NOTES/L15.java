/* ============================================================================
 * LECTURE 15: STATIC, FINAL, AND THE MAIN METHOD (MASTER DEEP DIVE)
 * ============================================================================
 *
 * CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 * 1️⃣ The Memory Waste Problem
 *    Suppose 1,000 Student objects belong to the same college.
 *    Storing "IIT" 1,000 times in each object wastes memory.
 *
 * 2️⃣ The `static` Solution
 *    `static` removes a variable/method from the OBJECT level
 *    and attaches it to the CLASS level.
 *
 *    Only ONE copy exists in memory,
 *    and all objects share it.
 *
 * 3️⃣ The `final` Rule
 *    `final` locks a variable.
 *    Once assigned, it can NEVER be reassigned.
 * ============================================================================
 */

/* ============================================================================
 * CLASS: UniversityStudent
 * ============================================================================
 */

class UniversityStudent {

    /* ========================================================================
     * 1️⃣ INSTANCE VS STATIC VARIABLES
     * ========================================================================
     */

    // Instance Variable → Each object gets its own copy
    String name;

    /*
     * STATIC VARIABLE (CLASS VARIABLE)
     *
     * Stored in a shared class memory area
     * (Method Area / Metaspace).
     *
     * Only ONE copy exists regardless of number of objects.
     */

    static String college;

    /* ========================================================================
     * 2️⃣ STATIC FINAL CONSTANTS
     * ========================================================================
     */

    /*
     * static final → Global constant
     *
     * Naming Convention:
     * UPPER_SNAKE_CASE
     */

    static final double PASSING_MARKS = 33.0;

    /* ========================================================================
     * 3️⃣ STATIC BLOCK
     * ========================================================================
     */

    /*
     * QUESTION:
     * When does static data get initialized?
     *
     * ANSWER:
     * When the class is loaded into memory.
     *
     * The Static Block runs exactly ONCE.
     *
     * Execution order:
     * 1️⃣ Class loads
     * 2️⃣ Static block runs
     * 3️⃣ Objects may be created
     */

    static {

        System.out.println("1. Class Loaded! Static Block executing first...");

        college = "IIT Guwahati";

    }

    /* ========================================================================
     * CONSTRUCTOR
     * ========================================================================
     */

    /*
     * Constructor runs when an object is created using `new`.
     */

    UniversityStudent(String name) {

        System.out.println("2. Object Created! Constructor executing...");

        this.name = name;

    }

    /* ========================================================================
     * 4️⃣ STATIC METHOD RULES ⭐️(INTERVIEW GOLD)
     * ========================================================================
     */

    static void printCollegeInfo() {

        System.out.println("College: " + college);

        /*
         * RULE 1:
         * Static methods cannot use `this`
         * because `this` refers to a specific (current) object reference.
         *
         * RULE 2:
         * Static methods only access static variables and cannot directly access instance variables.
         * Why?
         * Because the JVM does not know which object you mean.
         *
         * RULE 3:
         * Static methods cannot call non-static methods directly.
         * Why?
         * Bcoz This restriction is made by java as if static method will call
         * a non static method without making of object than non static is not 
         * possible to call as it is object specific 
         *  (JVM don't know which non-staic to call even if object get created)
         */

           System.out.println(college);     // ✅ bcoz Rule 2
        // System.out.println(name);        // ❌ Compiler Error bcoz Rule 2
        // System.out.println(this.college); // ❌ Compiler Error

    }

      // NOTE: You can use static to variable, methods but can't use it with Parameter or class
      // NOTE: You can use final to variable, method, parameter, class.

}

/* ============================================================================
 * MAIN CLASS
 * ============================================================================
 */

public class L15 {

    /* ========================================================================
     * 5️⃣ WHY IS MAIN STATIC?
     * ========================================================================
     */

    /*
     * main method signature:
     *
     * public static void main(String[] args)
     *
     * WHY STATIC?
     *
     * The JVM is external software trying to run your program.
     *
     * If main() were NOT static,
     * JVM would need to create an object first.
     *
     * But JVM does not know:
     * - What constructor exists
     * - What parameters it needs
     *
     * Making main() static allows JVM to call it directly:
     *
     * L15.main()
     */


    /* ========================================================================
     * WHAT IS String[] args ?
     * ========================================================================
     */

    /*
     * args = Command Line Arguments
     *
     * Example terminal execution:
     *
     * java L15 Aditya Tandon
     *
     * JVM converts these inputs into:
     *
     * args[0] = "Aditya"
     * args[1] = "Tandon"
     *
     * This allows external input during program startup.
     */

    public static void main(String[] args) {

        // Dont run code directly try:
        // javac L15.java
        // java L15
        System.out.println("--- COMMAND LINE ARGS ---");

        if (args.length > 0) {

            System.out.println("Booting with Arg 0: " + args[0]);

        }

        System.out.println("\n--- STATIC FLOW OF EXECUTION ---");

        /*
         * Execution Order Demonstration
         *
         * 1️⃣ Class loads
         * 2️⃣ Static block executes
         * 3️⃣ Constructors execute when objects are created
         */

        UniversityStudent s1 = new UniversityStudent("Aditya");

        UniversityStudent s2 = new UniversityStudent("Rohit");



        System.out.println("\n--- ACCESSING STATIC DATA ---");

        /*
         * BEST PRACTICE:
         *
         * Avoid accessing static variables via object reference.
         *
         * Example (legal but misleading):
         * s1.college
         *
         * Correct approach:
         * UniversityStudent.college
         */

        System.out.println(s1.name + " goes to " + UniversityStudent.college);

        System.out.println(s2.name + " goes to " + UniversityStudent.college);


        System.out.println("\n--- CHANGING STATIC DATA ---");

        /*
         * Changing static variable once affects ALL objects.
         */

        UniversityStudent.college = "AKTU";

        System.out.println(s1.name + " now goes to " + UniversityStudent.college);

        System.out.println(s2.name + " now goes to " + UniversityStudent.college);

    }

}