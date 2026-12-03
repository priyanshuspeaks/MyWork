package DSA.Kunal_DSA.LinkedList.DLL;

public class DLL {
   
    Node head;
    // Node prev;
    // int size;

    // Inserting (adding Node) at first :
    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        if(head != null) head.prev = node;
        // node.prev = null;  // not needed (bcoz by default it is)
        head = node;
    }

    // Inserting (adding Node) at last :
    public void insertLast(int val){
        Node node = new Node(val);
        if(head==null){
            head = node;
            return;
        }
        // can also do this (both are same): 
        // if(head == null) {
        //     insertFirst(val);
        //     return;
        // }

        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }  // temp now points to the last node

        temp.next = node; // Link temp -> node
        node.prev = temp;  // Link temp <- node
    }


    // To add node just after a provided value :

    public void insertAfterValue(int valAfter, int val){
        Node temp = findNode(valAfter);  // temp is the node which has value - valAfter
        // temp will traverse to Node having value of valAfter by using the function findNode()

        if(temp==null){
            System.out.println("Doesn't exist!");
            return;
        }

        Node node = new Node(val);
        node.next = temp.next; // 1. Save reference to Node C first!
        temp.next = node;      // 2. Link temp -> node
        node.prev = temp;      // 3. Link node <- temp

        if(node.next!=null) node.next.prev = node;  // bcoz if node.next is null then dot operation on it will give
        // NullPointerException as it is possible that node is the last element;
    }

    // To add a Node at particular ith index :

    public void insertAtIndex(int val, int index) {
        // 1. Insert at first (index 0)
        if (index == 0) {
            insertFirst(val);
            return;
        }

        // 2. Traverse temp to node at position (index - 1)
        Node temp = head;
        for (int i = 1; temp != null && i < index; i++) {
            temp = temp.next;
        }

        // 3. If index is invalid (greater than list size)
        if (temp == null) {
            System.out.println("Index out of bounds!");
            return;
        }

        // 4. If index is at the very end (temp is the last node)
        if (temp.next == null) {
            insertLast(val);
            return;
        }

        // 5. Insert in the middle (between temp and temp.next)
        Node node = new Node(val, temp.next, temp); // node.next = temp.next, node.prev = temp
        temp.next.prev = node; // Link next node back to new node
        temp.next = node;      // Link temp forward to new node
    }


    // To Find the node for the value that we pass :
    public Node findNode(int value){
        Node node = head; 
        while(node != null){
            if(node.value == value) return node;
            node = node.next;  // move forward if not equal to value
        }
        return null;  // not found
    }

    // To print the LL :
    public void display(){
        System.out.println("Print in Forward order :");
        Node node = head;
        Node last = null;
        while(node!=null){
            System.out.print(node.value + " -> ");
            last = node;  // keep updating so can reach till last node
            node = node.next;
        }
        System.out.println("END");

        System.out.println("Print in Reverse order :");
        while(last!=null){
            System.out.print(last.value + " -> ");
            last = last.prev;
        }
        System.out.println("START");
    }

    // DLL structure :
    class Node {
        int value;
        Node next;
        Node prev;

        public Node(int value){
            this.value = value;
        }

        public Node(int value, Node next, Node prev){
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }
}
