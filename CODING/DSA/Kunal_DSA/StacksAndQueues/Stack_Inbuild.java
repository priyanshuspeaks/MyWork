package DSA.Kunal_DSA.StacksAndQueues;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class Stack_Inbuild {
    public static void main(String[] args) {
        // =====================================================================
        // 1. Using java.util.Stack
        // =====================================================================
        Stack<Integer> stack = new Stack<>();

        // push() -> O(1) - Inserts element at the top
        stack.push(2);  // Inserted first -> removed last (LIFO)
        stack.push(8);
        stack.push(7);
        stack.push(93);
        stack.push(47); // Inserted last -> removed first

        // peek() -> O(1) - Retrieves top element without removing
        System.out.println("Top element (peek): " + stack.peek());

        // size() -> O(1) - Number of elements currently in the stack
        System.out.println("Current size: " + stack.size());

        // isEmpty() -> O(1) - Check if stack has elements
        System.out.println("Is stack empty? " + stack.isEmpty());

        // Standard DSA pattern to process elements until stack is empty
        System.out.println("Popping elements:");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop()); // pop() -> O(1) - Removes & returns top
        }

        System.out.println("Is stack empty now? " + stack.isEmpty());

        // =====================================================================
        // 2. Preferred in DSA / LeetCode: ArrayDeque as Stack
        // (java.util.Stack extends Vector and is synchronized -> slower overhead.
        // ArrayDeque is faster and recommended by Java docs for stack operations)
        // =====================================================================
        Deque<Integer> fastStack = new ArrayDeque<>();

        // Same 5 essential DSA methods:
        fastStack.push(10);
        fastStack.push(20);
        fastStack.push(30);

        System.out.println("\nArrayDeque Stack top: " + fastStack.peek());
        System.out.println("ArrayDeque Stack size: " + fastStack.size());

        while (!fastStack.isEmpty()) {
            System.out.println(fastStack.pop());
        }
    }
}



