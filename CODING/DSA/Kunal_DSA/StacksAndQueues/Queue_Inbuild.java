package DSA.Kunal_DSA.StacksAndQueues;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class Queue_Inbuild {
    public static void main(String[] args) {
        // =====================================================================
        // 1. Standard Queue (FIFO: First-In, First-Out)
        // Queue is an interface in Java, commonly instantiated using LinkedList or ArrayDeque
        // =====================================================================
        Queue<Integer> queue = new LinkedList<>();

        // add() or offer() -> O(1) - Inserts element at the end (rear) of the queue
        queue.add(10); // or queue.offer(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        // peek() -> O(1) - Retrieves the front element without removing it
        System.out.println("Front element (peek): " + queue.peek());

        // size() -> O(1) - Crucial in BFS for level-order processing:
        // int levelSize = queue.size();
        System.out.println("Queue size: " + queue.size());

        // isEmpty() -> O(1) - Loop condition in BFS / Graph traversals
        System.out.println("Is queue empty? " + queue.isEmpty());

        // Standard DSA pattern: BFS / Queue processing
        System.out.println("Polling elements from Queue:");
        while (!queue.isEmpty()) {
            // poll() -> O(1) - Removes & returns front element (returns null if empty, doesn't crash)
            System.out.println(queue.poll());
        }

        System.out.println("Is queue empty now? " + queue.isEmpty());

        // =====================================================================
        // 2. Deque (Double-Ended Queue) using ArrayDeque
        // Strictly required for: Sliding Window Maximum, Palindrome checks, Monotonic Deque
        // Allows O(1) insertion and removal at BOTH front and rear ends
        // =====================================================================
        Deque<Integer> deque = new ArrayDeque<>();

        // Insert at ends -> O(1)
        deque.addFirst(5);  // or offerFirst(5)
        deque.addLast(15);  // or offerLast(15)
        deque.addFirst(2);
        deque.addLast(25);
        // Current Deque: [2, 5, 15, 25]

        // Inspect ends -> O(1)
        System.out.println("\nDeque Front (peekFirst): " + deque.peekFirst()); // 2
        System.out.println("Deque Rear (peekLast): " + deque.peekLast());     // 25

        // Remove from ends -> O(1)
        System.out.println("Removed from Front (pollFirst): " + deque.pollFirst()); // 2
        System.out.println("Removed from Rear (pollLast): " + deque.pollLast());   // 25

        // Deque remaining: [5, 15]
        System.out.println("Remaining size: " + deque.size());
    }
}
