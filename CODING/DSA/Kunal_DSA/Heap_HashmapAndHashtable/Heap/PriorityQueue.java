package DSA.Kunal_DSA.Heap_HashmapAndHashtable.Heap;

import java.util.Arrays;
import java.util.Collections;

/**
 * ============================================================================
 * ESSENTIAL PRIORITY QUEUE (HEAP) METHODS FOR DSA
 * ============================================================================
 * In 95% of DSA problems, you only need:
 *   1. offer(x) -> O(log N): Insert element
 *   2. peek()    -> O(1): Inspect highest priority element
 *   3. poll()    -> O(log N): Remove and return highest priority element
 *   4. size() / isEmpty()
 *
 * NOTE: Since this class is named "PriorityQueue", we reference the standard
 * library as `java.util.PriorityQueue` to avoid a name collision.
 * On LeetCode, simply write: PriorityQueue<Integer> pq = new PriorityQueue<>();
 * ============================================================================
 */
public class PriorityQueue {
    public static void main(String[] args) {

        // ========================================================
        // 1. THE 3 CORE METHODS (Default: MIN-HEAP)
        // ========================================================
        java.util.PriorityQueue<Integer> minHeap = new java.util.PriorityQueue<>();

        // 1. offer(e) -> Inserts element (O(log N))
        minHeap.offer(40);
        minHeap.offer(10);
        minHeap.offer(30);
        minHeap.offer(20);

        // 2. peek() -> View top (smallest) element WITHOUT removing (O(1))
        System.out.println("Min-Heap Top (peek): " + minHeap.peek()); // 10

        // 3. poll() -> Remove and return top (smallest) element (O(log N))
        System.out.println("Removed: " + minHeap.poll()); // 10
        System.out.println("New Top: " + minHeap.peek()); // 20

        // size() & isEmpty()
        System.out.println("Size: " + minHeap.size()); // 3
        System.out.println("Is Empty? " + minHeap.isEmpty()); // false


        // ========================================================
        // 2. LAMBDA EXPRESSIONS IN PRIORITY QUEUE
        // ========================================================
        System.out.println("\n--- LAMBDA EXPRESSIONS ---");
        // Rule: (a, b) -> negative: 'a' first | positive: 'b' first

        // A) Lambda Max-Heap for Numbers: (b - a)
        java.util.PriorityQueue<Integer> maxHeap = new java.util.PriorityQueue<>(
            (a, b) -> Integer.compare(b, a) // b - a (Largest first)
        );
        maxHeap.offer(10);
        maxHeap.offer(50);
        maxHeap.offer(30);
        System.out.println("Lambda Max-Heap Top: " + maxHeap.peek()); // 50

        // B) Lambda for Pairs / 2D Arrays (e.g. Intervals [start, end])
        // Sort by start time ascending:
        java.util.PriorityQueue<int[]> intervalPq = new java.util.PriorityQueue<>(
            (a, b) -> a[0] - b[0] // Sort by 1st element
        );
        intervalPq.offer(new int[]{10, 20});
        intervalPq.offer(new int[]{2, 5});
        intervalPq.offer(new int[]{7, 12});

        System.out.print("Intervals sorted by start time: ");
        while (!intervalPq.isEmpty()) {
            System.out.print(Arrays.toString(intervalPq.poll()) + " ");
        }
        System.out.println(); // [2, 5] [7, 12] [10, 20]

        // C) Lambda with Tie-Breaker (2 Conditions):
        // E.g. Sort by marks descending. If marks equal, sort by roll number ascending:
        java.util.PriorityQueue<int[]> tieBreakerPq = new java.util.PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) {
                return b[0] - a[0]; // marks descending
            }
            return a[1] - b[1];     // roll number ascending
        });
        tieBreakerPq.offer(new int[]{90, 5});  // marks: 90, roll: 5
        tieBreakerPq.offer(new int[]{95, 2});  // marks: 95, roll: 2
        tieBreakerPq.offer(new int[]{90, 1});  // marks: 90, roll: 1 (should come before roll 5!)

        System.out.print("Tie-breaker order [marks, roll]: ");
        while (!tieBreakerPq.isEmpty()) {
            System.out.print(Arrays.toString(tieBreakerPq.poll()) + " ");
        }
        System.out.println(); // [95, 2] [90, 1] [90, 5]


        // ========================================================
        // 3. TOP DSA PATTERN: K-th Largest Element (LeetCode 215)
        // ========================================================
        System.out.println("\n--- Top DSA Pattern: K-th Largest ---");
        // Problem: Find the 3rd largest element in [3, 2, 1, 5, 6, 4]
        // Trick: Maintain a MIN-HEAP of size K.
        // The top of the min-heap will be the K-th largest element!
        // Time: O(N log K) instead of O(N log N) sorting.
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 3;

        java.util.PriorityQueue<Integer> kHeap = new java.util.PriorityQueue<>();
        for (int num : nums) {
            kHeap.offer(num);
            if (kHeap.size() > k) {
                kHeap.poll(); // Discard the smallest element
            }
        }
        System.out.println(k + "-th Largest Element: " + kHeap.peek()); // 4
    }
}
