/* ============================================================================
 * LECTURE 13: CONSTRUCTORS, THE `THIS` KEYWORD & MEMORY INITIALIZATION
 * ============================================================================
 *
 * CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 * 1️⃣ The Initialization Problem
 *    Creating an object but forgetting to assign values leads to missing data.
 *    Constructors solve this by ensuring that object data is initialized
 *    the exact moment the object is created in Heap memory.
 *
 * 2️⃣ Default Values (Heap vs Stack)
 *
 *    HEAP VARIABLES (Instance Variables)
 *    Automatically initialized by JVM.
 * 
 *        int      → 0
 *        double   → 0.0
 *        boolean  → false
 *        object   → null
 *
 *    STACK VARIABLES (Local Variables)
 *    JVM does NOT initialize them.
 *
 *    Why?
 * 
 *    Because local variables live for extremely short time,
 *    and initializing them automatically would waste CPU cycles.
 *
 * 3️⃣ The `this` Keyword
 *    `this` is a special reference variable.
 *    It always points to the CURRENT OBJECT in Heap memory.
 * ============================================================================
 */

/* ============================================================================
 * 1️⃣ CLASS & CONSTRUCTOR ANATOMY
 * ============================================================================
 */

class StudentProfile {

    /* ------------------------------------------------------------------------
     * INSTANCE VARIABLES
     * Stored in HEAP memory
     * ------------------------------------------------------------------------
     */

    String name;     // default → null
    int age;         // default → 0
    int rollNumber;  // default → 0
    String college;  // default → null


    /*
     * RULES OF A CONSTRUCTOR
     *
     * 1️⃣ Constructor name MUST match class name
     * 2️⃣ No return type (not even void)
     * 3️⃣ Cannot be called manually
     * 4️⃣ Automatically triggered by the `new` keyword
     */

    /* ------------------------------------------------------------------------
     * CONSTRUCTOR 1 : NO-ARG CONSTRUCTOR
     * ------------------------------------------------------------------------
     *
     * If we did NOT create any constructor,
     * Java would automatically inject a default constructor
     * that looks exactly like this:
     *
     * StudentProfile() {}
     */

    StudentProfile() {

        /*
         * CONSTRUCTOR CHAINING USING `this()`
         *
         * Instead of manually assigning values here,
         * we redirect execution to the MASTER constructor.
         *
         * RULE:
         * `this()` MUST always be the FIRST statement.
         */

        this("Unknown", 0, 0, "Unknown");

        System.out.println("No-Arg Constructor executed (Returning from Master)");
    }

    /* ------------------------------------------------------------------------
     * CONSTRUCTOR 2 : SINGLE PARAMETER
     * ------------------------------------------------------------------------
     */

    StudentProfile(String name) {

        this(name, 0, 0, "Unknown");

    }

    /* ------------------------------------------------------------------------
     * CONSTRUCTOR 3 : TWO PARAMETERS
     * ------------------------------------------------------------------------
     */

    StudentProfile(String name, int age) {

        this(name, age, 0, "Unknown");

    }

    /* ------------------------------------------------------------------------
     * CONSTRUCTOR 4 : THREE PARAMETERS
     * ------------------------------------------------------------------------
     */

    StudentProfile(String name, int age, int rollNumber) {

        this(name, age, rollNumber, "Unknown");

    }

    /* ------------------------------------------------------------------------
     * CONSTRUCTOR 5 : MASTER CONSTRUCTOR
     * ------------------------------------------------------------------------
     */

    StudentProfile(String name, int age, int rollNumber, String college) {

        /*
         * VARIABLE SHADOWING PROBLEM
         *
         * Parameter name → name
         * Instance variable → name
         *
         * Writing:
         * name = name;
         *
         * would assign parameter to itself.
         *
         * `this.name` explicitly refers to the
         * instance variable stored in HEAP.
         */

        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.college = college;

        System.out.println("Master Constructor executed (Heap object initialized)");
    }
}


// // ⭐️⭐️ 2nd way to form class:
// // 🔥🔥 Constructer chaining (Calling)

// class StudentProfile {

//     String name;     // default → null
//     int age;         // default → 0
//     int rollNumber;  // default → 0
//     String college;  // default → null

//     StudentProfile(){
//         this("unknown");
//     }
//     StudentProfile(String name){
//         this(name, 0);
//     }
//     StudentProfile(String name, int age){
//         this(name, age, 0);
//     }
//     StudentProfile(String name, int age, int rollNumber){
//         this(name, age, rollNumber, "unknown");
//     }
//     StudentProfile (String name, int age, int rollNumber, String college){
//     this.name = name;
//     this.age = age;
//     this.rollNumber = rollNumber;
//     this.college = college;
//     }
// }



/* ============================================================================
 * MAIN CLASS
 * ============================================================================
 */

public class L13 {

    public static void main(String[] args) {


        System.out.println("--- 1. LOCAL VARIABLE RULE ---");

        int localX;

        /*
         * Uncommenting this line causes compilation error:
         */

        // System.out.println(localX);

        /*
         * ERROR:
         * The local variable localX may not have been initialized.
         *
         * Reason:
         * Local variables live in STACK memory
         * and JVM forces explicit initialization.
         */


        System.out.println("\n--- 2. CONSTRUCTOR OVERLOADING & CHAINING ---");


        /*
         * CONSTRUCTOR CHAINING VISUALIZATION
         *
         * new StudentProfile()
         *
         *            CALL STACK
         *
         * main()
         *   │
         *   └── Constructor 1 (No-Arg)
         *           │
         *           └── this("Unknown",0,0,"Unknown")
         *                       │
         *                       └── Constructor 5 (Master)
         *                               │
         *                               └── Assign values to HEAP object
         *
         * Then stack unwinds back to Constructor 1 (backtracked)
         */


        // 👀 👀 For 2nd way (constructer chaining):
        // StudentProfile sp1 = new StudentProfile();
        // StudentProfile sp2 = new StudentProfile(name: "Aditya");
        // StudentProfile sp3 = new StudentProfile(name: "Rohit", age: 28);
        // StudentProfile sp4 = new StudentProfile(name: "Rohan", age: 30, rollNumber: 103);
        // StudentProfile sp5 = new StudentProfile(name: "Mohan", age: 31, rollNumber: 104, college: "IIT Bombay");


        System.out.println("Creating s1 (No Arguments):");

        StudentProfile s1 = new StudentProfile();

        System.out.println(
                "s1 Name: " + s1.name +
                " | College: " + s1.college
        );


        System.out.println("\nCreating s2 (Fully Parameterized):");

        StudentProfile s2 = new StudentProfile(
                "Aditya", 23, 101, "AKTU"
        );

        System.out.println(
                "s2 Name: " + s2.name +
                " | College: " + s2.college
        );


        System.out.println("\n--- 3. JVM RUN-TIME MECHANICS (INTERVIEW GOLD) ---");


        /*
         * QUESTION 1
         * Can we manually call constructor?
         *
         * Example:
         * s1.StudentProfile();
         *
         * ANSWER:
         * NO.
         *
         * Constructors are NOT normal functions.
         * They are tied to the `new` keyword.
         * It will either called by new or eiher by this()
         */


        /*
         * QUESTION 2
         * What if `new` fails?
         *
         * `new` performs dynamic memory allocation in HEAP.
         *
         * If Heap memory is full,
         * JVM throws a run-time error:
         *
         *        OutOfMemoryError
         *
         * This is not a compile error.
         */
    }
}