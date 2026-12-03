/**
 * ========================================================================================
 * MASTER LECTURE: JAVA GENERICS & TYPE SAFETY DEEP DIVE (THE "WHY" AND "HOW")
 * ========================================================================================
 * CORE OBJECTIVE:
 * To completely deconstruct Java Generics. We will move from the raw dangers of
 * the
 * `Object` class (ClassCastExceptions) to the absolute safety of Type
 * Parameters (`<T>`).
 * We will deeply analyze Upcasting vs. Downcasting, why compile-time errors are
 * superior
 * than Run-time error, and how to lock down our Generics using Bounded Types
 * (`extends`).
 *
 * FIRST PRINCIPLES: THE PROBLEM WITH THE `Object` CLASS
 * ----------------------------------------------------------------------------------------
 * Since `Object` is the parent of all classes, a `Box` that stores an `Object`
 * can
 * literally store anything: an Integer, Boolean, Double, a String, or a
 * Student.
 * * * THE DANGER (Loss of Type Information):
 * When you pull the value back out of the `Box`, the JVM has forgotten what it
 * originally was.
 * It just sees an `Object`. You cannot perform math on it. You cannot call
 * String methods on it.
 * You MUST "Downcast" it back to its original type: `String s = (String)
 * box.getValue();`
 *
 * * THE DISASTER (Run-Time Exception):
 * If the box actually contained an Integer (10), and you try to cast it to a
 * String, the
 * compiler won't stop you. But when the code runs, the JVM will crash with a
 * massive
 * `ClassCastException`.
 * * * THE GOLDEN RULE OF ENGINEERING:
 * "Compile-Time Errors are ALWAYS superior to Run-Time Errors."
 * A compile-time error stops a bug on your laptop. A run-time error crashes the
 * application
 * on the user's phone. Generics were invented to shift type-checking from
 * Run-Time to Compile-Time.
 *
 * ========================================================================================
 * CONCEPT 1: UPCASTING VS DOWNCASTING
 * ========================================================================================
 * * Upcasting (Safe & Automatic):
 * Converting a specific child to a general parent.
 * `Animal a = new Dog();` (A Dog IS an Animal. 100% safe. Implicit).
 * * * Downcasting (Dangerous & Manual):
 * Converting a general parent back to a specific child.
 * `Dog d = (Dog) a;` (You must manually tell the compiler: "Trust me, I know
 * this Animal
 * is actually a Dog underneath"). If you are wrong, you get a
 * ClassCastException.
 *
 * ========================================================================================
 * CONCEPT 2: INTRODUCING GENERICS `<T>` (The Placeholder)
 * ========================================================================================
 * Instead of hardcoding `Object`, we use a Type Parameter `<T>`.
 * Think of `T` as a blank variable for a Data Type.
 * When we create the object: `Box<Integer> b1 = new Box<>();`, the compiler
 * searches
 * through the entire class and replaces every `T` with `Integer`.
 * * Now, if you try to put "Hello" into `b1`, the compiler instantly throws a
 * red error line.
 * Absolute Type Safety achieved.
 *
 * ========================================================================================
 * CONCEPT 3: BOUNDED GENERICS (Setting the Limits)
 * ========================================================================================
 * What if we have a math calculator class? We want it to be generic, but it
 * shouldn't
 * accept Strings or Booleans. It should only accept Numbers (Integer, Double,
 * Float).
 * * * The Syntax: `<T extends Number>`
 * This tells the compiler: "T can be anything, AS LONG AS it is a child of the
 * `Number` class."
 *
 * * Multiple Bounds (The Teacher's Advanced Rule):
 * You can force T to extend a class AND implement multiple interfaces.
 * Syntax: `<T extends ClassName & Interface1 & Interface2>`
 * RULE: The Class Name MUST come first. You cannot write the interface before
 * the class.
 *
 * ========================================================================================
 * EXECUTABLE PROOF & UNIFIED MASTERCLASS
 * ========================================================================================
 */

// ----------------------------------------------------------------------------------------
// 1. THE GENERIC CLASS ARCHITECTURE
// ----------------------------------------------------------------------------------------
// <T> acts as a placeholder. It will be replaced by the actual type during
// object creation.
class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

// ----------------------------------------------------------------------------------------
// 2. MULTIPLE TYPE PARAMETERS (The Pair Concept)
// ----------------------------------------------------------------------------------------
// We can use multiple placeholders if the types are completely unrelated.
class Pair<T, U> {
    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public void printPair() {
        System.out.println("First: " + first + ", Second: " + second);
    }
}

// ----------------------------------------------------------------------------------------
// 3. BOUNDED TYPES (Restricting the Generic)
// ----------------------------------------------------------------------------------------
// This box ONLY accepts classes that inherit from java.lang.Number.
// If it doesn't extends Number than by default it will extends Object class.
// Thats why ealier you have access of Object class methods in it (when it
// doesn't extend anything).
class MathBox<T extends Number> {
    private T num;

    public MathBox(T num) {
        this.num = num;
    }

    // Because T is guaranteed to be a Number, we can safely call Number-specific
    // methods!
    public double getDoubleValue() {
        return num.doubleValue();
    }
}

// ----------------------------------------------------------------------------------------
// 4. MULTIPLE BOUNDS (THE INTERSECTION TYPE)
// ----------------------------------------------------------------------------------------
/**
 * DEEP MECHANIC: You can force a generic `<T>` to inherit from 1 Class AND
 * multiple Interfaces.
 * THE RULE: The Class name MUST be listed first, followed by `&` and the
 * interfaces.
 * WHY?: Java strictly enforces single-class inheritance. The compiler must
 * verify the
 * underlying memory structure of the Class first before checking the Interface
 * contracts.
 * The `<T>` acts as a strict bouncer: "Are you an Animal AND can you Swim AND
 * Fly?"
 */

// 1. The Building Blocks
class Animal {
    public void breathe() {
        System.out.println("Breathing...");
    }
}

interface Swimmable {
    void swim();
}

interface Flyable {
    void fly();
}

// 2. The Perfect Intersection Class (Satisfies all 3 bounds)
class Duck extends Animal implements Swimmable, Flyable {
    @Override
    public void swim() {
        System.out.println("Swimming...");
    }

    @Override
    public void fly() {
        System.out.println("Flying...");
    }
}

// 3. The Highly Restricted Generic Box
class UltimateHabitat<T extends Animal & Swimmable & Flyable> { // by this you are telling the Java compiler:
    // "I am building a box that can hold a type of creature T. But I will only
    // accept a T if it is an Animal AND implements Swimmable AND implements
    // Flyable."

    // "Whatever unknown type T you give me, that type T MUST implement these
    // interfaces (overide methods) to be allowed inside."
    // Here interface implemented to T and not the class. So class should not
    // overide any method.

    // Generics & Interfaces Rule:
    // The Generic Class: Just calls the methods. It does NOT @Override them.
    // The Passed-in Object: Must implement the interfaces and @Override the methods
    // to satisfy the type bounds.
    private T creature;

    public UltimateHabitat(T creature) {
        this.creature = creature;
    }

    public void triggerAll() {
        // 100% Type-Safe: The compiler mathematically GUARANTEES `creature` has
        // all three methods. No downcasting or `instanceof` checks required!
        creature.breathe();
        creature.swim();
        creature.fly();
    }
}

// ----------------------------------------------------------------------------------------
// EXECUTION TRACE
// ----------------------------------------------------------------------------------------
public class L27 {

    // A Generic Method. The <T> must be declared BEFORE the return type.
    public static <T> T returnSame(T item) { // <T> is Type Parameter
        return item;
    }

    // ✨✨Concept of Type inference - It automatically conclude the datatype entered
    // from
    // type argument and map it with T and U
    public static <T, U> void printPair(T first, U second) {
        System.out.println(first + ", " + second);
    }

    public static void main(String[] args) {

        System.out.println("==========================================================");
        System.out.println("PHASE 1: TYPE SAFETY WITH GENERICS");
        System.out.println("==========================================================");

        // We define T as Integer. The compiler replaces all T's with Integer.
        Box<Integer> intBox = new Box<>(10);

        // No Downcasting Required! The compiler knows getValue() returns an Integer.
        int result = intBox.getValue() + 5;
        System.out.println("Safe Math Operation: " + result); // Output: 15

        // intBox.setValue("Hello"); // COMPILE-TIME ERROR! Type Safety prevents
        // disasters.

        System.out.println("\n==========================================================");
        System.out.println("PHASE 2: TYPE INFERENCE & MULTIPLE PARAMETERS");
        System.out.println("==========================================================");

        // We define T as Integer, and U as String.
        // Deep Mechanic (Type Inference): Notice the empty `<>` on the right side.
        // Java is smart enough to infer the types from the left side.
        Pair<Integer, String> studentPair = new Pair<>(28, "Aditya");
        studentPair.printPair();

        System.out.println("\n==========================================================");
        System.out.println("PHASE 3: GENERIC METHODS");
        System.out.println("==========================================================");

        // The compiler infers T based on the argument provided.
        String strResult = returnSame("Backend Dev");
        Integer numResult = returnSame(404);

        System.out.println("Generic Method (String): " + strResult);
        System.out.println("Generic Method (Integer): " + numResult);

        printPair("Priyanshu", 23);

        System.out.println("\n==========================================================");
        System.out.println("PHASE 4: BOUNDED GENERICS (`extends`)");
        System.out.println("==========================================================");

        // MathBox only accepts subclasses of Number.
        MathBox<Integer> intMath = new MathBox<>(100);
        MathBox<Double> doubleMath = new MathBox<>(99.99);

        // MathBox<String> stringMath = new MathBox<>("Error"); // COMPILE-TIME ERROR!
        // String is not a Number.

        System.out.println("Double Value of Integer Box: " + intMath.getDoubleValue()); // Output: 100.0

        System.out.println("============================================================================");
        System.out.println("PHASE 5: TESTING THE GENERIC INTERSECTION (<T extends Class & Interfaces>)");
        System.out.println("============================================================================");

        // 1. The Perfect Intersection Match:
        // Duck extends Animal AND implements Swimmable, Flyable.
        // The compiler accepts this instantly.
        Duck donald = new Duck();
        UltimateHabitat<Duck> duckPond = new UltimateHabitat<>(donald);

        System.out.println("SUCCESS: Duck satisfied all 3 bounds at Compile-Time.\n");

        // 2. Proving Type Information is Preserved:
        // Because of the bounds, the compiler knows the creature can breathe, swim, and
        // fly.
        // No manual casting is needed!
        duckPond.triggerAll();

        /*
         * THE COMPILE-TIME SHIELDS (How the Bouncer blocks invalid types):
         * * UltimateHabitat<Dog> dogHouse = new UltimateHabitat<>(new Dog());
         * -> ERROR: Dog is an Animal, but does NOT implement Swimmable or Flyable.
         * * UltimateHabitat<Fish> fishTank = new UltimateHabitat<>(new Fish());
         * -> ERROR: Fish is an Animal and Swimmable, but does NOT implement Flyable.
         */
    }
}