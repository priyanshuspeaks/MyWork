/**
 * ========================================================================================
 * MASTER LECTURE: JAVA COLLECTION FRAMEWORK & DATA STRUCTURES (THE DEEP DIVE)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To completely deconstruct the "Why" and "How" of Data Structures before diving into 
 * Java's Collection Framework. We will manually build the internal mechanics of 
 * Dynamic Arrays, Linked Lists, Sets, and Maps to understand their Memory tradeoffs 
 * (O(1) vs O(N)), and then map them to the grand Java Architecture.
 *
 * FIRST PRINCIPLES: THE TRADE-OFF (Why do we need different Data Structures?)
 * ----------------------------------------------------------------------------------------
 * Data Structures exist because there is no "perfect" way to store data. Everything is 
 * a trade-off between Insertion Speed and Query (Search) Speed.
 *
 * >>> INTERVIEW NOTE:
 * This is a simplification. Real trade-offs also include Memory usage, Cache locality,
 * Ordering guarantees, and Concurrency behavior.
 *
 * * Scenario A (Normal Array): Inserting at the end is fast O(1). Finding the largest number 
 * requires checking every element O(N).
 * * Scenario B (Sorted Array): Finding the largest number is fast O(1) (just grab the last index). 
 * BUT, inserting a new number requires shifting every element to the right to maintain order O(N).
 * * To solve these specific bottlenecks, Computer Science invented specific Data Structures.
 *
 * ========================================================================================
 * VISUALIZATION 1: THE GRAND JAVA ARCHITECTURE (The Interface Hierarchy)
 * ========================================================================================
 * Java grouped these data structures under a unified umbrella called the "Collection Framework" 
 * utilizing heavy Polymorphism.
 *                        [Object]
 *                            |
 *                [ <<Interface>> Iterable ]
 *                            |
 *                [ <<Interface>> Collection ]
 *                /           |              \
 *          [ List ]        [ Set ]           [ Queue ]                       [Map] (It is seperate)
 *              |               |                  |                             |
 *          ArrayList         HashSet           PriorityQueue                HashMap
 *          LinkedList        TreeSet           ArrayDeque                   TreeMap
 *
 * THE ULTIMATE INTERVIEW TRAP: Where is `Map` (HashMap, TreeMap)?
 * [ <<Interface>> Map ] <---- COMPLETELY SEPARATE UMBRELLA!
 * Why? The `Collection` interface strictly deals with single values (e.g., [A, B, C]). 
 * `Map` strictly deals with Key-Value pairs (e.g., [1:A, 2:B]). They are mathematically 
 * incompatible, so Java separated them at the root.
 *
 * ========================================================================================
 * EXECUTABLE PROOF & INTERNAL MECHANICS MASTERCLASS
 * ========================================================================================
 */

import java.util.*;

// ----------------------------------------------------------------------------------------
// PHASE 1: DYNAMIC ARRAYS (The ArrayList Mechanic)
// ----------------------------------------------------------------------------------------
// Problem: Standard arrays have a fixed size. If you hit the limit, `ArrayIndexOutOfBoundsException`.
// Solution: Hide a fixed array inside a class. When it gets full, secretly build a new 
// array that is DOUBLE the size, copy the old data over, and delete the old array.
class DynamicArrayMechanic {
    private int[] arr = new int[10]; // Internal fixed array
    private int count = 0;

    public void add(int element) {
        if (count == arr.length) {
            // THE SECRET RESIZE: O(N) time penalty, but happens rarely.
            int[] newArr = new int[arr.length * 2]; 
            System.arraycopy(arr, 0, newArr, 0, arr.length);

            // >>> INTERVIEW NOTE:
            // Technically, only 'count' elements are valid. Copying 'arr.length' may include unused slots.
            // Better practice: use 'count' instead of 'arr.length'.

            arr = newArr; 
        }
        arr[count++] = element; // Normal insertion: O(1)
    }
}

// ----------------------------------------------------------------------------------------
// PHASE 2: LINKED LISTS (The Memory Scatter Mechanic)
// ----------------------------------------------------------------------------------------
// Problem: Dynamic Arrays are slow at inserting in the MIDDLE (requires shifting elements).
// Solution: Abandon continuous memory. Scatter "Nodes" randomly in the Heap. Each node 
// holds data AND the exact memory address (reference pointer) to the next node.

// >>> INTERVIEW NOTE:
// "Randomly in the Heap" is a conceptual simplification. Memory allocation is managed by JVM,
// not truly random. Nodes are just non-contiguous, not random.

class LinkedListMechanic {
    // A Nested Static Class (Hidden from the user)
    private static class Node {
        int data;
        Node next; // The Reference Pointer to the next Heap object
        Node(int data) { this.data = data; }
    }

    private Node head;

    public void insertAtFront(int data) {
        // O(1) Insertion! No shifting required. Just reroute the pointers.
        Node newNode = new Node(data);
        newNode.next = head; 
        head = newNode;
    }
}

// ----------------------------------------------------------------------------------------
// PHASE 3: SETS & MAPS (The Modulo & Hashing Mechanic)
// ----------------------------------------------------------------------------------------
// Problem: We need to search for an element in O(1) Constant Time, and ban duplicates.
// Solution: Use a "Hash Function" and the Modulo Operator (`%`) to calculate an exact array index.

// >>> INTERVIEW NOTE:
// Java HashMap does NOT directly use '%' for indexing.
// It uses: (n - 1) & hash  (bitwise AND optimization, since size is power of 2)

class SetAndMapMechanic {
    private String[] internalArray = new String[10];

    public void add(String element) {
        // Deep Mechanic: Calculate Hash, then Modulo by array length to force it into bounds (0-9).
        int hash = element.hashCode();
        int index = Math.abs(hash % internalArray.length);

        // >>> INTERVIEW NOTE:
        // O(1) is average case. Worst case can degrade to O(N) due to collisions.
        
        // O(1) Lookup and Insertion!
        if (internalArray[index] == null) {
            internalArray[index] = element;
        } 
        // Note: If the index is already taken by a DIFFERENT element, it's called a "Collision".
        // Java solves this via "Chaining" (turning that specific array index into a mini LinkedList).

        // >>> INTERVIEW NOTE:
        // Java 8+: If collisions increase beyond a threshold, LinkedList is converted into
        // a Red-Black Tree for O(log N) performance.
    }
}

// ----------------------------------------------------------------------------------------
// PHASE 4: STACKS, QUEUES, & TREES (Behavioral Constraints)
// ----------------------------------------------------------------------------------------
/*
 * 1. STACK (LIFO - Last In, First Out):
 * - Think of a stack of dinner plates. You can only ADD (Push) to the top, and REMOVE (Pop) from the top.
 * * 2. QUEUE (FIFO - First In, First Out):
 * - Think of a movie ticket line. You ADD to the back (Tail), and REMOVE from the front (Head).
 * * 3. BINARY SEARCH TREE (BST):
 * - Hierarchical Data (like Folders & Files). 
 * - Rule: Everything to the LEFT is smaller. Everything to the RIGHT is larger. 
 * - Java uses this internally for `TreeSet` and `TreeMap` to keep data automatically sorted.
 * 
 * class TreeNode{
 *   int data;
 *   TreeNode left;
 *   TreeNode right;
 * }
 *
 * >>> INTERVIEW NOTE:
 * TreeSet and TreeMap use Red-Black Tree (self-balancing BST), not a simple BST.
 */

// ----------------------------------------------------------------------------------------
// UNIFIED EXECUTION TRACE (Java Collection Framework in Action)
// ----------------------------------------------------------------------------------------

public class L29 {

    public static void main(String[] args) {
        
        System.out.println("==========================================================");
        System.out.println("THE POWER OF POLYMORPHISM IN COLLECTIONS");
        System.out.println("==========================================================");
        
        // Deep Concept: We store the object in the PARENT INTERFACE reference (`List`).
        // Why? We don't care how the data is stored internally. We only care about the "Contract" 
        // (the ability to `add()`, `remove()`, `get()`).
        
        List<String> dynamicArray = new ArrayList<>(); // Fast reads, slow middle-inserts.
        List<String> scatteredNodes = new LinkedList<>(); // Slow reads, fast middle-inserts.
        
        // Both execute the exact same method signature, but run completely different internal 
        // algorithms (Polymorphism / Dynamic Method Dispatch).
        dynamicArray.add("Java");
        scatteredNodes.add("Java");
        
        System.out.println("ArrayList Class: " + dynamicArray.getClass().getName());
        System.out.println("LinkedList Class: " + scatteredNodes.getClass().getName());

        System.out.println("\n==========================================================");
        System.out.println("PROVING THE MAP SEPARATION");
        System.out.println("==========================================================");
        
        // Maps use <Key, Value> pairs. They DO NOT inherit from `Collection`.
        Map<Integer, String> studentMap = new HashMap<>();
        studentMap.put(101, "Aditya"); // Uses 'put', not 'add'.
        
        // Proof: You cannot cast a Map to a Collection.
        // Collection<String> c = studentMap; // COMPILE ERROR! Completely separate hierarchy.
        
        System.out.println("O(1) Map Lookup for Key 101: " + studentMap.get(101));
    }
}


// ⭐️⭐️ DOUBT:
// ArrayList<String> list = new ArrayList<>();  V/S  List<String> list = new ArrayList<>();

// public class InterfaceVsImplementationDemo {

//     public static void main(String[] args) {

//         /*
//          * =====================================================================================
//          * CORE IDEA: INTERFACE vs IMPLEMENTATION
//          * =====================================================================================
//          *
//          * ArrayList<String> list = new ArrayList<>();
//          * List<String> list = new ArrayList<>();
//          *
//          * 👉 BOTH create an ArrayList object in memory
//          * 👉 DIFFERENCE is in the REFERENCE TYPE (left side)
//          *
//          * LEFT SIDE decides:
//          * - What methods you can call
//          * - How flexible your code is
//          *
//          * RIGHT SIDE decides:
//          * - How data is actually stored internally
//          *
//          * -------------------------------------------------------------------------------------
//          * VISUAL SUMMARY TABLE
//          * -------------------------------------------------------------------------------------
//          *
//          * | Feature                  | ArrayList<String> list | List<String> list |
//          * |--------------------------|------------------------|-------------------|
//          * | Reference Type           | Concrete Class         | Interface         |
//          * | Flexibility              | ❌ Low                 | ✅ High           |
//          * | Switch Implementation    | ❌ Not possible        | ✅ Easy           |
//          * | Code Maintainability     | ❌ Poor                | ✅ Good           |
//          * | Access to specific methods| ✅ Yes               | ❌ No             |
//          * | Abstraction Level        | ❌ Low                 | ✅ High           |
//          * | Industry Practice        | ❌ Rare                | ✅ Standard       |
//          *
//          * =====================================================================================
//          */


//         // ❌ TIGHT COUPLING (BAD PRACTICE)
//         ArrayList<String> list1 = new ArrayList<>();

//         list1.add("A");
//         list1.add("B");

//         // ❌ ERROR: Cannot assign LinkedList to ArrayList reference
//         // list1 = new LinkedList<>();

//         /*
//          * WHY BAD?
//          * - You are tightly bound to ArrayList
//          * - If requirement changes, you must change type everywhere
//          * - Less flexible, harder to maintain
//          */


//         // ✅ LOOSE COUPLING (BEST PRACTICE)
//         List<String> list2 = new ArrayList<>();

//         list2.add("A");
//         list2.add("B");

//         /*
//          * WHY GOOD?
//          * - You are programming to an INTERFACE (List)
//          * - You only care about WHAT operations are available (add, remove, get)
//          * - You DON'T care HOW it's implemented internally
//          */


//         // 🔥 FLEXIBILITY POWER
//         list2 = new LinkedList<>();  // ✅ Easily switch implementation

//         list2.add("C");

//         /*
//          * SAME CODE, DIFFERENT INTERNAL WORKING:
//          *
//          * ArrayList  → uses dynamic array
//          * LinkedList → uses nodes + pointers
//          *
//          * 👉 But your code remains unchanged!
//          */


//         // ⚠️ LIMITATION OF USING INTERFACE
//         List<String> list3 = new ArrayList<>();

//         // ❌ ERROR: Method not part of List interface
//         // list3.ensureCapacity(100);

//         /*
//          * WHY ERROR?
//          * - ensureCapacity() is specific to ArrayList
//          * - List interface does NOT define it
//          */


//         // ✅ Possible using casting (NOT recommended generally)
//         ((ArrayList<String>) list3).ensureCapacity(100);


//         /*
//          * FINAL MENTAL MODEL:
//          *
//          * Interface (List) = WHAT operations are available
//          * Class (ArrayList / LinkedList) = HOW those operations are implemented
//          *
//          * 👉 Always prefer:
//          *    List<String> list = new ArrayList<>();
//          *
//          * 👉 Because:
//          *    - Flexible
//          *    - Maintainable
//          *    - Industry standard
//          *
//          */
//     }
// }
