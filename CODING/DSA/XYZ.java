import java.util.Stack;

class MyQueue {

    // Declare the two stacks
    Stack<Integer> first;
    Stack<Integer> second;

    public MyQueue() {
        // Initialize the stacks in the constructor
        this.first = new Stack<>();
        this.second = new Stack<>();
    }
    
    // Time Complexity: O(1)
    public void push(int x) {
        // Lazily push the element straight into the first stack
        first.push(x);
    }
    
    // Time Complexity: Strict O(n)
    public int remove() throws Exception {
        if (first.isEmpty()) {
            throw new Exception("Queue is empty");
        }

        // 1. Pour everything from 'first' into 'second' to reverse the order
        while (!first.isEmpty()) {
            second.push(first.pop());
        }

        // 2. Extract the oldest element (now sitting at the top of 'second')
        int removed = second.pop();

        // 3. Pour everything remaining in 'second' right back into 'first' to reset
        while (!second.isEmpty()) {
            first.push(second.pop());
        }

        // Return the extracted front element
        return removed;
    }
    
    // Time Complexity: Strict O(n)
    public int peek() throws Exception {
        if (first.isEmpty()) {
            throw new Exception("Queue is empty");
        }

        // 1. Pour everything over to reverse the order
        while (!first.isEmpty()) {
            second.push(first.pop());
        }

        // 2. Look at the front element without removing it
        int peeked = second.peek();

        // 3. Pour everything right back to reset the structure
        while (!second.isEmpty()) {
            first.push(second.pop());
        }

        return peeked;
    }
    
    // Time Complexity: O(1)
    public boolean empty() {
        // Data always resides strictly in 'first' once methods exit
        return first.isEmpty();
    }
}


