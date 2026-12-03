/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT III - BATCH 10 (100% BULLETPROOF EDITION)
 * =======================================================================================================
 * TOPICS COVERED: Generics (Covariance vs Invariance, Wildcards, PECS, Type Erasure), 
 * Collection Framework (Architecture, Interface vs Implementation, Map Separation), 
 * Iterators (Iterable vs Iterator, Fail-Fast, Arrays.asList).
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: ADVANCED GENERICS & WILDCARDS (HIGHLY TESTED)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Covariant Arrays vs Invariant Generics]: 
 * - Arrays are Covariant: `Animal[] a = new Dog[10];` is legal. But if you add a `Cat()`, the JVM crashes 
 *   at run-time (`ArrayStoreException`).
 * - Generics are Invariant: `List<Animal> a = new ArrayList<Dog>();` is ILLEGAL. The compiler violently 
 *   rejects it to prevent the array disaster, making Generics 100% safe at Compile-Time.
 *
 * [EXAM 10-MARKER: The PECS Rule (Producer Extends, Consumer Super)]:
 * Because Generics are invariant, we use Wildcards (`?`) to safely pass different list types.
 * 1. `? extends T` (Upper Bound / Producer): Use when you only want to READ from the list. It accepts `T` 
 *    or any of its children. *Restriction*: You CANNOT `add()` anything because the compiler doesn't know 
 *    exactly which child list was passed.
 * 2. `? super T` (Lower Bound / Consumer): Use when you only want to WRITE to the list. It accepts `T` 
 *    or any of its parents. *Restriction*: You can safely `add(new T())`, but reading is dangerous 
 *    because the items are only guaranteed to be generic `Object`s.
 * 
 * [EXAM 2-MARKER: Type Erasure]: The JVM has absolutely zero knowledge of Generics (`<T>`). To maintain 
 * backwards compatibility with old Java versions, the Compiler "erases" all `<T>` tags and replaces them 
 * with `Object` before creating the `.class` bytecode. This is why you cannot use primitives like `int` 
 * in Generics (an `int` cannot be erased into an `Object`).
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: COLLECTION FRAMEWORK ARCHITECTURE
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Explain the Collection Framework Hierarchy]
 * Java grouped data structures under unified interfaces using heavy polymorphism.
 *    [ Iterable ] --> [ Collection ] --> Splits into [ List ], [ Set ], [ Queue ].
 * - List (ArrayList, LinkedList): Preserves order, allows duplicates.
 * - Set (HashSet, TreeSet): No guarantees on order, strictly bans duplicates.
 * - Queue (PriorityQueue): FIFO logic (First In, First Out).
 * 
 * [EXAM 2-MARKER: Why is the `Map` interface separate from `Collection`?]: 
 * The `Collection` interface strictly stores single elements (e.g., [A, B, C]). The `Map` interface 
 * (HashMap, TreeMap) strictly stores Key-Value pairs (e.g., [1:A, 2:B]). They are mathematically 
 * incompatible, so `Map` sits in a completely separate hierarchy.
 * 
 * [EXAM 2-MARKER: Interface vs Implementation (Loose Coupling)]: 
 * Always use `List<String> list = new ArrayList<>();` instead of `ArrayList<String> list = ...`. 
 * The Interface (Left side) defines *WHAT* you can do. The Class (Right side) defines *HOW* it is done. 
 * This allows you to instantly swap `ArrayList` for `LinkedList` later without breaking your code.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: ITERATORS & THE FOR-EACH LOOP
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Differentiate between `Iterable` and `Iterator`]:
 * - `Iterable`: The root interface. Collections implement this to provide the `iterator()` method. It 
 *   says, "I am a collection that can be looped over."
 * - `Iterator`: The actual "Walking Tool" returned by `Iterable`. It contains `hasNext()` and `next()`.
 * * Why separate them? If the Collection held the loop cursor, nested loops would share the same cursor 
 *   and instantly crash. By returning a brand NEW `Iterator` object every time, nested loops get 
 *   independent cursors.
 *
 * [EXAM 2-MARKER: ConcurrentModificationException (Fail-Fast)]: A runtime crash that occurs if you try 
 * to directly `add()` or `remove()` items from a collection while an Iterator is actively looping through 
 * it. To safely delete an item during a loop, you must use `iterator.remove()`.
 * 
 * [EXAM 2-MARKER: `Arrays.asList()` Constraint]: `Arrays.asList(1, 2)` returns a fixed-size list. You 
 * can change values, but `add()` or `remove()` will crash. To make it resizable, you must wrap it: 
 * `new ArrayList<>(Arrays.asList(1, 2));`
 */

import java.util.*;

// ===============================================================================================
// EXAM CODE: THE PECS RULE IN ACTION
// ===============================================================================================
class Animal {}
class Dog extends Animal {}

class GenericsMastery {
    // 1. PRODUCER EXTENDS (READ-ONLY)
    static void readAnimals(List<? extends Animal> list) {
        Animal a = list.get(0); // Safe to read. It's guaranteed to be an Animal.
        // list.add(new Dog()); // ERROR! The list might actually be List<Cat>. Write is BANNED.
    }

    // 2. CONSUMER SUPER (WRITE-ONLY)
    static void addDogs(List<? super Dog> list) {
        list.add(new Dog()); // Safe to write. The list can definitely hold a Dog.
        // Dog d = list.get(0); // ERROR! The list might be List<Object>. Read is DANGEROUS.
    }
}

// ===============================================================================================
// EXAM CODE: CUSTOM ITERABLE (USING ANONYMOUS INNER CLASS)
// ===============================================================================================
// This is exactly how Java's ArrayList builds its iterator behind the scenes.
class CustomList implements Iterable<String> {
    private String[] data;
    
    CustomList(String[] data) { this.data = data; }

    @Override
    public Iterator<String> iterator() {
        // We use an Anonymous Inner Class because we only need to instantiate this specific 
        // Iterator structure exactly ONCE. Naming a whole new private class is a waste of code.
        return new Iterator<String>() {
            int cursor = 0; // Independent pointer for this specific loop
            
            @Override
            public boolean hasNext() { return cursor < data.length; }
            
            @Override
            public String next() { return data[cursor++]; }
        };
    }
}

// AktuUnitThreeCollectionsAndGenerics
public class B10 {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING COLLECTIONS & ITERATORS ===");

        // 1. ARRAYS.ASLIST WRAPPER TRICK
        // fixedList.add(40) would crash. We wrap it in a new ArrayList to enable dynamic resizing.
        List<Integer> dynamicList = new ArrayList<>(Arrays.asList(10, 20, 30));
        dynamicList.add(40); // 100% Safe

        // 2. THE FOR-EACH LOOP ILLUSION
        // The JVM does not understand this syntax. The Compiler silently translates this into a 
        // `while(iterator.hasNext())` loop.
        System.out.print("For-Each output: ");
        for (Integer num : dynamicList) {
            System.out.print(num + " ");
        }

        // 3. FAIL-FAST DEMONSTRATION (ConcurrentModificationException prevention)
        Iterator<Integer> safeIterator = dynamicList.iterator();
        while (safeIterator.hasNext()) {
            if (safeIterator.next() == 20) {
                safeIterator.remove(); // SAFE. Doing dynamicList.remove(20) here would crash the app!
            }
        }
        System.out.println("\nList after safe iterator removal: " + dynamicList);

        // 4. CUSTOM ITERABLE EXECUTION
        CustomList myList = new CustomList(new String[]{"Java", "Spring", "Backend"});
        System.out.print("Custom Iterator execution: ");
        for (String tech : myList) { // Works perfectly because CustomList implements Iterable!
            System.out.print(tech + " ");
        }
    }
}