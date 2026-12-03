// ===========================================================
// COMPLETE SUMMARY OF ALL DOUBTS DISCUSSED
// ===========================================================


// 1️⃣ CLASS
// A class is a blueprint or design.
// It tells what variables and methods objects will have.

class Student {

    // Instance variables (each object will have its own copy)
    String name;   // default value → null
    int rollNo;    // default value → 0


    // 2️⃣ CONSTRUCTOR
    // A constructor runs when an object is created.
    // It initializes the object.

    Student(String n, int r) {
        name = n;
        rollNo = r;
    }
}



public class N2_DoubtsClear {

    public static void main(String[] args) {


        // ===================================================
        // DOUBT 1: What is Student here?
        // ===================================================

        // Student is a CLASS.
        // A class is also a USER-DEFINED DATA TYPE.



        // ===================================================
        // DOUBT 2: What is s1?
        // ===================================================

        Student s1;

        // Student → datatype
        // s1 → variable

        // Because Student is a class type,
        // s1 becomes a REFERENCE VARIABLE.

        // A reference variable stores the ADDRESS of an object.

        // Right now:
        // s1 = null
        // No object exists yet.



        // ===================================================
        // DOUBT 3: When is object created?
        // ===================================================

        s1 = new Student("Rahul", 12);

        // Object is created when "new" executes.

        // Steps internally:

        // 1. Memory allocated in HEAP
        // 2. Default values assigned
        //       name = null
        //       rollNo = 0
        // 3. Constructor runs
        //       name = "Rahul"
        //       rollNo = 12
        // 4. new returns the address
        // 5. Address stored in s1



        // ===================================================
        // DOUBT 4: Does the object have a name?
        // ===================================================

        // NO.
        // The object itself has no name.

        // s1 is just a variable storing its address.



        // ===================================================
        // DOUBT 5: What does Student on left side do?
        // ===================================================

        // In this line:

        // Student s1 = new Student();

        // Left Student → datatype of reference variable

        // It tells Java that s1 can store
        // addresses of Student objects only.


        // ===================================================
        // DOUBT 6: Why Student() after new?
        // ===================================================

        // new Student()

        // Student tells Java:
        // "create an object of Student type"

        // Student() calls the constructor
        // to initialize the object.



        // ===================================================
        // DOUBT 7: What is size of Student datatype?
        // ===================================================

        // When we write:

        // Student s1;

        // s1 stores only a REFERENCE (address).

        // Typical size of reference in 64-bit JVM ≈ 8 bytes.



        // ===================================================
        // DOUBT 8: Where does the object live?
        // ===================================================

        /*
             STACK                     HEAP

             s1  -----------►      Student object
                                  name = "Rahul"
                                  rollNo = 12
        */

        // s1 → reference variable (in stack)
        // object → real data (in heap)



        // ===================================================
        // DOUBT 9: What does "instance" mean?
        // ===================================================

        // Instance = object created from a class.

        // Object and instance mean the same thing.


        // ===================================================
        // DOUBT 10: Is Student a reference variable?
        // ===================================================

        // NO.

        // Student → reference TYPE (datatype)
        // s1      → reference VARIABLE

        // Same pattern as:

        // int x;
        // int → datatype
        // x   → variable


        // But difference is:

        // int variable → stores actual value
        // Student variable → stores address of object



        // ===================================================
        // FINAL KEY IDEAS
        // ===================================================

        // Class → blueprint
        // Student → user-defined datatype
        // s1 → reference variable
        // new → creates object
        // constructor → initializes object
        // object → stored in heap
        // reference → stored in stack

    }
}