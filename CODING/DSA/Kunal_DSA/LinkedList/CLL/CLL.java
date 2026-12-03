package DSA.Kunal_DSA.LinkedList.CLL;

public class CLL {
    private Node head;
    private Node tail;

    public void insert(int val){
        Node node = new Node(val);
        if(head==null){
            head = node;
            tail = node;
            node.next = head; // 👈 CRITICAL: In a CLL, the 1st node must point to ITSELF!
            return;
        }

        tail.next = node;
        node.next = head;
        tail = node;
    }

    public void delete(int val) {
        Node node = head;
        if (node == null) return; // Empty list

        // Case 1: If head is the node to delete
        if (node.value == val) {
            head = head.next;
            tail.next = head;
            return;
        }

        // Case 2: Node to delete is anywhere else in the CLL
        do {
            Node n = node.next; // n is the target candidate (node after current node)
            if (n.value == val) {
                node.next = n.next; // Bypass the deleted node
                if (n == tail) {
                    tail = node; // Update tail if tail was deleted
                }
                break;
            }
            node = node.next; // Move forward to next node
        } while (node != head);
    }


    public void display(){
        Node temp = head;
        if(head!=null){
            do{
                System.out.print(temp.value + " -> ");
                temp = temp.next;
            } while(temp!=head);
        }
        System.out.println();
    }
   
    class Node {
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }

        public Node(int value, Node next){
            this.value = value;
            this.next = next;
        }
    }


    
}
