/**
 * ========================================================================================
 * MASTER LECTURE: IMMUTABLE CLASSES, DEFENSIVE COPYING & MEMORY ISOLATION
 * ========================================================================================
 * CORE OBJECTIVE:
 * To completely deconstruct the architecture of an Immutable Class in Java. We will move 
 * beyond the basic rules (private, final) and tackle the "Mutable Reference Trap" using 
 * Deep Copying and Defensive Copying mechanics to achieve absolute memory isolation.
 *
 * FIRST PRINCIPLES: WHAT IS IMMUTABILITY?
 * ----------------------------------------------------------------------------------------
 * An object is completely immutable if its state (variables) and behavior (methods) 
 * CANNOT be altered by any external force after the constructor finishes executing.
 *
 * THE "WHY": THREAD SAFETY (The Ultimate Goal)
 * In multi-threaded environments, multiple threads accessing and modifying the same 
 * object simultaneously leads to catastrophic "Race Conditions." Immutable objects 
 * natively solve this: if an object cannot be changed, infinite threads can read it 
 * simultaneously without ever causing a data collision.
 *
 * ========================================================================================
 * PHASE 1: THE BASIC RULES OF IMMUTABILITY (The Mindset)
 * ========================================================================================
 * 1. Restrict Overriding: Mark the class as `final`. No child class can inherit it 
 * and secretly alter its methods (e.g., overriding a method to mutate state).
 * 2. Restrict Direct Access: Mark all fields as `private`.
 * 3. Restrict Reassignment: Mark all fields as `final`. They can only be assigned ONCE.
 * 4. No Setters: Completely remove `setX()` methods.
 * 5. Constructor Initialization: Force all state to be injected via the constructor.
 *
 * ========================================================================================
 * PHASE 2: THE "MUTABLE REFERENCE" TRAP (The Shallow Copy Disaster)
 * ========================================================================================
 * Primitives (int, double) live on the Stack (or embedded in the object) and are safely 
 * copied by value. `String` is an Object, but it is natively immutable in Java, so it 
 * is safe.
 * * THE DANGER: What if your immutable class holds a custom, MUTABLE object (like `College`)?
 * If you blindly assign the reference in the constructor, or return the reference in a 
 * getter, you have handed the "keys to the castle" to the outside world.
 *
 * ASCII MEMORY DIAGRAM: THE SHALLOW COPY TRAP (Returning `this.college`)
 * +--------------------+           +---------------------------------------------+
 * | STACK MEMORY       |           | HEAP MEMORY                                 |
 * |--------------------|           |                                             |
 * | reference 's1'     | --------> | [Student Object (Immutable?)]               |
 * |                    |           | -> private final int age = 28               |
 * |                    |           | -> private final College college ---+       |
 * |                    |           +-------------------------------------|-------+
 * |                    |                                                 |
 * | s1.getCollege()    |                                                 v
 * | reference 'temp'   | --------------------------------------> [College Object (MUTABLE!)]
 * +--------------------+                                         | -> name = "IIT Guwahati"|
 * +-------------------------+
 * DEEP MECHANIC: Because `getCollege()` returned the exact memory address of the internal 
 * College object, external code can now execute `temp.setName("IIT Bombay")`. 
 * The Student object's internal state is completely destroyed. It is NOT immutable.
 *
 * ========================================================================================
 * PHASE 3: DEFENSIVE COPYING (The Deep Copy Solution)
 * ========================================================================================
 * To achieve true immutability, we must sever the reference pointers. 
 * - In the Constructor: Do not trust the reference passed in. Create a brand NEW Object 
 * using the passed values.
 * - In the Getter: Do not return your internal reference. Create a brand NEW Object 
 * using your internal values and return that.
 *
 * ASCII MEMORY DIAGRAM: THE DEFENSIVE COPY MECHANIC
 * +--------------------+           +---------------------------------------------+
 * | STACK MEMORY       |           | HEAP MEMORY                                 |
 * |--------------------|           |                                             |
 * | reference 's1'     | --------> | [Student Object]                            |
 * |                    |           | -> private final College college ---+       |
 * |                    |           +-------------------------------------|-------+
 * |                    |                                                 v
 * | s1.getCollege()    |                            [ISOLATED Internal College Object]
 * | reference 'temp'   | --------+                  | -> name = "IIT Guwahati"       |
 * +--------------------+         |                  +--------------------------------+
 *                                v
 * [BRAND NEW College Object returned by Getter]
 * | -> name = "IIT Guwahati"                  |
 * +-------------------------------------------+
 * Now, if `temp.setName("IIT Bombay")` is called, it only modifies the isolated copy!
 *
 * ========================================================================================
 * EXECUTABLE PROOF & EXECUTION TRACE
 * ========================================================================================
 */

// 1. The Mutable Class (The vulnerability)
class College {
    private String name;
    private String address;

    public College(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Mutable Setters available!
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    
    public void setAddress(String address) { this.address = address; }
    public String getAddress() { return address; }
}

// 2. The Truly Immutable Class
// Rule 1: Mark class as final to prevent inheritance overrides.
final class ImmutableStudent {
    
    // Rule 2 & 3: Private and Final fields.
    private final int age;
    private final String name; // String is inherently immutable, safe to assign directly.
    private final College college; // MUTABLE object! Requires Defensive Copying.

    // Rule 5: Constructor Initialization
    public ImmutableStudent(int age, String name, College externalCollege) {
        this.age = age;
        this.name = name;
        
        // DEEP MECHANIC: Defensive Copying in the Constructor
        // We DO NOT do: `this.college = externalCollege;` (Shallow Copy)
        // Instead, we extract the values and create a BRAND NEW memory allocation.
        this.college = new College(externalCollege.getName(), externalCollege.getAddress());
    }

    // Rule 4: No Setters anywhere in this class.

    public int getAge() {
        return age;
    }

    public String getName() {
        return name; // Returning String is safe.
    }

    // DEEP MECHANIC: Defensive Copying in the Getter
    public College getCollege() {
        // We DO NOT do: `return this.college;` 
        // We instantiate a completely NEW object mirroring our internal state and return its pointer.
        return new College(this.college.getName(), this.college.getAddress());
    }
}

public class L21 {

    public static void main(String[] args) {
        
        System.out.println("==========================================================");
        System.out.println("PHASE 1: INSTANTIATION & MEMORY ISOLATION");
        System.out.println("==========================================================");
        
        // Step 1: Create a mutable College object in Heap Memory.
        College externalCollege = new College("IIT Guwahati", "Assam");
        
        // Step 2: Inject it into our Immutable Student.
        // The constructor creates a clone. 'externalCollege' is now structurally severed.
        ImmutableStudent student = new ImmutableStudent(20, "Aditya", externalCollege);
        
        System.out.println("Original Student College: " + student.getCollege().getName());


        System.out.println("\n==========================================================");
        System.out.println("PHASE 2: THE HACKING ATTEMPT (Testing the Defenses)");
        System.out.println("==========================================================");
        
        // Attack Vector 1: Try to mutate via the original injected reference.
        externalCollege.setName("IIT Delhi");
        
        // Attack Vector 2: Try to mutate by capturing the getter's reference.
        // student.getCollege() returns a NEW memory address, which 'hackedReference' points to.
        College hackedReference = student.getCollege();
        hackedReference.setName("IIT Bombay");
        
        // Logical Proof: 
        // - Attack 1 changed the isolated 'externalCollege' object.
        // - Attack 2 changed the isolated clone returned by the getter.
        // - The internal `this.college` inside the Student object remains untouched!
        
        System.out.println("Student College after attacks: " + student.getCollege().getName()); 
        // Output MUST be: IIT Guwahati
        
        System.out.println("External Reference state: " + externalCollege.getName()); 
        // Output: IIT Delhi
        System.out.println("Hacked Getter Reference state: " + hackedReference.getName()); 
        // Output: IIT Bombay
        
        System.out.println("\nCONCLUSION: Absolute memory isolation achieved. The Student object is Purely Immutable.");
    }
}