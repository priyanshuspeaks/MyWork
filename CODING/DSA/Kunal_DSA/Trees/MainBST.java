public class MainBST {
    public static void main(String[] args) {
        BST tree = new BST();

        // 1. Test isEmpty on fresh tree
        System.out.println("Is tree empty initially? " + tree.isEmpty());

        // 2. Populate tree with an array of values
        int[] nums = { 15, 10, 20, 5, 12, 18, 25 };
        System.out.println("\nInserting values: { 15, 10, 20, 5, 12, 18, 25 }");
        tree.populate(nums);

        // 3. Test isEmpty after inserting
        System.out.println("Is tree empty now? " + tree.isEmpty());

        // 4. Display the BST structure
        System.out.println("\n--- BST Structure ---");
        tree.display();

        // 5. Check if the BST is height-balanced
        System.out.println("\nIs the BST balanced? " + tree.balanced());

        // 6. Test single insert (inserting 3 under 5)
        System.out.println("\nInserting single value: 3");
        tree.insert(3);

        System.out.println("\n--- Updated BST Structure ---");
        tree.display();

        System.out.println("\nIs the BST still balanced? " + tree.balanced());

        // 7. Test populateSorted with a sorted array
        BST sortedTree = new BST();
        int[] sortedNums = { 1, 2, 3, 4, 5, 6, 7 };
        System.out.println("\n=================================");
        System.out.println("Populating sorted array: { 1, 2, 3, 4, 5, 6, 7 }");
        sortedTree.populateSorted(sortedNums);

        System.out.println("\n--- Sorted BST Structure (Balanced) ---");
        sortedTree.display();
        System.out.println("Is sorted tree balanced? " + sortedTree.balanced());
    }
}


