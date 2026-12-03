/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT I - BATCH 5 (REVISED 100% BULLETPROOF EDITION)
 * =======================================================================================================
 * TOPICS COVERED: Constructors & Initialization, The `this` Keyword, Pass-by-Value Mechanics, 
 * Shallow vs Deep Copy, `static` and `final` Keywords, and the `main` method signature.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: CONSTRUCTORS & THE `THIS` KEYWORD
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Constructor]: A special block of code that works immediately and automatically when an object 
 * is created using the `new` keyword. Its primary purpose is to initialize the state (instance variables) 
 * of an object the exact moment it is allocated in Heap memory.
 * -> Rules of a Constructor:
 *    1. It MUST have the exact same name as the class.
 *    2. It has NO return type (not even `void`).
 *    3. It cannot be called explicitly; it is only triggered by `new` or `this()/super()`.
 * 
 * [EXAM 2-MARKER: `this` keyword]: A reference variable in Java that points to the current object 
 * executing the method/constructor in Heap memory. It is primarily used to resolve "Variable Shadowing" 
 * (when a local parameter has the exact same name as an instance variable).
 * 
 * [EXAM 10-MARKER: Constructor Chaining]: 
 * The process of calling one constructor from another within the same class using the `this()` keyword. 
 * This promotes code reusability and centralizes initialization logic.
 * * Exam Trick: The `this()` call MUST be the absolute first statement inside the constructor.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: JAVA'S COPY & MEMORY MECHANICS (HIGHLY TESTED)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: ⭐️👀 Is Java Pass-by-Reference? (The Great Illusion)]:
 * NO. Java is strictly "Pass-by-Value". 
 * - When passing a primitive, a copy of the actual value is passed. 
 * - When passing an object, a copy of the *memory reference* (the Heap address) is passed. 
 * Because the copied address still points to the exact same original object in the Heap, modifying 
 * it changes the original object, creating the ILLUSION of Pass-by-Reference.
 * 
 * [EXAM 2-MARKER: Shallow Copy vs Deep Copy]:
 * - ⭐️👀 Shallow Copy: Copying only the reference variable. Both Stack variables point to the exact same 
 *   object in the Heap. A change in one affects the other.
 * - ⭐️👀 Deep Copy: Creating a brand new object in the Heap and manually copying all the fields from the 
 *   original object into the new one (usually achieved via a Copy Constructor).
 *   And changing on one doesn't effect the other.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: THE `STATIC` & `FINAL` KEYWORDS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: `static` keyword]: Used for memory management. Applying `static` to a variable or 
 * method removes it from the Object level and attaches it to the Class level. Only ONE shared copy 
 * exists in memory, regardless of how many objects are created.
 * 
 * [EXAM 10-MARKER: ⭐️⭐️ Rules of Static Methods]:
 *    1. A static method can only directly access other static variables/methods. It cannot access 
 *       instance (non-static) variables/ methods because it doesn't know which object to pull them from.
 *    2. The `this` and `super` keywords CANNOT be used inside a static method.
 *    3. A Static Block (`static { }`) executes exactly ONCE when the class is loaded into memory, 
 *       even before the `main` method or any constructors execute.
 * 
 * [EXAM 2-MARKER: `final` keyword]: Used to restrict the user. 
 * - A `final` variable becomes a constant and cannot be reassigned. 
 * - A `final` method cannot be overridden by a child class. 
 * - A `final` class cannot be inherited.
 * 
 * [EXAM 2-MARKER: Why is the `main` method static?]:
 * The JVM is an external software. If `main` were not static, the JVM would have to create an object 
 * of the class just to start the program, which is impossible since it doesn't know what constructors 
 * exist. `static` allows the JVM to execute the method directly using the class name (`ClassName.main()`).
 */

// ⭐️👀 1. Direct Access : COMPILER ERROR ❌

class Demo {
    int num = 10; // Non-static (instance) variable

    void normalMethod() { } // Non-static method

    static void myStaticMethod() {
        // System.out.println(num); // ❌ COMPILER ERROR: non-static variable num cannot be referenced from a static context
        // normalMethod();          // ❌ COMPILER ERROR: non-static method normalMethod() cannot be referenced from a static context
    }
}

// ⭐️👀 2. Indirect Access (Via Object Creation) : WORKS PERFECTLY ✅

class Demo2 {
    int num = 10; // Non-static variable

    void normalMethod() {
        System.out.println("Hello");
    }

    static void myStaticMethod() {
        Demo2 obj = new Demo2(); // Create an object
        
        System.out.println(obj.num); // ✅ WORKS! (Accessed via object)
        obj.normalMethod();          // ✅ WORKS! (Called via object)
    }
}


// ===============================================================================================
// EXAM CODE: CONSTRUCTOR CHAINING (The Domino Effect) & VARIABLE SHADOWING
// ===============================================================================================
class StudentProfile {
    String name;
    int age;
    int rollNumber;

    // 1. No-Arg Constructor calls the 1-Arg
    StudentProfile() {
        this("Unknown"); 
        System.out.println("Default initialized");
    }

    // 2. 1-Arg calls the 2-Arg
    StudentProfile(String name) {
        this(name, 0); 
    }

    // 3. 2-Arg calls the Master Constructor
    StudentProfile(String name, int age) {
        this(name, age, 0); 
    }

    // 4. MASTER CONSTRUCTOR (The only one that actually assigns memory)
    StudentProfile(String name, int age, int rollNumber) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        System.out.println("Master Constructor executed. Heap memory assigned.");
    }


    // ⭐️⭐️ To create deep copy: Copy Constructor (Creates a Deep COPY)
    StudentProfile(StudentProfile original) {
        this.name = original.name;
        this.rollNumber = original.rollNumber;
    }
}

// ===============================================================================================
// EXAM CODE: STATIC & FINAL MECHANICS
// ===============================================================================================

class UniversityStudent {
    String name; // Instance Variable (Each object gets its own)
    
    static String college; // Class Variable (Only one exists in memory)
    static final double PASSING_MARKS = 33.0; // Global Constant
    
    // Static block executes ONCE upon class load
    static {
        college = "AKTU"; 
        System.out.println("Static Block Executed: College initialized.");
    }

    UniversityStudent(String name) {
        this.name = name;
    }

    static void printCollegeInfo() {
        System.out.println("College: " + college);
        // 💫👀System.out.println(name); // COMPILER ERROR: Static methods cannot access instance variables!
    }
}

// AktuUnitOneRevisedKeywords
public class B5_imp {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING REVISED CONSTRUCTORS & STATIC ===");

        // 1. CONSTRUCTOR CHAINING EXECUTION
        StudentProfile s1 = new StudentProfile(); 
        System.out.println("s1 initialized via chaining: " + s1.name); // Prints "Unknown"
        
        // 2. ⭐️⭐️ DEEP COPY EXECUTION
        StudentProfile s2 = new StudentProfile("Priyanshu", 101);
        StudentProfile deepCopy = new StudentProfile(s2); // Deep Copy created via Copy Constructor
        deepCopy.name = "HackedName";
        System.out.println("Deep Copy modified, original remains safe: " + s2.name); // Prints "Priyanshu"

        // 3. ACCESSING STATIC DATA
        // BEST PRACTICE: ⭐️💫 Access static variables/methods via the Class Name, not an object reference.
        UniversityStudent.printCollegeInfo(); 
        
        // Changing static data changes it for ALL objects instantly.
        UniversityStudent.college = "IIT Delhi"; 
    }
}