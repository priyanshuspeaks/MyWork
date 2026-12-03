package DSA.Kunal_DSA.LinkedList.Problems;

public class Merge2sortedList_usingMergeSort {
    // Main function
    public ListNode sortList(ListNode head){
        if(head==null || head.next==null) return head;  // no element or one element
        
        ListNode mid = getMid(head);
        ListNode left = sortList(head);
        ListNode right = sortList(mid);

        return mergeTwoLists(left, right);
    }

    // This function is used to merge two sorted lists into one list.
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head = new ListNode(-1);

        ListNode node = head;

        while(list1!=null && list2!=null){
            if(list1.val<=list2.val){
                node.next = list1;
                node = node.next;
                list1 = list1.next;
            }
            else{
                node.next = list2;
                node = node.next;
                list2 = list2.next;
            }
        }
        
        if(list1!=null) node.next = list1;
        else node.next = list2;

        return head.next;
    }

    // Function to find the mid and divide the LL into to parts 
    public ListNode getMid(ListNode head) {
        // If the list is empty or has only one node, no split is needed
        if (head == null || head.next == null) {
            return head;
        }

        ListNode slow = head;
        ListNode fast = head.next.next; // Starts 2 steps ahead to keep slow right behind the middle

        // Move fast by 2 steps and slow by 1 step
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // slow is now pointing right before the midpoint (this is our target for MergeSort)
        ListNode mid = slow.next;
        slow.next = null; // Cut the link to separate the two halves

        // So mid is the head of right half and head is head of leaf half. We got the two half of LL successfully.
    
        return mid;
    }

}
