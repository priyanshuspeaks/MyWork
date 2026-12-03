/**
 * ========================================================================================
 * MASTER LECTURE: JAVA GENERICS WILDCARDS & TYPE ERASURE (THE DEEP DIVE)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To master the exact internal mechanics of Java Generics, focusing on the danger of 
 * Arrays vs Generics (✨Covariance vs ✨Invariance), the exact necessity of Wildcards 
 * (`? extends`, `? super`), the PECS rule, and the JVM's massive secret: Type Erasure.
 *
 * ========================================================================================
 * PHASE 1: ARRAYS vs GENERICS (Covariance vs Invariance)
 * ========================================================================================
 * THE SETUP: We know `Dog extends Animal`. 
 * So, `Animal a = new Dog();` is 100% perfectly legal.
 * * * 1. THE ARRAY BEHAVIOR (COVARIANT - DANGEROUS AT RUN-TIME):
 * Can we do: `Animal[] animals = new Dog[10];`?
 * YES. Arrays in Java are "Covariant" (they remember their parent-child relationship). 
 * BUT THIS IS DANGEROUS! If I write `animals[0] = new Cat();`, the compiler says "OK, a 
 * Cat is an Animal." But at RUN-TIME, the JVM realizes the actual physical array is a 
 * `Dog[]`, and it crashes with an `ArrayStoreException`. Arrays trick the compiler!
 *
 * * 2. THE GENERICS BEHAVIOR (INVARIANT - SAFE AT COMPILE-TIME):
 * Can we do: `List<Animal> animals = new ArrayList<Dog>();`?
 * NO. Generics are "Invariant". `List<Dog>` has absolutely NO RELATIONSHIP to `List<Animal>`.
 * The parent-child link is completely severed. The compiler immediately throws an error, 
 * saving us from the disaster that happens with Arrays.
 *
 * ========================================================================================
 * PHASE 2: THE WILDCARD `?` (Fixing the Invariance Problem)
 * ========================================================================================
 * The Problem: Generics are too strict. A method expecting a List<Number> will outright reject a List<Integer>, forcing you to write duplicate code for every type.
 * The Solution: Wildcards (?) safely "bend the rules." They allow one single method to accept multiple list types (like both Integer and Double) without risking runtime crashes.
 * The "PECS" Rule:
 * Producer Extends (? extends): Use this when you only need to READ from the list.
 * Consumer Super (? super): Use this when you only need to ADD/WRITE to the list.
 * 
 * What if I write a method `printAnimals(List<Animal> list)`? 
 * Because Generics are invariant, I CANNOT pass a `List<Dog>` into it! This makes Generics 
 * very rigid and frustrating. 
 *
 * THE FIX: The Wildcard `?` (The "I don't know the exact type" placeholder).
 * If I change the method to `printAnimals(List<?> list)`, it now accepts a List of ANY type!
 * * THE TRAP OF THE UNBOUNDED WILDCARD `<?>`:
 * If you accept `List<?>`, you CANNOT add anything to the list!
 * Why? If you accept ANY list, someone might pass a `List<Cat>`. If you try to `list.add(new Dog())`, 
 * you break the system. Because the compiler doesn't know what list arrived, it completely 
 * disables the `.add()` method to guarantee safety. You can ONLY read from it (as `Object`).
 *
 * ========================================================================================
 * PHASE 3: BOUNDED WILDCARDS & THE "PECS" RULE
 * ========================================================================================
 * To regain control, we use Upper Bounds (`extends`) and Lower Bounds (`super`).
 *
 * * 1. UPPER BOUND: `List<? extends Animal>` (READ-ONLY)
 * - Meaning: Accepts a List of Animal, Dog, Cat (Animal or anything BELOW it).
 * - Safety: Since we know the list contains at least Animals, we can safely read them as `Animal a = list.get(0)`.
 * - Restriction: We still CANNOT ADD anything! Why? Because we don't know if a `List<Cat>` 
 * or `List<Dog>` was passed. Adding is banned.
 *
 * * 2. LOWER BOUND: `List<? super Dog>` (WRITE-ONLY)
 * - Meaning: Accepts a List of Dog, Animal, or Object (Dog or anything ABOVE it).
 * - Safety: Since the list is guaranteed to be capable of holding Dogs (or its parents), 
 * we can safely ADD a `new Dog()` or `new Labrador()`.
 * - Restriction: We CANNOT READ it easily! Why? If someone passed a `List<Object>`, 
 * `Animal a = list.get(0)` would fail. We can only read them as raw `Object`s.
 * 
 * Why READ not allowed?
 * `Animal a = list.get(0)` would fail. We can only read them as raw `Object`s.
 * Because for eg: public static void doSomething(List<? super Integer> list){}; allows people to pass in highly generic lists 
 * (like List<Object>), the Java compiler cannot guarantee that the items inside the list are actually Integers! (bcoz the list 
 * of object can have anything of object).for eg: at 0th index there is String in the object list that you passed in List<? super Integer>. 
 * And now if you do Integer myNumber = list.get(0); It will through crash and through error ClassCastException at runtime, so comiler doesn't allow it.
 * 
 * Why WRITE allowed?
 * If you want to add an Integer to this list (list.add(10)), the compiler allows it. Why? Because no matter which exact list was passed in, it is guaranteed to be capable of holding an Integer:
 * A List<Integer> can hold an Integer.
 * A List<Number> can hold an Integer.
 * A List<Object> can hold an Integer.
 *
 * THE "PECS" MNEMONIC (Producer Extends, Consumer Super):
 * - If your method only READS data from the list (List acts as Producer): Use `? extends T`.
 * - If your method only WRITES data to the list (List acts as Consumer): Use `? super T`.
 *
 * ========================================================================================
 * PHASE 4: TYPE ERASURE (The JVM's Biggest Secret)
 * ========================================================================================
 * QUESTION: Does the JVM (Run-Time) know about `<T>`, `<String>`, or `<Integer>`?
 * ANSWER: NO. ABSOLUTELY ZERO CLUE.
 *
 * WHY? Generics were added in Java 5. If Java forced the JVM to understand `<T>`, all code 
 * written in Java 1-4 would instantly break. To maintain 100% Backwards Compatibility, 
 * Generics were designed as a "Compile-Time Illusion".
 *
 * THE MECHANIC: 
 * 1. The Compiler strictly checks your `<T>` types for safety.
 * 2. Before creating the `.class` byte-code, the Compiler literally ERASES all `<T>`s.
 * 3. It replaces `<T>` with `Object` (or the bound, e.g., `Number` if `T extends Number`).
 * 4. It silently inserts manual down-casts `(Integer)` when you retrieve data.
 * The JVM runs the raw, erased code completely blind to the fact that Generics ever existed!
 *
 * This is exactly why `new T()` is illegal, and why Generics CANNOT use Primitives like `int` 
 * (because `int` cannot be erased into an `Object`!).
 *
 * ========================================================================================
 * EXECUTABLE PROOF & UNIFIED MASTERCLASS
 * ========================================================================================
 */
import java.util.ArrayList;
import java.util.List;

class Animal { public void eat() { System.out.println("Animal eating"); } }
class Dog extends Animal { public void bark() { System.out.println("Barking"); } }
class Cat extends Animal { public void meow() { System.out.println("Meowing"); } }
class Labrador extends Dog {}

public class L28 {

    // ------------------------------------------------------------------------------------
    // PECS: PRODUCER EXTENDS (READ-ONLY)
    // Accepts Animal, Dog, Cat, Labrador.
    // -----------------------------------------------------------------------------------
    public static void readAnimals(List<? extends Animal> list) {
        // We can safely READ because everything is guaranteed to be an Animal.
        for (Animal a : list) {
            a.eat(); 
        }
        // list.add(new Dog()); // COMPILE ERROR! The list might be List<Cat>. Write is BANNED.
    }

    // ------------------------------------------------------------------------------------
    // PECS: CONSUMER SUPER (WRITE-ONLY)
    // Accepts Dog, Animal, Object.
    // ------------------------------------------------------------------------------------
    public static void addDogs(List<? super Dog> list) {
        // We can safely WRITE because the list is guaranteed to hold at least Dogs.
        list.add(new Dog());
        list.add(new Labrador()); // Labrador IS-A Dog, so this is safe too.
        
        // list.add(new Animal()); // COMPILE ERROR! The list might be List<Dog>. Can't add parent.
        
        // Reading is dangerous. We can only read them safely as raw Objects.
        Object obj = list.get(0); 
    }

    public static void main(String[] args) {
        
        System.out.println("==========================================================");
        System.out.println("PHASE 1: THE ARRAY DISASTER (Covariance)");
        System.out.println("==========================================================");
        
        Animal[] array = new Dog[5]; // Legal. Arrays remember inheritance.
        // array[0] = new Cat(); // NO COMPILE ERROR! But crashes at Run-Time with ArrayStoreException!

        
        System.out.println("\n==========================================================");
        System.out.println("PHASE 2: THE GENERICS SHIELD (Invariance)");
        System.out.println("==========================================================");
        
        // List<Animal> genericList = new ArrayList<Dog>(); 
        // COMPILE ERROR! The compiler violently stops you here to prevent the Array disaster.
        
        List<Dog> dogList = new ArrayList<>();
        dogList.add(new Dog());


        System.out.println("\n==========================================================");
        System.out.println("PHASE 3: PECS IN ACTION");
        System.out.println("==========================================================");
        
        List<Animal> animalList = new ArrayList<>();
        
        // Testing Producer Extends (Read)
        System.out.print("Reading from Dog List: ");
        readAnimals(dogList); 
        
        // Testing Consumer Super (Write)
        addDogs(animalList); // Safe. animalList can hold Dogs.
        System.out.println("Added Dogs to Animal List. Size is now: " + animalList.size());


        System.out.println("\n==========================================================");
        System.out.println("PHASE 4: TYPE ERASURE PROOFS (Why Primitives Fail)");
        System.out.println("==========================================================");
        
        // List<int> primList = new ArrayList<>(); // COMPILE ERROR!
        // Proof: Because the Compiler erases <T> and replaces it with `Object`, 
        // it CANNOT accept `int`, because `int` is a primitive and cannot inherit `Object`.
        // You MUST use the Wrapper Class `Integer` so it can be erased to `Object`.
        
        List<Integer> intList = new ArrayList<>();
        
        System.out.println("Generics Mastery Complete. The JVM is blind to <T>!");

        // Watch last 10 min of the lecture if you want exrtreme indepth knowledge of a topic (not needed).
    }
}