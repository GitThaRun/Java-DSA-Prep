// Given the root of a binary tree, return the length of the diameter of the tree.

// The diameter of a binary tree is the length of the longest path between any two nodes in a tree. This path may or may not pass through the root.

// The length of a path between two nodes is represented by the number of edges between them.

// Input: root = [1,2,3,4,5]
// Output: 3

// Platform : Leetcode
// Level : Easy
// Time Complexity : O(n),Space Complexity : O(n)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class DiameterOfTree {
     private static int diameter;

    private static int findHeight(TreeNode root){

        if(root == null) return 0;

        int left = findHeight(root.left);
        int right = findHeight(root.right);

        diameter = Math.max(diameter,left + right);

        return 1 + Math.max(left,right);
    }

    public static int diameterOfBinaryTree(TreeNode root) {
        
        diameter = 0;
        findHeight(root);

        return diameter;
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.println(diameterOfBinaryTree(root));
    }
}
