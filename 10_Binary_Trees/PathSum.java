// Given the root of a binary tree and an integer targetSum, return true if the tree has a root-to-leaf path such that adding up all the values along the path equals targetSum.

// A leaf is a node with no children.

// Input: root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
// Output: true

// Platform : Leetcode
// Level : Easy
// Time Complexity : O(n), Space Complexity : O(h) 

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class PathSum {
    public static boolean hasPathSum(TreeNode root, int targetSum) {
        
        if(root == null) return false;

        if(root.left == null && root.right == null){
            return targetSum == root.val;
        }

        boolean leftPath = hasPathSum(root.left, targetSum - root.val);
        boolean rightPath = hasPathSum(root.right,targetSum - root.val);

        return leftPath || rightPath;
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(4);
        root.right = new TreeNode(8);

        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);

        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.right = new TreeNode(1);

        int targetSum = 22;
        
        System.out.println(hasPathSum(root, targetSum));
    }
}
