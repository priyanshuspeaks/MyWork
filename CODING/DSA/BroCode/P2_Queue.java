import java.util.*;

public class P2_Queue {
    public static void main(String[] args) {
        // Queue = FIFO data structure. First-In First-Out (eg- A line of people)
        // A collection designed for holding elements prior to processing
        // Linear data structure

        // add = enqueue, offer()       -> add to tail (If failed return False)
        // remove = dequeue, poll()     -> remove from head and return. (If failed return null) { NOTE: poll() doesn't throw any exception if queue is underflow}
        // top    => peek()             -> return the elment at head (If failed return null)

        // enqueue means to add the element at the end (tail)
        // dequeue means to remove element from the start (head) 

        // ⭐️⭐️NOTE: Queue is an interface so we can't instantiate it directly.
        // LinkedList class implements Queue so we can use it to instantiate


        Queue<String> queue = new LinkedList<>();

        queue.offer("Mumbai");
        queue.offer("Bangluru");
        queue.offer("Hydrabad");
        queue.offer("Pune");

        System.out.println(queue.peek());  // return head elemnt
        System.out.println(queue);

        queue.poll();
        String store = queue.poll();

        System.out.println(queue);
        System.out.println(store);


        // ⭐️NOTE: These methods which Queue extends from Collection interface :
        // 1. .isEmpty()
        // 2. .size()
        // 3. .contains(element)

        System.out.println(queue.isEmpty());
        System.out.println(queue.size());
        System.out.println(queue.contains("Pune"));
        

        // These works similar as of offer(), poll() and peek() resp.
        // 4. add(e)     -> Throw exception in case of Failure (If not able to add on tail - Overflow)
        // 5. remove(e)  -> Throw exception in case of Failure (If not able to delete from head - underflow)
        // element(e)    -> Throw exception in case of Failure (If didn't able to fetched head elemnt)


        // Where are queues useful?
        // 1. Keyboard Buffer (letters should appear on the screen in the order they're pressed)
        // 2. Printer Queue (Print jobs should be completed in order)
        // 3. Used in Linkedlists, PriorityQueues, Breadth-first search


    }
}
