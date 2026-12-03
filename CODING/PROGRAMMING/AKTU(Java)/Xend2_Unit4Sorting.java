/**
 * =======================================================================================================
 * 🎯 AKTU MASTER SNIPPET: UNIT IV SORTING & LEGACY (THE MISSING COLLECTIONS)
 * =======================================================================================================
 * TOPICS COVERED: Comparable vs Comparator (Sorting), Legacy Classes (Vector, Stack, Hashtable), 
 * Set Variations (HashSet vs TreeSet), and the Properties Class.
 * =======================================================================================================
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 1: SORTING IN COLLECTIONS (GUARANTEED 10-MARKER)
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 10-MARKER: Differentiate between Comparable and Comparator Interfaces]
 * Both are used to sort collections of custom objects, but they work differently:
 * * 1. Comparable (`java.lang`):
 * - Provides a SINGLE sorting sequence (e.g., sorting Students only by Roll Number).
 * - The class itself must implement `Comparable<T>` and override the `compareTo(T obj)` method.
 * - Modifies the original class code.
 * - Triggered by `Collections.sort(list);`.
 * * 2. Comparator (`java.util`):
 * - Provides MULTIPLE sorting sequences (e.g., sorting Students by Name, OR by Age).
 * - You create separate classes that implement `Comparator<T>` and override `compare(T obj1, T obj2)`.
 * - Does NOT modify the original class code.
 * - Triggered by `Collections.sort(list, new MyCustomComparator());`.
 *
 * -------------------------------------------------------------------------------------------------------
 * THEORY BLOCK 2: SET VARIATIONS & LEGACY CLASSES
 * -------------------------------------------------------------------------------------------------------
 * [EXAM 7-MARKER: Differentiate HashSet and TreeSet]
 * - HashSet: Uses hashing. No guarantee of insertion order. Fastest for operations O(1).
 * - TreeSet: Internally uses a Red-Black Tree. Automatically sorts elements in ascending order. Slower O(log N).
 *
 * [EXAM 2-MARKER: Vector vs ArrayList]: Both are dynamic arrays. `Vector` is a legacy class from Java 1.0. 
 * `Vector` is synchronized (Thread-Safe) and therefore very slow. `ArrayList` is not synchronized and is fast.
 * * [EXAM 2-MARKER: Hashtable vs HashMap]: Both store Key-Value pairs. `Hashtable` is legacy, synchronized, 
 * and DOES NOT allow any null keys or values. `HashMap` is fast, not synchronized, and allows one null key.
 * * [EXAM 2-MARKER: Stack]: A legacy subclass of Vector. It implements the LIFO (Last In, First Out) 
 * data structure using methods like `push()`, `pop()`, and `peek()`.
 * * [EXAM 2-MARKER: Properties Class]: A subclass of Hashtable used to maintain lists of values in which 
 * both the key and the value are strictly Strings. Commonly used to read configuration files.
 */

import java.util.*;

// EXAM CODE 1: COMPARABLE (Default Sorting inside the class)
class AKTUStudent implements Comparable<AKTUStudent> {
    int roll;
    String name;

    AKTUStudent(int roll, String name) { this.roll = roll; this.name = name; }

    @Override
    public int compareTo(AKTUStudent other) {
        return this.roll - other.roll; // Sorts by Roll Number
    }
    @Override
    public String toString() { return name + "(" + roll + ")"; }
}

// EXAM CODE 2: COMPARATOR (Custom Sorting outside the class)
class NameComparator implements Comparator<AKTUStudent> {
    @Override
    public int compare(AKTUStudent s1, AKTUStudent s2) {
        return s1.name.compareTo(s2.name); // Sorts alphabetically by Name
    }
}

public class Xend2_Unit4Sorting {
    public static void main(String[] args) {
        List<AKTUStudent> list = new ArrayList<>();
        list.add(new AKTUStudent(105, "Priyanshu"));
        list.add(new AKTUStudent(101, "Aditya"));
        list.add(new AKTUStudent(103, "Rohit"));

        // 1. COMPARABLE EXECUTION
        Collections.sort(list);
        System.out.println("Sorted by Roll (Comparable): " + list);

        // 2. COMPARATOR EXECUTION
        Collections.sort(list, new NameComparator());
        System.out.println("Sorted by Name (Comparator): " + list);
    }
}