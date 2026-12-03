// ===========================================================
// WHY "SIZE OF Student DATATYPE" RELATES TO REFERENCE SIZE
// ===========================================================


// 1️⃣ Define a class (user-defined datatype)

class Student {
    String name;   // reference to a String object
    int rollNo;    // primitive value
}



// 2️⃣ Program starts here

public class N3_Doubt {

    public static void main(String[] args) {

        // ---------------------------------------------------
        // PRIMITIVE DATATYPE EXAMPLE
        // ---------------------------------------------------

        int x;

        // int is a primitive datatype.
        // Variable x directly stores the actual integer value.

        // Memory idea:
        //
        // STACK
        // x = 10
        //
        // So asking "size of int" makes sense:
        // int = 4 bytes



        // ---------------------------------------------------
        // CLASS DATATYPE EXAMPLE
        // ---------------------------------------------------

        Student s1;

        // Student is a USER-DEFINED DATATYPE (a class type).
        // But variables of class type do NOT store the object.

        // Instead, they store the ADDRESS (reference) of an object.

        // So s1 only holds a reference.



        // ---------------------------------------------------
        // OBJECT CREATION
        // ---------------------------------------------------

        s1 = new Student();

        // What happens here:

        // 1. new Student() creates a Student object in HEAP.
        // 2. Default values assigned:
        //        name = null
        //        rollNo = 0
        // 3. Constructor (if any) runs.
        // 4. new returns the ADDRESS of that object.
        // 5. That address is stored in s1.



        // ---------------------------------------------------
        // MEMORY VIEW
        // ---------------------------------------------------

        /*
            STACK                     HEAP

            s1  -----------►      Student Object
                                 name = null
                                 rollNo = 0
        */

        // s1 stores only the ADDRESS.



        // ---------------------------------------------------
        // KEY RULE THAT RESOLVES THE CONFUSION
        // ---------------------------------------------------

        // Primitive type variable → stores VALUE
        // Reference type variable → stores ADDRESS



        // ---------------------------------------------------
        // FINAL ANSWER TO THE QUESTION
        // ---------------------------------------------------

        // Question: What is the size of Student datatype?

        // Since Student is a class type,
        // a variable of type Student stores a REFERENCE.

        // Typical reference size on 64-bit JVM ≈ 8 bytes.

        // So:
        //
        // Student s1  → about 8 bytes (reference size)
        //
        // The actual Student object is much larger
        // because it contains fields and object header.

    }
}