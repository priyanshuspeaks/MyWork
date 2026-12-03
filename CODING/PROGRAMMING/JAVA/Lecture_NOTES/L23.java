/**
 * ========================================================================================
 * MASTER LECTURE: JAVA ENUMS (EXPLAINED SIMPLY & DEEPLY)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To understand that an `enum` is NOT a new data type. It is just a regular Java Class 
 * wearing a disguise. We will learn why they exist, how the compiler translates them, 
 * and how to give them super-powers (variables and methods).
 *
 * FIRST PRINCIPLES: THE DARK AGES (Why do we need Enums?)
 * ----------------------------------------------------------------------------------------
 * Imagine building a Payment System. A payment can only be: SUCCESS, FAILED, or PENDING.
 * * THE INTEGER PROBLEM ("Identity Theft"):
 * If we use integers: `int SUCCESS = 1; int FAILED = 2;`
 * - Problem: What if a tired programmer types `status = 100;`? The compiler won't stop them, 
 * but the app will crash at runtime. 
 * - Problem: What if `Role.ADMIN = 1` and `Status.SUCCESS = 1`? You could accidentally 
 * compare a User Role to a Payment Status, and Java would say "True! 1 equals 1!"
 *
 * THE STRING PROBLEM ("The Typo Trap"):
 * If we use Strings: `String SUCCESS = "SUCCESS";`
 * - Problem: Strings are slow to compare.
 * - Problem: Typos. Someone might check `if(status == "success")` (lowercase 's'). It fails.
 *
 * THE ENUM SOLUTION: 
 * An Enum locks down the choices. If you create `enum Status { SUCCESS, FAILED }`, 
 * a variable of type `Status` can ONLY hold those exact words. You cannot pass it an 
 * integer, you cannot pass it a random String. It guarantees 100% Type Safety.
 *
 * ========================================================================================
 * VISUALIZATION 1: THE COMPILER'S SECRET (What happens behind your back)
 * ========================================================================================
 * When you type this simple code:
 * `enum Direction { NORTH, SOUTH }`
 * * The Java Compiler panics and says, "The JVM doesn't know what an 'enum' is! I need to 
 * translate this into a normal Java Class!" Here is exactly what it writes behind your back:
 *
 * final class Direction extends Enum<Direction> {
 * // 1. It makes your constants public, static, and final Objects.
 * public static final Direction NORTH = new Direction("NORTH", 0);
 * public static final Direction SOUTH = new Direction("SOUTH", 1);
 * * // 2. It creates a hidden array to hold all of them.
 * private static final Direction[] $VALUES = { NORTH, SOUTH };
 * * // 3. THE MOST IMPORTANT PART: It makes the constructor PRIVATE.
 * private Direction(String name, int ordinal) { super(name, ordinal); }
 * }
 * * WHY A PRIVATE CONSTRUCTOR? (High chance of forgetting)
 * If the constructor was public, anyone could write `new Direction()` in the `main` method 
 * and create a fake direction like "NORTHEAST". By making it private, Java guarantees that 
 * the ONLY objects of `Direction` that will EVER exist in the Heap memory are the ones 
 * the compiler created (`NORTH` and `SOUTH`). The list is permanently locked.
 *
 * ========================================================================================
 * VISUALIZATION 2: WHY `==` WORKS PERFECTLY FOR ENUMS
 * ========================================================================================
 * In normal objects, `==` is dangerous because it compares memory addresses, not actual data.
 * But for Enums, `==` is PERFECT and extremely fast. 
 * * STACK MEMORY                   HEAP MEMORY
 * +--------------------+         +-------------------------------------+
 * | Direction d1       | ------> | [Direction Object] name: "NORTH"    |
 * | Direction d2       | ------> | (There is literally only ONE of     |
 * +--------------------+         |  these in the entire universe!)     |
 * +-------------------------------------+
 * Because the constructor is private, there are no duplicate "NORTH" objects. 
 * So if `d1` is NORTH and `d2` is NORTH, they MUST be pointing to the exact same physical 
 * object in the Heap. Therefore, `d1 == d2` is safe, fast, and highly recommended.
 *
 * ========================================================================================
 * EXECUTABLE PROOF & ADVANCED ENUM MASTERCLASS
 * ========================================================================================
 */

// We want our directions to hold their specific degree (e.g., North is 0 degrees).
// Since an enum is just a class, we can give it variables and constructors!
enum Direction {
    
    // ------------------------------------------------------------------------------------
    // PHASE 1: THE OBJECTS (Calling the private constructor)
    // ------------------------------------------------------------------------------------
    // These are actually calling the constructor below. 
    // The `{ ... }` block is an Anonymous Class overriding the abstract `move()` method.
    NORTH(0) {
        @Override
        public void move() { System.out.println("Moving UP (y + 1)"); }
    },
    SOUTH(180) {
        @Override
        public void move() { System.out.println("Moving DOWN (y - 1)"); }
    },
    EAST(90) {
        @Override
        public void move() { System.out.println("Moving RIGHT (x + 1)"); }
    },
    WEST(270) {
        @Override
        public void move() { System.out.println("Moving LEFT (x - 1)"); }
    }; // The semicolon is MANDATORY here because code follows it.

    // ------------------------------------------------------------------------------------
    // PHASE 2: THE STATE (Variables and Constructors)
    // ------------------------------------------------------------------------------------
    // We make it private and final so it can't be hacked/changed after creation.
    private final int degree; 

    // REMEMBER: Enum constructors are IMPLICITLY private. 
    // If you type `public Direction`, the compiler will throw an error.
    Direction(int degree) {
        this.degree = degree;
    }

    public int getDegree() {
        return this.degree;
    }

    // ------------------------------------------------------------------------------------
    // PHASE 3: POLYMORPHISM (Shape-Shifting Methods)
    // ------------------------------------------------------------------------------------
    // By putting an abstract method here, we FORCE every single direction above 
    // to write its own specific version of the `move()` method.
    public abstract void move();
}


public class L23 {

    public static void main(String[] args) {
        
        System.out.println("==========================================================");
        System.out.println("PHASE 4: THE BUILT-IN METHODS (The Free Tools)");
        System.out.println("==========================================================");
        
        Direction myDir = Direction.EAST;
        
        // 1. name(): Returns the exact string name. 
        // Note: You CANNOT override name(). It is marked `final` inside the Enum class.
        System.out.println("1. Exact Name: " + myDir.name()); // Output: EAST
        
        // 2. toString(): Also returns the exact name by default.
        // Difference: You CAN override toString() if you want it to print "East Direction" instead.
        System.out.println("2. toString(): " + myDir.toString()); 
        
        // 3. ordinal(): Returns the index (0 for North, 1 for South, 2 for East).
        // TEACHER'S WARNING: Never use ordinal() for logic in your code! If a junior developer 
        // rearranges the order of the Enum at the top, all your index logic will break!
        System.out.println("3. Ordinal (Index): " + myDir.ordinal()); 


        System.out.println("\n==========================================================");
        System.out.println("PHASE 5: THE COMPILER'S SECRET METHODS (`values` & `valueOf`)");
        System.out.println("==========================================================");
        // These methods do NOT come from the parent `java.lang.Enum` class. 
        // The compiler secretly writes them specifically for your `Direction` class.
        
        // A) valueOf(String): Converts a string into the actual Enum object.
        // Useful when reading from a database or API. (MUST exactly match the case).
        Direction parsedDir = Direction.valueOf("NORTH");
        System.out.println("Parsed from String: " + parsedDir.name());
        
        System.out.println("\n--- Iterating the Enum ---");
        // B) values(): Returns an array of all the constants.
        // TRICKY INTERVIEW QUESTION: Why does values() return a "clone" of the internal array?
        // Answer: Security. If it returned the real internal array, a hacker could write:
        // `Direction.values()[0] = null;` and destroy the enum! By returning a clone, the real array is safe.
        for (Direction d : Direction.values()) {
            System.out.print(d.name() + " -> ");
            d.move(); // Triggers the unique polymorphic method for each object!
        }
        
        System.out.println("\n==========================================================");
        System.out.println("PHASE 6: ACCESSING CUSTOM STATE");
        System.out.println("==========================================================");
        
        // Accessing the custom variable we injected via the constructor.
        System.out.println("The degree of SOUTH is: " + Direction.SOUTH.getDegree() + "°"); 
    }
}



/**
 * ========================================================================================
 * MASTER VISUALIZATION: THE EXACT STACK & HEAP ARCHITECTURE OF ENUMS
 * ========================================================================================
 * CORE OBJECTIVE:
 * To recreate the exact whiteboard diagram the teacher drew to explain how Enum constants, 
 * custom state (degrees), the secret `$VALUES` array, and local reference pointers 
 * physically interact in RAM.
 *
 * THE SCENARIO:
 * We compiled this Enum: 
 * enum Direction { NORTH(0), SOUTH(180), EAST(90), WEST(270); private int degree; ... }
 * And we ran this code in `main()`: 
 * Direction d = Direction.NORTH;
 *
 * ========================================================================================
 * THE TEACHER'S RAM DIAGRAM
 * ========================================================================================
 * * STACK MEMORY                                HEAP MEMORY
 * +-----------------------+               +-------------------------------------------------+
 * | [Static References]   |               | [Enum Objects - Created once at Class Load]     |
 * |                       |               |                                                 |
 * | Direction.NORTH       | ------------> | { Object 1: Direction }                         |
 * |                       |               |   -> name: "NORTH"                              |
 * |                       |               |   -> degree: 0                                  |
 * |                       |               +-------------------------------------------------+
 * | Direction.SOUTH       | ------------> | { Object 2: Direction }                         |
 * |                       |               |   -> name: "SOUTH"                              |
 * |                       |               |   -> degree: 180                                |
 * |                       |               +-------------------------------------------------+
 * | Direction.EAST        | ------------> | { Object 3: Direction }                         |
 * |                       |               |   -> name: "EAST"                               |
 * |                       |               |   -> degree: 90                                 |
 * |                       |               +-------------------------------------------------+
 * | Direction.WEST        | ------------> | { Object 4: Direction }                         |
 * |                       |               |   -> name: "WEST"                               |
 * |                       |               |   -> degree: 270                                |
 * |                       |               +-------------------------------------------------+
 * |                       |
 * |                       |               +-------------------------------------------------+
 * | [The Secret Array]    |               | [The Compiler-Generated Array Object]           |
 * | Direction.$VALUES     | ------------> | { Object 5: Direction[] }                       |
 * |                       |               |   -> Index 0: (Pointer to Object 1)             |
 * |                       |               |   -> Index 1: (Pointer to Object 2)             |
 * |                       |               |   -> Index 2: (Pointer to Object 3)             |
 * |                       |               |   -> Index 3: (Pointer to Object 4)             |
 * +-----------------------+               +-------------------------------------------------+
 * * +-----------------------+
 * | [Local Variables]     |
 * |                       |
 * | reference 'd'         | ---------+
 * | (from main method)    |          |
 * +-----------------------+          |
 * |
 * |    (Points to the exact same physical memory block!)
 * +--> { Object 1: Direction (NORTH) }
 *
 * ========================================================================================
 * DEEP MECHANICS EXTRACTED FROM THE DIAGRAM:
 * ========================================================================================
 * 1. The Singleton Guarantee: Look at the Heap. There is ONLY ONE Object 1 ("NORTH") in 
 * existence. When you type `Direction d = Direction.NORTH`, Java DOES NOT create a new 
 * object. It just creates a new remote control (`d` on the Stack) pointing to the 
 * existing TV (Object 1 on the Heap).
 *
 * 2. The $VALUES Array Architecture: The array does NOT store the objects themselves. 
 * It stores *reference pointers* (memory addresses) to Object 1, 2, 3, and 4.
 *
 * 3. The `values()` Clone Mechanic: When you call `Direction.values()`, the JVM goes to 
 * Object 5, creates a *brand new Array Object* in the Heap, copies the 4 reference 
 * pointers into it, and hands you the new array. That is why the original `$VALUES` 
 * is completely safe from hackers.
 */


// ⭐️My learnings:

// When you define your own constructor in an enum, it replaces the default one, but it is still implicitly private. 
// Java ensures that enum constructors cannot be public or protected, so object creation remains restricted.

// Enum constructor → always private → only JVM can call
// Each enum constant = calls constructor once


// We use valueOf() when we receive data as a string (from user input, API, file, etc.) 
// and need to convert it into an enum constant so we can use it safely in our program logic.