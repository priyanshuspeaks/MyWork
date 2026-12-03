/**
 * ============================================================================================
 * LECTURE 31: JAVA COLLECTION INTERFACE - DEEP DIVE, INTERNALS & FIRST PRINCIPLES
 * ============================================================================================
 * * [1] THE HIERARCHY & MENTAL MODEL
 * --------------------------------------------------------------------------------------------
 * Every data structure in Java (except Maps) flows from a single source of truth.
 * * ASCII VISUALIZATION: THE FAMILY TREE
 * * [ Iterable<E> ]      <-- GRANDPARENT: Gives the ability to  use for-each loops (iterator()).
 *     (extends)
 *         ^
 *         |
 *     [ Collection<E> ]    <-- PARENT: Defines universal container behaviors (add, remove, size).
 *      /       |      \
 * [List<E>] [Set<E>] [Queue<E>] <-- CHILDREN: Define specific rules (ordered, unique, FIFO).
 *    ^         ^          ^
 *    |         |          |
 * ArrayList  HashSet    ArrayDeque <-- CONCRETE IMPLEMENTATIONS: The actual execution engines.
 * 
 * * * [2] FIRST PRINCIPLE: INTERFACE vs. UTILITY CLASS
 * --------------------------------------------------------------------------------------------
 * High-Forgetfulness Area: Never confuse 'Collection' with 'Collections'.
 * - `Collection` (No 's') : The INTERFACE. It defines *what* a data structure can do.
 * - `Collections` (With 's'): The UTILITY CLASS. It contains static helper methods (like sorting).
 * (Analogy: Like `Object` (the parent class) vs `Objects` (the utility class)).
 * * * [3] POLYMORPHISM - THE "SUPERPOWER" MINDSET
 * --------------------------------------------------------------------------------------------
 * Teacher Technique: Always code to the Interface. 
 * If you write: `Collection<Integer> c = new ArrayList<>();`
 * You are telling the compiler: "I only care about universal container actions."
 * This allows you to swap `new ArrayList<>()` with `new HashSet<>()` tomorrow without breaking 
 * any of your downstream code. You decoupled the contract from the implementation!
 * ============================================================================================
 */

import java.util.*;

public class L31{

    public static void main(String[] args) {
        
        System.out.println("--- 1. INITIALIZATION & THE POLYMORPHIC REFERENCE ---");
        // Using Collection interface as the reference type.
        // We can plug in ANY concrete data structure here.
        Collection<Integer> container = new ArrayList<>(); 
        
        // --- BASIC OPERATIONS ---
        container.add(1);
        container.add(2);
        container.add(3);
        
        /**
         * UNDER-THE-HOOD: The `add(E e)` method returns a boolean!
         * WHY? Because some collections (like Sets) reject duplicates.
         * - In ArrayList: container.add(3) -> Returns true (appends to end).
         * - In HashSet: container.add(3) -> Returns false (rejects, 3 already exists).
         */
        boolean isAdded = container.add(4); 
        System.out.println("Was 4 added successfully? " + isAdded); // true
        
        /**
         * Teacher Technique - Printing Collections:
         * You don't need a for-loop to inspect a collection.
         * Passing 'container' to println internally calls `container.toString()`.
         * The Collection classes heavily override `toString()` to give a pretty array-like output.
         */
        System.out.println("Current State: " + container); // Output: [1, 2, 3, 4]


        System.out.println("\n--- 2. THE OBJECT PARAMETER MYSTERY (CRITICAL FOR INTERVIEWS) ---");
        /**
         * HIGH-FORGETFULNESS AREA: 
         * Why do `remove()` and `contains()` take an `Object` instead of a generic `<E>`?
         * i.e., It's boolean remove(Object o), NOT boolean remove(E e).
         * * FIRST PRINCIPLE REASONING:
         * To find or remove an element, the JVM must SEARCH for it. How does it search?
         * It compares elements using the `.equals()` method. 
         * Where does `.equals()` come from? The `Object` class! 
         * Therefore, the Collection interface accepts an `Object` because any object in Java 
         * possesses the capability to be compared via `.equals()`.
         * * COMPLEXITY AWARENESS:
         * - If ArrayList: contains() iterates $O(N)$ checking .equals() one by one.
         * - If HashSet: contains() hashes the object $O(1)$ and jumps straight to the bucket.
         */
        System.out.println("Contains 2? " + container.contains(2)); // true (uses Integer.equals())
        
        // Removes the FIRST OCCURRENCE of '2'. Returns true if successful, false if not found.
        container.remove(2); 
        System.out.println("State after remove(2): " + container); // Output: [1, 3, 4]


        System.out.println("\n--- 3. THE `toArray` BRIDGE (COLLECTION TO ARRAY) ---");
        /**
         * Collections are dynamic, but sometimes legacy APIs require a static Array.
         * The Collection interface provides two ways to do this.
         */
        
        // METHOD A: Returns Object[] (Usually useless because you lose type safety).
        Object[] objArray = container.toArray();
        
        // METHOD B: The "Empty Array" Trick (Highly Recommended)
        // By passing a 0-length array of the target type, you hint to the JVM what type 
        // you want back. The JVM sees the 0-size, creates a NEW array of the correct size, 
        // fills it, and returns it with strict type safety.
        Integer[] intArray = container.toArray(new Integer[0]);
        System.out.println("Array Element at index 0: " + intArray[0]); // 1


        System.out.println("\n--- 4. BULK OPERATIONS (SET THEORY IN CODE) ---");
        /**
         * Operations that act on entire collections at once. 
         * Notice how they accept `Collection<?>` (Wildcard). Because of Polymorphism, 
         * you can pass a Set into an ArrayList's addAll method!
         */
        
        // List.of() creates an immutable list quickly for demo purposes.
        Collection<Integer> bulkData = List.of(8, 9, 10);
        
        // UNION (add all elements from bulkData)
        container.addAll(bulkData);
        System.out.println("State after addAll: " + container); // [1, 3, 4, 8, 9, 10]
        
        // SUBSET CHECK (does container have all of these?)
        System.out.println("Contains all [8, 9]? " + container.containsAll(List.of(8, 9))); // true
        
        // DIFFERENCE (remove these specific elements)
        container.removeAll(List.of(1, 3)); 
        System.out.println("State after removeAll: " + container); // [4, 8, 9, 10]
        
        /**
         * INTERSECTION (retainAll)
         * Deletes everything from 'container' EXCEPT the elements present in the argument.
         */
        container.retainAll(List.of(8, 10, 99)); // 99 isn't there, so it's ignored. 4 and 9 are purged.
        System.out.println("State after retainAll [8, 10, 99]: " + container); // [8, 10]


        System.out.println("\n--- 5. METADATA & CLEANUP ---");
        System.out.println("Total Size: " + container.size()); // 2
        
        // Optimal check: Use isEmpty() instead of size() == 0.
        // WHY? For some complex data structures (like ConcurrentLinkedQueue), calculating 
        // size() is $O(N)$, whereas isEmpty() is optimized to check head pointers in $O(1)$.
        System.out.println("Is Empty? " + container.isEmpty()); // false
        
        container.clear(); // Flushes the entire container.
        System.out.println("State after clear(): " + container); // []
        
        
        /**
         * ====================================================================================
         * [6] ADVANCED INTERNAL RULES & MODERN JAVA EXTENSIONS
         * ====================================================================================
         * * RULE: THE EQUALS & HASHCODE CONTRACT
         * If you create a custom class (e.g., `class Student`) and put it inside a Collection,
         * you MUST override both `equals()` and `hashCode()`. 
         * - If obj1.equals(obj2) is true, their hashCodes MUST be identical.
         * - Failing to do this breaks HashSets and HashMaps (elements will get lost in memory).
         * * MODERN JAVA `DEFAULT` METHODS (Java 8+)
         * The Collection interface introduced new methods later on:
         * - `removeIf(Predicate filter)`
         * - `stream()`
         * - `parallelStream()`
         * - `spliterator()`
         * * FIRST PRINCIPLE QUESTION: How did they add these without breaking old Java code?
         * If you add a method to an Interface, every class implementing it MUST define it. 
         * To prevent global code breakage for millions of developers, Java 8 introduced 
         * the `default` keyword. These methods provide a default implementation directly 
         * inside the interface, meaning legacy concrete classes didn't crash upon upgrading!
         * ====================================================================================
         */
    }
}
