package DSA.Kunal_DSA.LinkedList.Problems;

public class BubbleSort_inList {
    // Treat BubbleSort_inList class as LL class and below three are there fields and other are there methods.

    private ListNode head;
    private ListNode tail;
    private int size;

    public BubbleSort_inList() {
        this.size = 0;
    }

    // Helper method to insert at last (to build linked list with tail & size). Used in main() to build LL
    public void insertLast(int val) {
        ListNode node = new ListNode(val);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    // Helper method to get node at index (Kunal's get method)
    public ListNode get(int index) {
        ListNode temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp;
    }

    // Purpose:
    // This function acts as a public helper / starter function (abstraction).
    // When someone uses your BubbleSort_inList class, they just want to write list.bubbleSort(). 
    // They should not have to manually calculate size - 1 or pass starting index 0. 
    // This wrapper hides those internal recursion arguments from the user.

    // Main Bubble Sort method (calls recursive helper)
    public void bubbleSort() {
        bubbleSort(size - 1, 0);
    }
    
    // Exact recursive Bubble Sort taught by Kunal Kushwaha
    private void bubbleSort(int row, int col) {
        if (row == 0) {
            return;
        }

        if (col < row) {
            ListNode first = get(col);
            ListNode second = get(col + 1);

            if (first.val > second.val) {
                // Case 1: Swapping head node
                if (first == head) {
                    head = second;
                    first.next = second.next;
                    second.next = first;
                } 
                // Case 2: Swapping tail node
                else if (second == tail) {
                    ListNode prev = get(col - 1);
                    prev.next = second;
                    tail = first;
                    first.next = second.next; // second.next is null
                    second.next = first;
                } 
                // Case 3: Swapping middle nodes
                else {
                    ListNode prev = get(col - 1);
                    prev.next = second;
                    first.next = second.next;
                    second.next = first;
                }
            }
            // Recurse for next column in current pass
            bubbleSort(row, col + 1);
        } else {
            // Recurse for next pass (row - 1) and reset col to 0
            bubbleSort(row - 1, 0);
        }
    }

    // Display method
    public void display() {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    // Main method for testing
    public static void main(String[] args) {
        // Treat BubbleSort_inList class as LL class
        BubbleSort_inList list = new BubbleSort_inList(); 
        
        list.insertLast(4);
        list.insertLast(3);
        list.insertLast(1);
        list.insertLast(2);
        list.insertLast(5);

        System.out.print("Original List: ");
        list.display();

        list.bubbleSort();

        System.out.print("Sorted List: ");
        list.display();
    }
}
