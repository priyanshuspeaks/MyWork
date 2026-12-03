/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT I - BATCH 4 (REVISED 100% BULLETPROOF EDITION)
 * =======================================================================================================
 * TOPICS COVERED: Array Memory Mechanics, ArrayIndexOutOfBoundsException, Functions/Methods, 
 * Method Overloading, Recursion, Object-Oriented Programming (Classes vs. Objects), The `new` keyword.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: ARRAY MEMORY ARCHITECTURE & SECURITY
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: How are Arrays stored in Memory? (Stack vs Heap)]:
 * In Java, primitive variables are stored directly in the Stack memory, while non-primitive objects
 * (like Arrays) are dynamically allocated in the Heap memory. 
 * -> When you write: `int[] arr = new int[5];`
 *    1. The JVM creates a Reference Variable (`arr`) in the STACK.
 *    2. The JVM allocates a contiguous block of memory for 5 integers in the HEAP.
 *    3. The Reference Variable acts as a pointer, storing the starting address of the Heap block.
 * -> The JVM achieves O(1) random access using the formula: Base_Address + (Data_Type_Size * Index).
 *
 * [EXAM 2-MARKER: ArrayIndexOutOfBoundsException]: A runtime exception thrown by the JVM to indicate 
 * that an array has been accessed with an illegal index (either negative or greater than or equal to 
 * its size). The JVM checks bounds *before* execution to prevent malicious memory corruption.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: FUNCTIONS, OVERLOADING & RECURSION
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: The Call Stack]: Methods execute using a Stack memory structure (LIFO: Last In, 
 * First Out). When a method is called, the JVM pauses the current execution, pushes a new "Frame"
 * onto the stack, and pops it off only when a `return` statement is reached.
 * 
 * [EXAM 2-MARKER: Recursion]: A programming technique where a function calls itself directly or 
 * indirectly to solve a smaller sub-problem. Every recursive function MUST have a "Base Case" to 
 * stop execution, otherwise, the Call Stack will overflow (StackOverflowError).
 *
 * [EXAM 10-MARKER: ⭐️⭐️ Method Overloading (Compile-Time Polymorphism)]: A feature that allows a class 
 * to have multiple methods with the exact same name, provided their parameter signatures differ, following ways -:
 * 1. Changing the Number of Parameters
 * 2. Changing the Data Types of Parameters
 * 3. Changing the Order of Parameters
 * (different number, data types, or sequence of parameters). The compiler binds the correct method
 * at Compile-Time.
 * * [EXAM TRAP]: You CANNOT overload a method by solely changing its return type. This causes a 
 *   Compile-Time Ambiguity Error because the JVM wouldn't know which method to execute.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: OBJECT-ORIENTED PROGRAMMING (THE BLUEPRINT VS THE REALITY)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: ⭐️ Class]: A user-defined blueprint or prototype from which objects are created. It 
 * defines the properties or fields (state/variables) and behaviors (methods) common to all objects of one type. 
 * A class is a logical construct and occupies ZERO physical memory.
 *
 * [EXAM 2-MARKER: ⭐️ Object]: A real-world, physical entity that has state and behavior. It is an 
 * instance of a class and is physically allocated in Heap memory at runtime.
 * 
 * [EXAM 10-MARKER: Explain the `new` Keyword & Object Instantiation]:
 * The `new` keyword triggers dynamic memory allocation at runtime.
 * `Student s1 = new Student();`
 * 1. Declaration (`Student s1`): Creates a reference variable on the Stack.
 * 2. Instantiation (`new Student()`): The JVM goes to the Heap and allocates physical memory for 
 *    the object's instance variables (filling them with default values like 0 or null).
 * 3. Assignment (`=`): Stores the Heap memory address inside the Stack variable `s1`.
 * -> The Dot Operator (`.`): Acts as the bridge. `s1.name` tells the JVM to go to the address stored 
 *    in s1, and fetch the 'name' field from the Heap.
 */

// ===============================================================================================
// EXAM CODE: CLASSES, OBJECTS, & METHOD OVERLOADING
// ===============================================================================================

// The Blueprint (Occupies no memory)
class Student {
    // State
    String name;
    int rollNumber;

    // Behavior
    void printDetails() {
        System.out.println("Student: " + name + " | Roll: " + rollNumber);
    }
}

// AktuUnitOneRevisedOOPAndMemory
public class B4 {

    // =========================================================================
    // EXAM CODE: METHOD OVERLOADING (Compile-Time Polymorphism)
    // =========================================================================
    
    // Base Method
    static int add(int a, int b) { 
        return a + b; 
    }
    
    // Overloaded #1: Different number of parameters
    static int add(int a, int b, int c) { 
        return a + b + c; 
    }
    
    // Overloaded #2: Different data types
    static double add(double a, double b) { 
        return a + b; 
    }

    public static void main(String[] args){
        
        System.out.println("=== EXECUTING REVISED OOP & FUNCTIONS ===");

        // ===============================================================================================
        // 1. ARRAY SECURITY DEMONSTRATION
        // ===============================================================================================
        int[] safeArray = new int[3]; 
        // safeArray[5] = 100; // Uncommenting throws ArrayIndexOutOfBoundsException immediately.
        
        // ===============================================================================================
        // 2. 2D ARRAYS (ARRAY OF REFERENCES)
        // ===============================================================================================
        // Conceptually a grid, physically an array of 3 references pointing to 3 independent arrays of size 4.
        int[][] matrix = new int[3][4]; 
        
        // ===============================================================================================
        // 3. OBJECT INSTANTIATION & THE DOT OPERATOR
        // ===============================================================================================
        // Creating two physical, distinct objects in Heap memory from the 'Student' blueprint
        Student s1 = new Student();
        Student s2 = new Student();

        // Using the dot operator (.) to bridge the Stack pointer to the Heap memory
        s1.name = "Priyanshu";
        s1.rollNumber = 101;
        
        s2.name = "Aditya";
        s2.rollNumber = 102;

        // Calling behaviors
        s1.printDetails();
        s2.printDetails();
        
        // Overloading demonstration
        System.out.println("Overloaded Add (double): " + add(10.5, 20.5));
    }
}