package DSA.Kunal_DSA.Heap_HashmapAndHashtable.Heap;

import java.util.ArrayList;

public class main {
    public static void main(String[] args) throws Exception {
        Heap<Integer> heap = new Heap<>();

        heap.insert(34);
        heap.insert(21);
        heap.insert(45);
        heap.insert(11);
        heap.insert(99);

        // 👉 Priority Queue demo:
        // remove() extracts the minimum element out of the heap
        System.out.println(heap.remove()); // will remove 11 (the smallest)
        // This is known as Priority Queue as there is strict order on elements (here
        // smallest).
        // eg: Want to get the lowest item - Priority Queue (Min Heap)
        // eg: Max heap is Priority Queue in which the priority is maximum item.

        // 👉 Heap Sort demo:
        // Continues removing remaining elements one by one until heap is empty
        ArrayList<Integer> sortList = heap.heapSort();
        System.out.println(sortList); // [21, 34, 45, 99]
    }
}
