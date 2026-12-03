import java.util.*;

public class MainBT {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryTree tree = new BinaryTree();

        // 1. Interactively populate the tree from console input
        System.out.println("=== Populating Binary Tree ===");
        tree.populate(sc);

        // 2. Simple Indented Display
        System.out.println("\n=== 1. Standard Display (Indented) ===");
        tree.display();

        // 3. Pretty Rotated Display
        System.out.println("\n=== 2. Pretty Display (Rotated Sideways) ===");
        tree.prettyDisplay();

        // 4. Pre-Order Traversal: Node -> Left -> Right
        System.out.println("\n=== 3. Pre-Order Traversal (Node -> Left -> Right) ===");
        tree.preOrder();
        System.out.println();

        // 5. In-Order Traversal: Left -> Node -> Right
        System.out.println("\n=== 4. In-Order Traversal (Left -> Node -> Right) ===");
        tree.inOrder();
        System.out.println();

        // 6. Post-Order Traversal: Left -> Right -> Node
        System.out.println("\n=== 5. Post-Order Traversal (Left -> Right -> Node) ===");
        tree.postOrder();
        System.out.println();

        sc.close();
    }
}