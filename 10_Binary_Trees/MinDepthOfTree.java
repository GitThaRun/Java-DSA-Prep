
import java.util.LinkedList;
import java.util.Queue;

// Given a binary tree, find its minimum depth.
// The minimum depth is the number of nodes along the shortest path from the root node down to the nearest leaf node.
// Note: A leaf is a node with no children.

// Input: root = [3,9,20,null,null,15,7]
// Output: 2

// Platform : Leetcode
// Level : Easy
// Time Complexity : O(n), Space Complexity : O(n)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class MinDepthOfTree {
    public static int minDepth(TreeNode root) {
        
        if(root == null) return 0;
        
        Queue<TreeNode> queue = new LinkedList<>();

        int minDepth = 1;

        queue.offer(root);

        while(!queue.isEmpty()){
            
            int size = queue.size();

            for(int i = 0;i < size;i++){

                TreeNode node = queue.poll();

                if(node.left == null && node.right == null) return minDepth;

                if(node.left != null){
                    queue.offer(node.left);
                }

                if(node.right != null){
                    queue.offer(node.right);
                }
            }
            minDepth++;
        }
        return minDepth;
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(9);
        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println(minDepth(root));
    }
}
