package DSA.Kunal_DSA.LinkedList.LL;

public class LL { 
    private Node head;
    private Node tail; 
    // if we don't use tail then adding or deleting elemnet at end will take O(n) and not O(1)
    // bcoz we have to traverse the whole linked list using while until temp!= null and then insert.

    int size;

    // Default constructor (java already provide it so you skip it entirely)
    public LL() {
        this.size = 0;
    }


    // to inset element at the first position :
    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;

        // this will true when very first elemnt is beging added
        if(tail==null) tail = node;
        // so very 1st elemnt m : node.next = head = null (node starts pointing to null) 
        // then head = node (head point to node) then as tail is null so tail = node (tail also point to null).
        size++;
    }

    // to insert element at the last position :
    public void insertLast(int val){
        if(tail==null){  // or size==0 or head==null  (all three checks are valid here)
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
        // node.next = null;  // we don't need this as new node we created will already pointing to null.
        size++;
    }

    // insert value at the particular index
    public void insert(int val, int index){
        if(index==0){
            insertFirst(val);
            return;
        }
        if(index==size){
            insertLast(val);
            return;
        }

        Node temp = getRef(index - 1); // get node just before target index

        // Or you can use this commented line in place of the above line :
        /* 
            // Now we have to traverse our temp to just before the index where we want to insert value :
            Node temp = head;
            for(int i=1; i<index; i++){  // not 0 bcoz temp is already pointing to index 0
                temp = temp.next;
            }
         */


        Node node = new Node(val, temp.next); // node.next = temp.next; => It Linked node to index Node (next Node of temp)
        temp.next = node;  // index-1 wale Node (currently temp) ko new node se connect kra

        size ++;

    }

    // Insert using Recursion (It is helpful when size or tail have been restricted to use):
    public void insertRec(int value, int index){
        head = insertNode(value, index, head);
    }
    private Node insertNode(int val,int index, Node node){  // to hide from user as don't want to access the node
    // we are taking index from user but we are using it as a count marker at every call decreasing it by 1 so that
    // when it becomes zero we are at the req index automatically for insertion of node.
        if(index==0){
            Node temp = new Node(val, node);
            size++;
            return temp;
        }
        
        node.next = insertNode(val, index-1, node.next);
        return node;
    }  // TC = O(n) and SC = O(n) bcoz making n times recursive calls.


    // To delete first element :
    public int deleteFirst(){
        int val = head.value;
        head = head.next;

        if(head==null) tail = null;
        size--;
        return val;  // returning the value that is being removed
    }

    // To delete last element :
    public int deleteLast(){
        if(size <= 1) return deleteFirst();

        Node secondLast = getRef(size-2);  // we want to stop at second last from end
        int val = tail.value;
        tail = secondLast;
        tail.next = null;
        size--; // Decrement size
        return val;
    }

    // To delete ith index element in LL :
    public int delete(int index){
        if(index == 0) return deleteFirst();
        if(index == size - 1) return deleteLast();

        Node prev = getRef(index-1);
        int val = prev.next.value;

        prev.next = prev.next.next;
        size--; // Decrement size
        return val;
    }

    // Returns the Node reference at the specified 0-based index safely
    public Node getRef(int index) {
        if (index < 0 || index >= size) {
            return null; // Prevents NullPointerException if index is out of bounds
        }
        Node node = head;
        for (int i = 0; i < index; i++) { 
            // if i=1 it will perform index - 1 hops and stop at the node at index - 1.
            node = node.next;
        }
        return node;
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

    // Recursively reverse the Linked List (Kunal Kushwaha's approach using head & tail)
    public void reverse() {
        reverse(head);
    }

    private void reverse(Node node) {
        // Base case: When we reach the last node (tail)
        if (node == tail) {
            head = tail; // The old tail becomes the new head of the reversed list
            return;
        }

        // Recursive call to traverse till the end of the list
        reverse(node.next);

        // As recursion unwinds (backtracks):
        tail.next = node; // Connect current tail's next to the current node
        tail = node;      // Move tail pointer to current node
        tail.next = null; // Set tail.next = null to prevent cycles
    }

    // To display the linked list
    public void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END"); // just to show LL ended
    }

    // singly linked list node class
    public class Node {
        private int value; // value the current node is storing
        private Node next; // next storing reference of the next node which it is pointing

        // one argument constructor
        public Node(int value){
            this.value = value;
        }

        // two argument constructor
        public Node(int value, Node next){
            this.value = value;
            this.next = next;  // default value is null
        }

    }
}
