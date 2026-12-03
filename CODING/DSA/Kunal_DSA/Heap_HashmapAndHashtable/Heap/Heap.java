package DSA.Kunal_DSA.Heap_HashmapAndHashtable.Heap;

import java.util.ArrayList;

public class Heap<T extends Comparable<T>> { // we used comparable to compare two different objects
    private ArrayList<T> list;

    public Heap() {
        list = new ArrayList<>();
    }

    // No need to pass 'list' because it is an instance variable of this heap,
    // and swap() is an instance (non-static) method that can access it directly via
    // 'this.list'.
    // If swap() were static, it wouldn't belong to an instance, so we would have to
    // pass the list explicitly.
    private void swap(int first, int second) {
        T temp = list.get(first);
        list.set(first, list.get(second));
        list.set(second, temp);
    }

    private int parent(int index) {
        return (index - 1) / 2;
    }

    private int left(int index) {
        return index * 2 + 1;
    }

    private int right(int index) {
        return index * 2 + 2;
    }

    // 👉 To inset element (node) in heap

    public void insert(T value) {
        list.add(value);
        upheap(list.size() - 1);
    }

    private void upheap(int index) {
        if (index == 0)
            return;
        int parentIndex = parent(index);
        if (list.get(index).compareTo(list.get(parentIndex)) < 0) {
            swap(index, parentIndex); // Your newly inserted value has just moved into parentIndex!
            upheap(parentIndex); // So parentIndex is now the new location of your inserted element.
        }
    }

    // 👉 To remove element (node) in heap

    public T remove() throws Exception {
        if (list.isEmpty())
            throw new Exception("Removing form an empty heap!");

        T temp = list.get(0); // accessing the 0th node bcz it will going to remove, so we are returning it at
                              // end
        // we are going to update the 0th index node by removing the last index and
        // updating it at index 0

        T last = list.remove(list.size() - 1);
        if (!list.isEmpty()) {
            list.set(0, last);
            downheap(0);
        }
        return temp;
    }

    private void downheap(int index) {
        int min = index;
        int left = left(index);
        int right = right(index);

        if (left < list.size() && list.get(min).compareTo(list.get(left)) > 0) {
            min = left;
        }

        if (right < list.size() && list.get(min).compareTo(list.get(right)) > 0) {
            min = right;
        }

        // since mean!=index means that we found the new min as left or right so swap is
        // needed to update the min
        // and preceed for further downheap()
        if (min != index) {
            swap(min, index);
            downheap(min);
        }
    }

    // 👉 Heap Sort :
    // Jab tk list empty na ho jye heap se element remove krta jao and
    // the order in which element will be removed will be in sorted order.

    public ArrayList<T> heapSort() throws Exception {
        ArrayList<T> sortList = new ArrayList<>();

        while (!list.isEmpty()) {
            sortList.add(this.remove());
            // this = the heap instance
            // this.list = the internal ArrayList inside that heap instance
            // this.remove() = calls your heap's custom removal logic on lines 47–59
        }
        return sortList;
    }
}
