package Problems;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class LevelOrderSuccessor {

    // Definition for a binary tree node.
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {}

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public TreeNode LevelOrderSucc(TreeNode root, int key) {
        int x = 14;
        Queue<TreeNode> queue = new ArrayDeque<>();
        if(root!=null) queue.add(root);

        while(!queue.isEmpty()){
            TreeNode peek = queue.poll();
    
            if(peek.left!=null) queue.add(peek.left);
            if(peek.right!=null) queue.add(peek.right);

            if(peek.val==key) break;
        }
        return queue.peek();  // queue.poll() both returns null if queue is empty or if not then req ans.
    }
}