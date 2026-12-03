// 1️⃣ This is a CLASS
// A class is just a design.
// It does NOT create anything by itself.

// “Student is an abstract concept which is represented using a class. 
// When we create a specific student like Rahul with actual values, that becomes an object (It becomes absolute). 
// The class is the blueprint, and the object is the real instance created from that blueprint.”

class Student {

    // These are variables that every student will have.
    String name;   // By default → null
    int rollNo;    // By default → 0

    // This is a CONSTRUCTOR.
    // It runs when we create a student.
    Student(String n, int r) {
        name = n;      // Put given name inside student
        rollNo = r;    // Put given roll number inside student
    }
}


// 2️⃣ Program starts here
public class N1_OOPS  {

    public static void main(String[] args) {

        // ----------------------------------
        // Only creating a reference variable
        // ----------------------------------

        Student s0;

        // This does NOT create a student.
        // It only creates a variable named s0.
        // Right now s0 = null (points to nothing).


        // ----------------------------------
        // Creating a real student object
        // ----------------------------------

        Student s1 = new Student("Rahul", 12);

        /*
            What happens here step by step:

            1. "new Student()" creates a real student in memory (heap).
            2. First, Java gives default values:
                   name = null
                   rollNo = 0
            3. Then constructor runs:
                   name = "Rahul"
                   rollNo = 12
            4. The address of that student is stored in s1.

            NOTE: new returns the address (reference) of the object it creates.
            NOTE: the object itself has no name. Object = unnamed block of memory in heap. 
                   Reference variable = named variable in stack that points to object.
            NOTE: new allocates memory dynamically (At runtime). 
                    (Extra knowlge: Static memory allcn is at compile time) Eg: int x = 5;
            NOTE: • Student (after new) tells Java what type of object to create.
                  • Student() means call the constructor of the Student class to initialize that object.
                  so new student() means “Create an object whose class type is Student and call its constructor.”
            NOTE: The Student on the left declares the type of the reference variable, 
                    which can store the address of Student-type objects and ensures type safety (store only address of student type object).

            Important:
            - The real student is in HEAP.
            - s1 is just holding the address.
            - s1 is NOT the student itself.
        */


        // ----------------------------------
        // Another reference to same student
        // ----------------------------------

        Student s2 = s1;

        /*
            No new student is created.

            Now:
            s1 and s2 both point to SAME student.

            So there is only ONE student in memory.
        */


        // If we change using s2
        s2.name = "Priyanshu";

        // s1 will also see this change
        // because both point to same student


        // ----------------------------------
        // Creating object without storing it
        // ----------------------------------

        new Student("Temporary", 99);

        /*
            A student is created.
            But no variable is storing its address.
            So we cannot use it later.
            It will be removed automatically by Java.
        */


        // ----------------------------------
        // Making reference null
        // ----------------------------------

        s1 = null;

        /*
            Now s1 is not pointing to student.
            If no variable points to that student,
            Java will delete it from memory automatically.
        */
    }
}