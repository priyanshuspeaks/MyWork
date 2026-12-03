package DSA.Kunal_DSA.LinkedList.Problems;

public class lengthOfCycle {

    // Definition for singly-linked list node
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // Simple static method to calculate the LENGTH of the cycle
    public static int lengthCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                // Cycle detected! Calculate length of loop:
                int length = 0;
                ListNode temp = slow;
                do {
                    temp = temp.next;
                    length++;
                } while (temp != slow);
                
                return length; // Returns total nodes in the cycle
            }
        }
        return 0; // No cycle found
    }

    public static void main(String[] args) {
        // Create a test linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(3);
        ListNode node4 = new ListNode(4);
        ListNode node5 = new ListNode(5);

        head.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node3; // Creates a cycle pointing back to node 3 (cycle: 3 -> 4 -> 5 -> 3)

        // Call the static method directly
        System.out.println("Cycle length: " + lengthCycle(head)); // Output: 3
    }
}
