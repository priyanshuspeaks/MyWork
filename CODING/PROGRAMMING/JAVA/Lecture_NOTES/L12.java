/* =============================================================================
 *  LECTURE 12: OBJECT-ORIENTED PROGRAMMING (OOP), CLASSES & OBJECTS
 * =============================================================================
 *
 *  CORE PHILOSOPHY & FIRST PRINCIPLES:
 *
 *  1️⃣ The Procedural Problem
 *     Without OOP, data is scattered.
 *     To represent a "Student", we would need 4 disconnected variables:
 *     name, age, rollNo, college.
 *     There is no "Authority" binding them together.
 *
 *  2️⃣ The OOP Paradigm
 *     OOP mimics the REAL WORLD.
 *     A Student is a single physical entity (Object)
 *     possessing:
 *        - Characteristics (Data / State)
 *        - Behaviors (Functions / Actions)
 *
 *  3️⃣ Selective Mimicry
 *     A human can be Student, Son, Employee.
 *     OOP says: only model what your software needs.
 *     (Ignore irrelevant traits like salary in a College App.)
 * =============================================================================
 */


/* ============================================================================
 * 1️⃣ THE CLASS (THE BLUEPRINT)
 * ============================================================================
 *
 * A Class is an ABSTRACT IDEA.
 * It occupies ZERO physical memory.
 *
 * It is a "User-Defined Data Type" that tells the JVM:
 * "If you ever create an object of this type,
 *  this is what it will contain."
 */

class Student {

    // ------------------------------------------------------------------------
    // CHARACTERISTICS (STATE / DATA)
    // ------------------------------------------------------------------------
    String name;
    int age;
    int rollNumber;
    String college;


    // ------------------------------------------------------------------------
    // BEHAVIORS (METHODS / ACTIONS)
    // ------------------------------------------------------------------------

    /*
     * FIRST PRINCIPLES:
     * Why are these functions inside the class?
     *
     * Because in real life,
     * a student does NOT need someone to pass their name
     * in order to speak it.
     *
     * Since this method lives INSIDE the Student class,
     * it automatically has access to:
     * name, age, rollNumber, college.
     */

    void markAttendance() {
        System.out.println("Attendance marked by: " + name);
    }

    void printDetails() {
        System.out.println(
            "Student: " + name +
            " | Age: " + age +
            " | Roll: " + rollNumber +
            " | College: " + college
        );
    }
}



/* ============================================================================
 * 2️⃣ MAIN CLASS
 * ============================================================================
 */

public class L12 {

    public static void main(String[] args) {

        System.out.println("--- 1. OBJECT CREATION & THE 'new' KEYWORD ---");

        /*
         * SYNTAX:
         * Student s1 = new Student();
         *
         * UNDER THE HOOD — 3 STEP JVM PROCESS
         *
         * STEP 1 — Declaration
         * Student s1;
         * Creates a REFERENCE VARIABLE in STACK memory.
         *
         * IMPORTANT:
         * s1 is NOT the object.
         * It is only a remote control.
         *
         *
         * STEP 2 — Instantiation (new Student())
         * The `new` keyword triggers:
         * Dynamic Memory Allocation (Run-time).
         *
         * JVM goes to HEAP memory,
         * allocates space for:
         *   name
         *   age
         *   rollNumber
         *   college
         *
         * A physical, nameless object is created.
         *
         * STEP 3 — Assignment (=)
         * JVM stores the starting address of that Heap object
         * inside the reference variable s1.
         *
         *
         * MEMORY VISUALIZATION:
         *
         * STACK MEMORY                        HEAP MEMORY
         * +----------------+                 +----------------------------+
         * | s1 (Ref:1001) |  ------------->  | [Address 1001]            |
         * +----------------+                 | name: null                |
         *                                    | age: 0                   |
         *                                    | rollNumber: 0            |
         *                                    | college: null            |
         *                                    +----------------------------+
         */

        // Creating two separate objects in HEAP
        Student s1 = new Student();
        Student s2 = new Student();


        /* =========================================================================
         * 3️⃣ THE DOT (.) OPERATOR
         * =========================================================================
         *
         * The dot operator is the BRIDGE between Stack and Heap.
         *
         * s1.name means:
         * 1. Look inside s1 (Stack)
         * 2. Get stored address (e.g., 1001)
         * 3. Go to Heap address 1001
         * 4. Access the field 'name'
         */

        s1.name = "Aditya";
        s1.age = 23;
        s1.rollNumber = 1001;
        s1.college = "AKTU";

        s2.name = "Rohit";
        s2.age = 24;
        s2.rollNumber = 1002;
        s2.college = "IIT Guwahati";


        System.out.println("\n--- 2. CALLING BEHAVIORS ---");

        /*
         * When calling:
         * s1.markAttendance();
         *
         * JVM:
         * 1. Goes to address inside s1
         * 2. Finds method definition in class blueprint
         * 3. Executes method using s1’s data
         */

        s1.markAttendance();
        s2.markAttendance();


        System.out.println("\n--- 3. PRINTING DETAILS ---");

        s1.printDetails();
        s2.printDetails();


        System.out.println("\n--- 4. JAVA NAMING CONVENTIONS ---");

        /*
         * INDUSTRY STANDARD NAMING RULES:
         *
         * 1️⃣ Classes → PascalCase
         *    Example: StudentDetails
         *
         * 2️⃣ Variables → camelCase
         *    Example: rollNumber
         *
         * 3️⃣ Methods → camelCase
         *    Example: markAttendance()
         *
         * These are conventions (not compiler rules),
         * but strictly followed in industry.
         */


        /*
         * FINAL THOUGHT:
         *
         * Java is almost 100% Object-Oriented.
         *
         * Even the main() method
         * cannot exist independently.
         *
         * It MUST live inside a class.
         *
         * From line 1,
         * Java forces you into OOP thinking.
         */
    }
}