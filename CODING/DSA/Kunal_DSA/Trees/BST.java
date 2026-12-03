public class BST {

    public class Node{
        private int value;
        private int height; // property of node - taking this as optional
        Node left;
        Node right;

        public Node(int value){
            this.value = value;
        }

        public int getValue(){
            return value;
        }
    }

    private Node root;

    public BST(){

    }
    // Implementation of height is in the insertion() bcoz we calulate 
    // and set height of each node during insertion
    public int height(Node node){  
        if(node == null) return -1;  // no tree
        return node.height;  
    }

    public boolean isEmpty(){
        return root == null;
    }

    public void insert(int value){
        root = insert(value, root);
    }

    private Node insert(int value, Node node){
        // If we reach a null spot, create and return the new node
        if(node == null){
            node = new Node(value);
            return node; // This node will get inserted as from where the last, function was called.
        }

        // BST Rule: smaller goes left, larger goes right
        if(value < node.value){
            node.left = insert(value, node.left);
        }

        if(value > node.value){
            node.right = insert(value, node.right);
        }

        // ⭐️⭐️ For height (height for each of the node will be calulated and set during inserion process):
        // Update height of current node after insertion
        node.height = Math.max(height(node.left), height(node.right)) + 1;

        return node;
    }

    // To insert multiple items from an array in one go:
    public void populate(int[] nums){
        for(int i=0; i<nums.length; i++){
            this.insert(nums[i]); 
            // "Take this current tree object (tree), and call its own insert() method with nums[i]."
            // "this" is tree here means object of BST class
            // code of the MainBST.java : 
            // BST tree = new BST();
            // tree.populate(nums);
        }
    }

    // If the array given is sorted then the BST formed will be a Skewed Tree which takes O(n) height.
    // To avoid this (and make it a Balanced BST with O(log n) height):
    // 1. Take the middle element of the array and insert it (becomes the root).
    // 2. Recursively do the same for the left half of the array (becomes the left subtree).
    // 3. Recursively do the same for the right half of the array (becomes the right subtree).
    public void populateSorted(int[] nums){  // time comp. is O(NlogN)
        populateSorted(nums, 0, nums.length);
    }

    private void populateSorted(int[] nums, int start, int end){
        if(start >= end){
            return;
        }

        int mid = (start + end) / 2;

        this.insert(nums[mid]);
        populateSorted(nums, start, mid);     // Left half
        populateSorted(nums, mid + 1, end);   // Right half
    }


    // Check whether the tree is height-balanced or not
    public boolean balanced(){
        return balanced(root);
    }

    // A tree is balanced if:
    // 1. |height(left) - height(right)| <= 1 (current node is balanced)
    // 2. AND left subtree is also balanced
    // 3. AND right subtree is also balanced
    private boolean balanced(Node node){
        // An empty node (null) has no imbalance, so it's always balanced
        if(node == null) return true;

        // Condition 1: Height difference of left and right child must be <= 1
        boolean isCurrentNodeBalanced = Math.abs(height(node.left) - height(node.right)) <= 1;

        // Check current node + recursively check both left and right subtrees
        return isCurrentNodeBalanced && balanced(node.left) && balanced(node.right);
    }

    // To print the BST :
    public void display(){
        display(root, "Root Node : ");
    }

    private void display(Node node, String details){
        if(node == null) return;

        // Print details and current node value
        System.out.println(details + node.value);

        // Recursively display left and right children with parent info
        display(node.left, "Left child of " + node.value + " : ");
        display(node.right, "Right child of " + node.value + " : ");
    }
}
