/* ============================================================================
 * LECTURE 16 (SUPPLEMENT): THE 4 TYPES OF INHERITANCE (DEEP DIVE)
 * ============================================================================
 * CORE PHILOSOPHY & FIRST PRINCIPLES:
 * 1. The Inheritance Tree: The JVM maps out inheritance like a family tree. 
 * When a child class calls a method, the JVM checks the child first. If it's 
 * not there, it travels UP the tree (to the parent, then grandparent) until it 
 * finds the method.
 * 2. Code Reusability vs Ambiguity: We want maximum reusability, but the JVM 
 * violently rejects Ambiguity. If the JVM's path UP the tree ever splits into 
 * two confusing paths, it halts compilation immediately (The Diamond Problem).
 * ============================================================================
 */

public class L16Supplement {

    // ====================================================================
    // 1. SIMPLE (SINGLE) INHERITANCE
    // ====================================================================
    /*
     * THE HIERARCHY:
     * [ Parent A ]      (e.g., Student)
     * |
     * v
     * [ Child B ]       (e.g., EngineeringStudent)
     *
     * LOGIC: One child inherits from exactly ONE parent. 
     * The child gets everything from the parent (that isn't private).
     */
    
    static class Student {
        void markAttendance() {
            System.out.println("Attendance marked.");
        }
    }

    static class EngineeringStudent extends Student {
        void attendLab() {
            System.out.println("Engineering Lab attended.");
        }
    }


    // ====================================================================
    // 2. MULTILEVEL INHERITANCE
    // ====================================================================
    /*
     * THE HIERARCHY:
     * [ Grandparent A ]    (e.g., Student)
     *       |
     *       v
     * [ Parent B ]      (e.g., EngineeringStudent)
     *       |
     *       v
     * [ Child C ]       (e.g., CseStudent)
     *
     * LOGIC: The inheritance flows down a vertical chain. 
     * First Principles: Does Child C inherit directly from Grandparent A? 
     * Mathematically, yes! Because C inherits from B, and B already contains 
     * A's properties. Therefore, C gets B's methods AND A's methods.
     */
    
    static class CseStudent extends EngineeringStudent {
        void attendCseLab() {
            System.out.println("Coding in CSE Lab.");
        }
    }


    // ====================================================================
    // 3. HIERARCHICAL INHERITANCE
    // ====================================================================
    /*
     * THE HIERARCHY:
     *       [ Parent A ]             (e.g., Student)
     *       /        \
     *      v          v
     * [ Child B ]    [ Child C ]     (e.g., EngineeringStudent & MedicalStudent)
     *
     * LOGIC: ONE parent has MULTIPLE independent children. 
     * First Principles: Child B and Child C are "siblings". They both share 
     * the traits of Parent A, but they CANNOT access each other's traits.
     * An EngineeringStudent cannot access MedicalStudent methods.
     */

    static class MedicalStudent extends Student {
        void attendAnatomyLab() {
            System.out.println("Anatomy Lab attended.");
        }
    }


    // ====================================================================
    // 4. MULTIPLE INHERITANCE (BANNED IN JAVA) & THE DIAMOND PROBLEM
    // ====================================================================
    /*
     * THE HIERARCHY (THE DIAMOND):
     * [ Parent A ]      [ Parent B ]
     *           \        /
     *            v      v
     *          [ Child C ] 
     *
     * LOGIC: ONE child tries to inherit from TWO parents simultaneously.
     * * * WHY DID JAVA OUTRIGHT BAN THIS FOR CLASSES? (THE DIAMOND PROBLEM)
     * Let's trace the JVM's execution logic:
     * 1. Imagine `ParentA` has `void show() { print("A"); }`
     * 2. Imagine `ParentB` has `void show() { print("B"); }`
     * 3. `Child C` extends both A and B. 
     * 4. We write: `ChildC obj = new ChildC(); obj.show();`
     * 5. THE JVM PANICS: "I traveled UP the tree, but the path split! Do I 
     * execute ParentA's show() or ParentB's show()?! Both are equally valid!"
     * * Because the JVM resolves method calls dynamically at Run-Time, it cannot 
     * handle this Ambiguity. Rather than guessing and breaking your application, 
     * Java throws a Compile-Time Syntax Error.
     */

    static class ParentA {
        void show() { System.out.println("Show A"); }
    }

    static class ParentB {
        void show() { System.out.println("Show B"); }
    }

    // UNCOMMENTING THE BELOW LINE CAUSES A FATAL COMPILER SYNTAX ERROR:
    // static class ChildC extends ParentA, ParentB { } 
    
    /*
     * THE SOLUTION: 
     * How do we achieve Multiple Inheritance safely in Java? 
     * By using INTERFACES (covered in future lectures). Interfaces only provide 
     * the "blueprint" of the method (no body), forcing the Child class to write 
     * its own code. This completely eliminates the Ambiguity for the JVM!
     */


    public static void main(String[] args) {
        
        System.out.println("--- MULTILEVEL INHERITANCE TEST ---");
        CseStudent cseObj = new CseStudent();
        
        // JVM traverses UP the chain to find these methods:
        cseObj.attendCseLab();      // Found in CseStudent (Self)
        cseObj.attendLab();         // Found in EngineeringStudent (Parent)
        cseObj.markAttendance();    // Found in Student (Grandparent)

        
        System.out.println("\n--- HIERARCHICAL INHERITANCE TEST ---");
        MedicalStudent medObj = new MedicalStudent();
        
        medObj.attendAnatomyLab();  // Self
        medObj.markAttendance();    // Parent
        
        // medObj.attendLab(); 
        // COMPILER ERROR: MedicalStudent cannot access EngineeringStudent's methods!
    }
}
