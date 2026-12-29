// Given the root of a binary tree, determine if it is a valid binary search tree (BST).

// A valid BST is defined as follows:

// The left subtree of a node contains only nodes with keys strictly less than the node's key.
// The right subtree of a node contains only nodes with keys strictly greater than the node's key.
// Both the left and right subtrees must also be binary search trees.

// Input: root = [5,1,4,null,null,3,6]
// Output: false

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(N), O(H)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class ValidateBST {
    public static boolean isValidBST(TreeNode root) {
        return checkValid(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }

    private static boolean checkValid(TreeNode root,long minVal,long maxVal){

        if(root == null) return true;

        if(root.val >= maxVal || root.val <= minVal) return false;

        return checkValid(root.left,minVal,root.val) 
                && checkValid(root.right,root.val,maxVal);
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(1);
        root.right = new TreeNode(4);

        root.right.left = new TreeNode(3);
        root.right.right = new TreeNode(6);

        System.out.println(isValidBST(root));
    }
}
