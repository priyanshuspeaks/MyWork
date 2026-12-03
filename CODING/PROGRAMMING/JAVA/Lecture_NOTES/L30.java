import java.util.*;

/**
 * ========================================================================================
 * MASTER LECTURE: ITERABLE, ITERATORS, & THE FOR-EACH LOOP (THE DEEP INTERNALS)
 * ========================================================================================
 * CORE OBJECTIVE:
 * To completely deconstruct how Java traverses through Data Structures. We will
 * explore
 * why standard `for` loops fail, the exact architecture of `Iterable` vs
 * `Iterator`,
 * the secret illusion of the "For-Each" loop, the dreaded
 * `ConcurrentModificationException`,
 * and the brilliant "Nested Loop" architectural proof.
 *
 * FIRST PRINCIPLES: THE PROBLEM WITH STANDARD FOR-LOOPS
 * ----------------------------------------------------------------------------------------
 * Why can't we just use `for(int i=0; i < list.size(); i++)` for everything?
 * 1. The LinkedList Disaster: An ArrayList has random access, so `get(i)` takes
 * O(1) time.
 * But a LinkedList has scattered nodes. If you call `get(5)`, the JVM must
 * start at node 0
 * and walk to node 5. If you put `get(i)` inside a loop, the JVM walks 0->1,
 * then 0->2,
 * then 0->3. The time complexity explodes to O(N^2). It is highly unoptimized.
 * 2. The Set/Queue Blockade: Sets and Queues don't even have index numbers! You
 * literally
 * cannot use `get(i)` on them.
 *
 * THE SOLUTION: THE `Iterable` INTERFACE
 * Java created a universal rule: Any Collection that wants to be looped over
 * MUST implement
 * the `Iterable` interface. This interface forces the collection to provide one
 * method:
 * `iterator()`, which hands you a specialized "Walking Tool" (The Iterator)
 * designed
 * specifically for that exact Data Structure. Collection interface implement
 * iterable interface.
 * 
 * "Iterable ek root interface hai jise saare Collection interfaces (jaise List,
 * Set) extend karte hain.
 * Iske paas iterator() method hota hai jo ek Iterator object (reference) return
 * karta hai of type jiska data st. bnaya hoga.
 * Is Iterator object ka use karke hum hasNext() (check karne ke liye ki agla
 * element hai ya nahi)
 * aur next() (agli value nikalne ke liye) call karke pure data structure ko
 * traverse kar sakte hain."
 *
 * ========================================================================================
 * VISUALIZATION 1: THE ARCHITECTURE (Iterable vs Iterator)
 * ========================================================================================
 * [ <<Interface>> Iterable ]
 * + iterator() : Returns an Iterator object.
 *              |
 *              v
 * [ <<Interface>> Iterator ]
 * + hasNext() : Returns true if there is another element.
 * + next() : Grabs the element AND moves the cursor forward.
 * + remove() : Safely deletes the last grabbed element.
 *
 * ========================================================================================
 * EXECUTABLE PROOF & INTERNAL MECHANICS MASTERCLASS
 * ========================================================================================
 */

// ----------------------------------------------------------------------------------------
// PHASE 1: HOW COLLECTIONS BUILD THEIR ITERATORS (Internal Classes)
// ----------------------------------------------------------------------------------------
// How does an ArrayList iterate vs a LinkedList? They use completely different
// logic hidden
// inside private nested classes.

class CustomArrayList implements Iterable<String> {
    private String[] internalArray;
    private int size;

    // THE MISSING PIECE: The Constructor.
    // This proves exactly how the raw data enters our custom collection before we
    // iterate over it.
    public CustomArrayList(String[] data) {
        this.internalArray = data;
        this.size = data.length;
    }

    /*
     * APPROACH 1: THE VERBOSE WAY (Named Inner Class)
     * Initially, the teacher created a private class to implement the logic.
     * * @Override
     * public Iterator<String> iterator() {
     * return new ArrayListIterator();
     * }
     *
     * private class ArrayListIterator implements Iterator<String> {
     * int cursor = 0;
     * 
     * @Override public boolean hasNext() { return cursor < size; }
     * 
     * @Override public String next() { return internalArray[cursor++]; }
     * }
     */

    // APPROACH 2: THE OPTIMIZED WAY (Anonymous Inner Class)
    // >>> INTERVIEW NOTE (The "Why"):
    // Why build a whole separate `private class` if we only ever instantiate it
    // EXACTLY ONCE
    // inside the `iterator()` method? Naming it is a waste of code.
    // Instead, we use an Anonymous Inner Class to instantiate the interface on the
    // fly!

    @Override
    public Iterator<String> iterator() {
        // We are seemingly instantiating an Interface (which is normally illegal),
        // but the `{ ... }` block instantly provides the implementation anonymously!
        return new Iterator<String>() {
            int cursor = 0; // The independent pointer for this specific loop

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @Override
            public String next() {
                // Returns the data at the cursor, then increments the cursor for the next call.
                return internalArray[cursor++];
            }
        };
    }
}

// >>> INTERVIEW NOTE:
// A LinkedList's internal Iterator doesn't use an `int cursor`. It uses a `Node
// current = head`.
// Its `next()` method does `current = current.next`. This guarantees O(1)
// traversal time
// per step, completely fixing the O(N^2) disaster of `list.get(i)`!

public class L30 {

    public static void main(String[] args) {

        System.out.println("==========================================================");
        System.out.println("PHASE 2: THE FOR-EACH LOOP ILLUSION (Syntactic Sugar)");
        System.out.println("==========================================================");

        // Injecting raw data into our custom collection using the constructor
        CustomArrayList myCustomList = new CustomArrayList(new String[] { "Aditya", "Rohit", "Monu" });

        List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 30));

        // 1. THE MODERN WAY (Enhanced For-Loop)
        System.out.print("For-Each: ");
        for (Integer num : numbers) {
            System.out.print(num + " ");
        }

        // 2. THE COMPILER'S SECRET (What happens behind your back)
        // The JVM does NOT understand the For-Each loop above. The compiler silently
        // translates it into this exact `while` loop before creating the bytecode:
        System.out.print("\nRaw Iterator: ");
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            Integer num = it.next();
            System.out.print(num + " ");
        }

        System.out.println("\n\n==========================================================");
        System.out.println("PHASE 3: THE CONCURRENT MODIFICATION TRAP (Fail-Fast)");
        System.out.println("==========================================================");

        List<String> names = new ArrayList<>(Arrays.asList("Aditya", "Rohit", "Monu"));
        Iterator<String> nameIt = names.iterator();

        try {
            while (nameIt.hasNext()) {
                String name = nameIt.next();
                if (name.equals("Rohit")) {
                    // THE FATAL MISTAKE: Modifying the collection directly while the Iterator is
                    // walking!
                    names.remove("Rohit");
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("CRASH! ConcurrentModificationException caught.");
        }

        // >>> INTERVIEW NOTE (The 'Why'):
        // How did the Iterator know you cheated?
        // ArrayLists maintain a hidden variable called `modCount` (modification count).
        // Every time you call `list.add()` or `list.remove()`, `modCount` increases.
        // When the Iterator is born, it saves the current `modCount` as
        // `expectedModCount`.
        // Inside `next()`, it strictly checks: `if (modCount != expectedModCount) throw
        // Exception`.
        // This is called "Fail-Fast" behavior to prevent unpredictable corruption.

        // THE FIX: If you must remove items during a loop, use the Iterator's built-in
        // remove method!
        // iterator.remove(); // Safely updates both the list AND the expectedModCount.

        System.out.println("\n==========================================================");
        System.out.println("PHASE 4: THE ARCHITECTURAL PROOF (Why Separate Interfaces?)");
        System.out.println("==========================================================");
        /*
         * A critical design question: Why did Java invent the `Iterator` interface at
         * all?
         * Why not just put `hasNext()` and `next()` directly inside the `ArrayList`
         * class?
         * * REASON 1: Separation of Concerns (SOLID Principles).
         * An ArrayList's job is to STORE data. An Iterator's job is to TRAVERSE data.
         * * REASON 2: THE NESTED LOOP DISASTER.
         * Imagine if `ArrayList` held the `int cursor = 0` variable itself.
         * You want to run a nested loop:
         * * for (String a : list) { // Outer loop grabs "A". Cursor is now 1.
         * for (String b : list) { // Inner loop starts at Cursor 1! Grabs "B".
         * ... // Inner loop finishes the list. Cursor is now 3.
         * }
         * } // Outer loop tries to grab next element. Cursor is 3.
         * // Outer loop instantly breaks! It skipped the rest of the elements!
         * * THE GENIUS FIX:
         * Because `list.iterator()` returns a BRAND NEW `Iterator` object every time it
         * is called,
         * the Outer Loop gets an Iterator with `cursor = 0`, and the Inner Loop gets
         * its own
         * separate Iterator with `cursor = 0`. They never interfere with each other!
         */

        System.out.println("Architecture proven. Independent Iterators allow safe nested looping.");
    }
}

// In CustomArrayList you haven't created contructor and therefore you didn't
// take object while calling the contructor as it helps to understand how
// everything is working
// Also include the Ananmous class approach teacher taught and how and why they
// implented it (From which it get replaced , connect evrything beautifully)

// HELP:

// Step 1: Create fixed-size list (backed by array)
// List<Integer> temp = Arrays.asList(10, 20, 30); // “Take these values and quickly put them into a list”
// This list is:
// • ✔ Can read values
// • ✔ Can change values
// • ❌ Cannot change size (no add/remove)

// temp = [10, 20, 30]
// ❌ temp.add(40) → ERROR (size fixed)
// ❌ temp.remove(1) → ERROR
// temp.set(0, 100); // ✅ OK → [100, 20, 30]

// Step 2: Convert to resizable ArrayList
// List<Integer> numbers = new ArrayList<>(temp);
// numbers = [10, 20, 30] 
// ✅ numbers.add(40)
// ✅ numbers.remove(1)

// One-line version:
// List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30)); // “Create a new real ArrayList and copy all values into it”
// 👉 asList = fixed list, ArrayList = resizable copy