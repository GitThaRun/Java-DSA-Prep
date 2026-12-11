// Given a binary tree, determine if it is height-balanced.

// Input: root = [3,9,20,null,null,15,7]
// Output: true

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
public class BalancedBinaryTree {
    public static boolean isBalanced(TreeNode root) {
        return heightBt(root) != -1;
    }
    public static int heightBt(TreeNode root){

        if(root == null) return 0;

        int left = heightBt(root.left);
        if(left == -1) return -1;

        int right = heightBt(root.right);
        if(right == -1) return -1;

        if(Math.abs(left - right) > 1) return -1;

        return (Math.max(left,right) + 1);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println(isBalanced(root));
    }
}
