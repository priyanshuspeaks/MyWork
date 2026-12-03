package DSA.Kunal_DSA.StacksAndQueues.QueueOwnImplementation;

/**
 * ============================================================================
 *                         CIRCULAR QUEUE EXPLAINED
 * ============================================================================
 *
 * 1. WHY CIRCULAR QUEUE?
 * -----------------------
 * In a standard Linear Queue (CustomQueue):
 *   - When an item is removed from the front (index 0), all remaining elements 
 *     must be shifted left by 1 position. This takes O(N) time!
 *   - If we don't shift elements and just increment 'front', the front slots 
 *     become wasted memory once 'end' reaches the end of the array, even if 
 *     the queue is virtually empty.
 *
 * Circular Queue solves BOTH problems:
 *   - O(1) removal: No shifting needed! We just advance the 'front' pointer.
 *   - Reuses space: When 'end' or 'front' reaches the end of the array, it wraps
 *     back to index 0 using modulo arithmetic (% data.length), forming a virtual ring.
 *
 * 2. HOW 'front' AND 'end' BEHAVE:
 * ---------------------------------
 *   - 'front': Points to the actual current first element (oldest element).
 *              Removal always happens at data[front], then front moves forward:
 *              front = (front + 1) % data.length.
 *
 *   - 'end'  : Points to the NEXT available slot where a new element will be placed.
 *              Insertion always happens at data[end], then end moves forward:
 *              end = (end + 1) % data.length.
 *
 * 3. THE "FULL vs EMPTY" CONFUSION (Why we use 'size'):
 * -----------------------------------------------------
 *   - When the queue is completely EMPTY: front == end (e.g., both are 0).
 *   - When the queue is completely FULL : end wraps all the way around and 
 *     catches up to front, so again: front == end!
 *   - If we only rely on pointers, front == end is ambiguous.
 *   - SOLUTION: Maintain an explicit 'size' counter:
 *       - isEmpty() is simply: size == 0
 *       - isFull()  is simply: size == data.length
 *     This avoids any ambiguity and lets us use 100% of array capacity.
 * ============================================================================
 */
public class CircularQueue {
    protected int[] data;
    private static final int DEFAULT_SIZE = 10;

    // Constructors
    public CircularQueue() {
        this(DEFAULT_SIZE);
    }

    public CircularQueue(int size) {
        this.data = new int[size];
    }

    // Pointers and state tracking
    protected int front = 0; // Points to the index of the first valid element
    protected int end = 0;   // Points to the index where the NEXT item will be inserted
    protected int size = 0;  // Tracks current number of elements to avoid empty/full ambiguity

    // Check if the queue is full: O(1)
    public boolean isFull() {
        return size == data.length;
    }

    // Check if the queue is empty: O(1)
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * INSERTION (Enqueue): O(1)
     * - Places the new item at data[end].
     * - Advances 'end' using modulo: (end + 1) % data.length.
     *   Example: if data.length = 5 and end = 4:
     *   (4 + 1) % 5 = 0 -> end wraps back to index 0!
     * - Increments 'size'.
     */
    public boolean insert(int item) {
        if (isFull()) {
            return false;
        }

        data[end++] = item;
        end = end % data.length; // Wrap around to index 0 if end reaches data.length
        size++;
        return true;
    }

    /**
     * REMOVAL (Dequeue): O(1)
     * - Takes the element at data[front] without any shifting!
     * - Advances 'front' using modulo: (front + 1) % data.length.
     * - Decrements 'size'.
     */
    public int remove() throws Exception {
        if (isEmpty()) {
            throw new Exception("Queue is already empty, cannot remove further!");
        }

        int removed = data[front++];
        front = front % data.length; // Wrap around to index 0 if front reaches data.length
        size--;

        return removed;
    }

    /**
     * PEEK (Front element): O(1)
     * - Returns the item currently at 'front' without removing it.
     */
    public int front() throws Exception {
        if (isEmpty()) {
            throw new Exception("Queue is Empty!");
        }
        return data[front];
    }

    /**
     * DISPLAY: O(N)
     * Why a do-while loop instead of while(i != end)?
     * - When the queue is FULL, front == end!
     * - If we used while(i != end), the loop condition would be false immediately on
     *   the first check, printing nothing even though the queue is completely full!
     * - do-while ensures that at least the first element is processed before checking
     *   the condition (i != end).
     * - Since isEmpty() handles the empty case first, do-while is 100% safe.
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty!");
            return;
        }

        int i = front;
        do {
            System.out.print(data[i] + " -> ");
            i++;
            i = i % data.length; // Wrap around if we go past the array length
        } while (i != end);

        System.out.println("END");
    }
}
