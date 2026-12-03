/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT IV FINAL GAP-CLOSURE (100% BULLETPROOF EDITION)
 * =======================================================================================================
 * TOPICS COVERED: Collection vs Collections, Queue Interface Mechanics, SortedSet Interface, 
 * LinkedHashMap, and the Map.Entry Interface.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: THE TERMINOLOGY TRAP (HIGHLY TESTED 2-MARKERS)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: Collection vs Collections vs Collection Framework]
 * - Collection Framework: The entire unified architecture (interfaces, classes, and algorithms) 
 * provided by Java in `java.util` to store and manipulate groups of objects.
 * - `Collection` (Interface): The root interface of the framework hierarchy. It defines the core 
 * methods (like `add()`, `remove()`, `size()`) that all lists, sets, and queues must implement.
 * - `Collections` (Class): A utility class (like `Math`) that contains exclusively static methods 
 * (like `Collections.sort()`, `Collections.reverse()`) to operate on collection objects.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: THE QUEUE INTERFACE
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 7-MARKER: Explain Queue Interface and its specific methods]
 * The Queue interface follows a strictly FIFO (First-In, First-Out) architecture. Elements are inserted 
 * at the rear (Tail) and removed from the front (Head). 
 * * The Method Trap: Queue has two sets of methods. One set throws Exceptions if an operation fails, 
 * the other returns a special value (like `null` or `false`), preventing application crashes.
 * * | Operation | Throws Exception (Risky) | Returns Special Value (Safe) |
 * |-----------|--------------------------|------------------------------|
 * | Insert    | `add(e)`                 | `offer(e)`                   |
 * | Remove    | `remove()`               | `poll()`                     |
 * | Examine   | `element()`              | `peek()`                     |
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 3: SORTEDSET & MAP INTERNALS
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 2-MARKER: SortedSet Interface]: A child interface of `Set` that guarantees its elements are 
 * sorted in ascending order (natural ordering or via Comparator). It adds specific methods like `first()` 
 * (lowest element), `last()` (highest), and `headSet(element)` (returns a view of elements strictly 
 * less than the given element). `TreeSet` is its concrete implementation.
 * * [EXAM 2-MARKER: LinkedHashMap]: Extends `HashMap`. While standard `HashMap` scrambles elements based 
 * on their hash codes, `LinkedHashMap` maintains a Doubly-Linked List running through all its entries. 
 * This guarantees that elements remain in the exact Insertion Order.
 *
 * [EXAM 7-MARKER: The `Map.Entry` Interface]
 * A Map is a collection of Key-Value pairs. Under the hood, Java encapsulates each Key-Value pair inside 
 * a nested interface called `Map.Entry`. When you iterate over a Map, you aren't grabbing raw keys or 
 * values; you are grabbing `Map.Entry` objects.
 * * Methods: `getKey()`, `getValue()`, `setValue()`.
 * * ASCII VISUALIZATION: MAP ITERATION
 * [ Map Object ]
 * |-- [ Map.Entry 1 ] -> (Key: 101, Value: "Aditya")
 * |-- [ Map.Entry 2 ] -> (Key: 102, Value: "Rohit")
 */

import java.util.*;

public class Unit4 {

    public static void main(String[] args) {
        
        System.out.println("=== EXECUTING QUEUE SAFE MECHANICS ===");

        // 1. QUEUE EXECUTION (FIFO)
        Queue<String> ticketLine = new LinkedList<>(); // LinkedList implements Queue!
        
        // Using the safe 'offer' method instead of 'add'
        ticketLine.offer("Person A"); 
        ticketLine.offer("Person B");
        
        // peek() looks at the front without removing it
        System.out.println("Front of line: " + ticketLine.peek()); // Person A
        
        // poll() removes and returns the front element. Returns null if empty.
        System.out.println("Removed from line: " + ticketLine.poll()); // Person A removed
        System.out.println("New front of line: " + ticketLine.peek()); // Person B


        System.out.println("\n=== EXECUTING SORTEDSET SPECIFICS ===");
        
        // 2. SORTED SET EXECUTION
        SortedSet<Integer> numbers = new TreeSet<>(Arrays.asList(50, 10, 30, 40, 20));
        System.out.println("Full Sorted Set: " + numbers); // [10, 20, 30, 40, 50]
        
        System.out.println("Lowest Element (first): " + numbers.first()); // 10
        System.out.println("Highest Element (last): " + numbers.last());  // 50
        
        // Returns elements strictly LESS than 30
        System.out.println("Elements less than 30 (headSet): " + numbers.headSet(30)); // [10, 20]


        System.out.println("\n=== EXECUTING MAP.ENTRY & LINKEDHASHMAP ===");
        
        // 3. LINKEDHASHMAP EXECUTION (Preserves Insertion Order)
        Map<Integer, String> studentRecords = new LinkedHashMap<>();
        studentRecords.put(3, "Priyanshu");
        studentRecords.put(1, "Aditya");
        studentRecords.put(2, "Rohit");
        
        // Output will strictly be 3, 1, 2. (A standard HashMap would scramble this to 1, 2, 3)
        System.out.println("LinkedHashMap Order: " + studentRecords.keySet());

        // 4. MAP.ENTRY ITERATION (The highly efficient way to loop Maps)
        System.out.println("\nIterating using Map.Entry:");
        
        // entrySet() returns a Set containing Map.Entry objects
        for (Map.Entry<Integer, String> entry : studentRecords.entrySet()) {
            System.out.println("Roll: " + entry.getKey() + " | Name: " + entry.getValue());
        }
    }
}