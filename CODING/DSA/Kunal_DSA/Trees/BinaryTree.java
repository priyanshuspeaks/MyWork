import java.util.*;
public class BinaryTree{

    private static class Node{
        int value;
        Node left;
        Node right;

        public Node(int value){
            this.value = value;
        }
    }

    private Node root;

    // To insert element :
    public void populate(Scanner sc){
        System.out.println("Enter the root node : ");
        int value = sc.nextInt();
        root = new Node(value);
        populate(sc,root);
    }

    // Helper function 
    private void populate(Scanner sc, Node node){
        System.out.println("Do you want to enter Node left of " + node.value);
        boolean left = sc.nextBoolean();
        if(left){
            System.out.println("Enter the value of the left of " + node.value);
            int value = sc.nextInt();
            node.left = new Node(value);
            populate(sc, node.left);
        }

        System.out.println("Do you want to enter Node right of " + node.value);
        boolean right = sc.nextBoolean();
        if(right){
            System.out.println("Enter the value of the right of " + node.value);
            int value = sc.nextInt();
            node.right = new Node(value);
            populate(sc, node.right);
        }
    }

    public void display(){
        display(root, "");
    }

    private void display(Node node, String indent){
        // If a node does not exist (node == null), recursion stops and returns to the previous caller.
        if(node==null) return;  

        System.out.println(indent + node.value);
        display(node.left, indent + '\t');
        display(node.right, indent + '\t');

    }

    public void prettyDisplay() {
        prettyDisplay(root, 0);
    }

    // What does level mean?
    // level = how far a node is from the root.
    // Root is at level 0. Both left and right children are level 1, grandchildren are level 2, etc.
    //
    // How the tree will look on screen:
    // Top of screen    -> Right child
    // Middle of screen -> Root node
    // Bottom of screen -> Left child
    private void prettyDisplay(Node node, int level) {
        if (node == null) return;

        // 1. Go to the right subtree first (so it appears at the top of the console)
        // Nothing gets printed until recursion reaches the right-most child!
        prettyDisplay(node.right, level + 1);

        // 2. Print the current node:
        if (level != 0) {
            // For children: print vertical bars '|' to show how deep this node is
            for (int i = 0; i < level - 1; i++) {
                System.out.print("|\t\t");
            }
            // Arrow pointing to the node value
            System.out.println("|------->" + node.value);
        } else {
            // For root node (level 0): no arrows needed, just print value
            System.out.println(node.value);
        }

        // 3. Go to the left subtree last (so it appears at the bottom of the console)
        prettyDisplay(node.left, level + 1);
    }

    // ================= TRAVERSALS =================

    // 1. Pre-Order Traversal: Node -> Left -> Right
    // Visited: Current Node first, then Left Subtree, then Right Subtree
    public void preOrder() {
        preOrder(root);
    }

    private void preOrder(Node node) {
        if (node == null) return;

        System.out.print(node.value + " ");
        preOrder(node.left);
        preOrder(node.right);
    }

    // 2. In-Order Traversal: Left -> Node -> Right
    // Visited: Left Subtree first, then Current Node, then Right Subtree
    // (Note: In a BST, in-order traversal always prints values in sorted ascending order!)
    public void inOrder() {
        inOrder(root);
    }

    private void inOrder(Node node) {
        if (node == null) return;

        inOrder(node.left);
        System.out.print(node.value + " ");
        inOrder(node.right);
    }

    // 3. Post-Order Traversal: Left -> Right -> Node
    // Visited: Left Subtree first, then Right Subtree, then Current Node last
    // (Bottom-up: processes children before their parent)
    public void postOrder() {
        postOrder(root);
    }

    private void postOrder(Node node) {
        if (node == null) return;

        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.value + " ");
    }

}



