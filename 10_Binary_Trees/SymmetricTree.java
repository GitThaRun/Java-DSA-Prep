// Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).

// Input: root = [1,2,2,3,4,4,3]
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
public class SymmetricTree {
    public static boolean isSymmetric(TreeNode root) {
        
        if(root == null) return true;

        return isMirror(root.left,root.right);
    }
    private static boolean isMirror(TreeNode left, TreeNode right){

        if(left == null && right == null) return true;

        if(left == null || right == null) return false;

        if(left.val != right.val) return false;

        return isMirror(left.left, right.right) && isMirror(left.right,right.left);
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        
        root.left = new TreeNode(2);
        root.right = new TreeNode(2);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(3);

        System.out.println(isSymmetric(root));
    }
}
