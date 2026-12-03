/**
 * ========================================================================================
 * MASTER LECTURE: THE `java.lang.Object` CLASS (EXPLAINED SIMPLY)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To understand the "Ultimate Parent" of Java. In Java, every single class you create 
 * (like Student, Car, or BankAccount) automatically inherits from the `Object` class 
 * behind the scenes. 
 *
 * FIRST PRINCIPLES: WHY DOES THIS EXIST?
 * ----------------------------------------------------------------------------------------
 * Imagine the `Object` class as a "Universal Starter Kit." 
 * Java designers realized that no matter what kind of object you build, you will ALWAYS 
 * need a way to:
 * 1. Read its data as text (`toString`).
 * 2. Compare it to another object to see if they hold the same data (`equals`).
 * 3. Give it a unique ID number for fast searching in Data Structures (`hashCode`).
 * 4. Find out exactly what type of class it is (`getClass`).
 * 5. Make a copy of it (`clone`).
 * * Instead of forcing you to write these from scratch every time, Java puts them in the 
 * `Object` class so every new class gets them for free. But, the "free" versions are 
 * usually too basic. We have to "override" them to make them actually useful.
 *
 * ========================================================================================
 * VISUALIZATION: THE DIFFERENCE BETWEEN `==` AND `.equals()`
 * ========================================================================================
 * This is the biggest source of bugs for beginners.
 * * STACK MEMORY (Remote Controls)        HEAP MEMORY (The Actual TVs)
 * +--------------------+                +---------------------------------+
 * | reference 's1'     | -------------> | [Student Object] Name: Aditya   |
 * | reference 's2'     | -------------> | [Student Object] Name: Aditya   |
 * +--------------------+                +---------------------------------+
 * * 1. The `==` operator: 
 * Asks: "Are `s1` and `s2` pointing to the EXACT SAME TV physically?" 
 * Answer: FALSE. They are two different TVs, even if they show the same channel.
 * * 2. The default `.equals()` (from Object class):
 * Under the hood, the free version literally just uses `==`. So it also returns FALSE.
 * * 3. Our OVERRIDDEN `.equals()`:
 * Asks: "Let's ignore the remote controls. Let's look inside the TVs. Do they have 
 * the exact same Name and Age?"
 * Answer: TRUE. 
 *
 * ========================================================================================
 * THE MASTER IMPLEMENTATION & EXECUTION TRACE
 * ========================================================================================
 */
import java.util.Objects;

// To use the clone() method, we MUST add "implements Cloneable". 
// Think of "Cloneable" as a VIP Security Pass. It is an empty interface. It has no code. 
// It just signals to the JVM: "Yes, I give you permission to copy this object."
class Student implements Cloneable {
    
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // ------------------------------------------------------------------------------------
    // 1. TO-STRING: Translating Object Data to Human-Readable Text
    // ------------------------------------------------------------------------------------
    // Default behavior: Prints gibberish like `Student@15db9742` (Memory location).
    // Our Override: We tell Java exactly how to print this object so a human can read it.
    @Override
    public String toString() {
        return "Student Info -> Name: " + name + ", Age: " + age;
    }

    // ------------------------------------------------------------------------------------
    // 2. EQUALS: The 5-Step Formula for True Data Comparison
    // ------------------------------------------------------------------------------------
    @Override
    public boolean equals(Object obj) {
        // Step 1: The Fast-Track Check. 
        // Are they pointing to the exact same physical object in memory? If yes, obviously equal.
        if (this == obj) return true;
        
        // Step 2: The Null Check. 
        // Is the other object completely empty? If yes, they can't be equal. 
        // (This also prevents our code from crashing later).
        if (obj == null) return false;
        
        // Step 3: The "Apples to Oranges" Check.
        // If 'this' is a Student, and 'obj' is a Dog, they can never be equal. Stop immediately.
        if (this.getClass() != obj.getClass()) return false;
        
        // Step 4: The Safe Typecast.
        // We survived Step 3, so we are 100% sure 'obj' is a Student. 
        // Let's cast it so we can easily access its name and age variables.
        Student otherStudent = (Student) obj;
        
        // Step 5: The Actual Data Comparison.
        // Check if the ages match, AND check if the names match. 
        // We use Objects.equals() for the name to safely handle null strings.
        return this.age == otherStudent.age && Objects.equals(this.name, otherStudent.name);
    }

    // ------------------------------------------------------------------------------------
    // 3. HASHCODE: Generating the Numerical ID (The Locker Number)
    // ------------------------------------------------------------------------------------
    // WHY WE NEED THIS: Data structures like HashMap (used heavily in interviews) put 
    // objects into "buckets" based on their hashCode. 
    // 
    // THE GOLDEN RULE OF JAVA: 
    // If s1.equals(s2) is TRUE, then s1 and s2 MUST generate the exact same hashCode.
    // If you break this rule, HashMaps will completely break and lose your data.
    @Override
    public int hashCode() {
        // We use prime numbers (like 17 and 31) to scramble the name and age into a 
        // unique number. Primes help prevent two different students from accidentally 
        // getting the same ID number (which is called a "collision").
        int result = 17; 
        result = 31 * result + age; 
        result = 31 * result + (name == null ? 0 : name.hashCode()); 
        return result; 
        
        // Note: You can also use the modern shortcut: `return Objects.hash(name, age);`
    }

    // ------------------------------------------------------------------------------------
    // 4. CLONE: Making a Copy
    // ------------------------------------------------------------------------------------
    @Override
    protected Object clone() throws CloneNotSupportedException {
        // Because we implemented the "Cloneable" security pass at the top of the class,
        // super.clone() will successfully create a brand new copy of this object in Heap memory.
        return super.clone(); 
    }
}

public class L22 {

    public static void main(String[] args) throws CloneNotSupportedException {
        
        // We create two different objects in Heap memory, but they hold the exact same data.
        Student s1 = new Student("Aditya", 20);
        Student s2 = new Student("Aditya", 20);
        
        System.out.println("--- 1. toString() ---");
        // We don't even need to type `.toString()`. The println() method automatically 
        // triggers our overridden method behind the scenes.
        System.out.println(s1); 

        System.out.println("\n--- 2. equals() vs == ---");
        System.out.println("s1 == s2 (Checking physical memory): " + (s1 == s2)); // Output: false
        System.out.println("s1.equals(s2) (Checking actual data): " + s1.equals(s2)); // Output: true

        System.out.println("\n--- 3. hashCode() Golden Rule ---");
        // Because s1.equals(s2) returned true above, the hashes below MUST match perfectly.
        System.out.println("s1 Locker ID: " + s1.hashCode()); 
        System.out.println("s2 Locker ID: " + s2.hashCode()); 

        System.out.println("\n--- 4. getClass() vs instanceof ---");
        // getClass() asks: "What is your exact blueprint?"
        System.out.println("Exact Class: " + s1.getClass().getName()); // Output: Student
        
        // instanceof asks: "Do you belong to this family tree?"
        // Since Student inherits from Object, the answer is true.
        System.out.println("Is s1 part of the Object family? " + (s1 instanceof Object)); // Output: true

        System.out.println("\n--- 5. clone() ---");
        // clone() returns a generic 'Object', so we must typecast it back to a 'Student'.
        Student copiedStudent = (Student) s1.clone(); 
        
        System.out.println("Copied Student Data: " + copiedStudent); 
        System.out.println("Is the copy pointing to the same physical memory? " + (s1 == copiedStudent)); // false
    }
}