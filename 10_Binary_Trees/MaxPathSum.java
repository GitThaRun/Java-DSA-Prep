// A path in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an edge connecting them. A node can only appear in the sequence at most once. Note that the path does not need to pass through the root.

// The path sum of a path is the sum of the node's values in the path.

// Given the root of a binary tree, return the maximum path sum of any non-empty path.

// Input: root = [1,2,3]
// Output: 6

// Platform : Leetcode
// Level : Hard
// Time Complexity : O(n), Space Complexity : O(n)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class MaxPathSum {
    private static int maxSum;

    private static int findMax(TreeNode root){

        if(root == null) return 0;

        int left = Math.max(0,findMax(root.left));
        int right = Math.max(0,findMax(root.right));

        int curr = root.val + left + right;

        maxSum = Math.max(maxSum,curr);

        return root.val + Math.max(left,right);
    }

    public static int maxPathSum(TreeNode root) {
        
        maxSum = Integer.MIN_VALUE;

        findMax(root);

        return maxSum;
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        System.out.println(maxPathSum(root));
    }
}
