// ===============================================================
// MASTER SNIPPET: POLYMORPHISM EXPLAINED FROM FIRST PRINCIPLES
// ===============================================================

// Important Doubt/Rules (Polymorphism):
// Reference type → what methods you can call
// Object type    → what method actually runs



// ---------------------------------------------------------------
// STEP 1: Parent class
// ---------------------------------------------------------------

class A {

    void print() {
        System.out.println("A");
    }

}



// ---------------------------------------------------------------
// STEP 2: Child class
// ---------------------------------------------------------------

class B extends A {

    // Method overriding
    void print() {
        System.out.println("B");
    }

    void show() {
        System.out.println("Method only in B");
    }

}



// ---------------------------------------------------------------
// STEP 3: Program starts
// ---------------------------------------------------------------

public class N4_PolymorphismDoubt {

    public static void main(String[] args) {


        // =======================================================
        // NORMAL OBJECT CREATION
        // =======================================================

        B b = new B();

        /*
            Reference type = B
            Object type    = B

            Memory:

            STACK                 HEAP

            b  ------------►      B object
                                  print()
                                  show()

            Everything matches.
        */

        b.print();   // B
        b.show();    // Method only in B



        // =======================================================
        // POLYMORPHISM CASE
        // =======================================================

        A a = new B();

        /*
            Let's break this line carefully:

            A a = new B();

            A  → reference type
            a  → reference variable
            new B() → creates object of class B

            IMPORTANT:
            The object created is B.

            Memory:

            STACK                    HEAP

            a  ------------►       B object
                                   print()
                                   show()
        */



        // =======================================================
        // WHY DOES JAVA ALLOW THIS?
        // =======================================================

        /*
            Because:

            B extends A

            Meaning:

            B IS-A A

            Every B object is also an A object.

            So Java allows storing a B object
            inside a reference of type A.
        */



        // =======================================================
        // WHY DOES LEFT SIDE MATTER?
        // =======================================================

        /*
            The LEFT SIDE (reference type) controls
            what methods the variable can access.

            Compiler checks the reference type.

            Reference type = A

            Methods available in A:
                print()

            Methods available in B:
                print()
                show()
        */

        a.print();  // allowed

        // a.show(); // ❌ compile-time error

        /*
            Even though the object is B,
            the compiler only sees type A.
        */



        // =======================================================
        // WHAT ACTUALLY HAPPENS WHEN METHOD RUNS?
        // =======================================================

        /*
            Java performs two checks:

            1️⃣ Compile-time check
            -----------------------

            Compiler checks reference type.

            a.print()

            Does class A have print()?

            YES → compilation allowed.


            2️⃣ Runtime decision
            ---------------------

            JVM checks actual object type.

            Object type = B

            So JVM executes:

            B.print()

            This mechanism is called:

            Dynamic Method Dispatch
            (Runtime Polymorphism)
        */



        // =======================================================
        // OUTPUT
        // =======================================================

        a.print();

        /*
            Output:

            B

            Because runtime object = B
        */



        // =======================================================
        // IMPORTANT RULES OF POLYMORPHISM
        // =======================================================

        /*
            RULE 1

            Reference type determines
            what methods you can call.


            RULE 2

            Object type determines
            which method actually runs.


            RULE 3

            Parent reference can point
            to child object.

            Example:

            A a = new B();


            RULE 4

            Child reference cannot point
            to parent object.

            Example:

            B b = new A();   // ❌ invalid
        */



        // =======================================================
        // FINAL MEMORY MODEL
        // =======================================================

        /*
            STACK                        HEAP

            a  ----------------------►   B object
                                        print() -> B
                                        show()
        */


        // =======================================================
        // FINAL SUMMARY
        // =======================================================

        /*
            A a = new B();

            A → reference type
            a → reference variable
            B → actual object type

            Compiler checks methods using A.
            JVM runs method using B.
        */

    }

}