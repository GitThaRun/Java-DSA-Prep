// Given the root of a binary tree, return true if and only if every node’s value is equal to the sum of the values stored in its left and right children.

// For any missing ( null ) child, its value is treated as 0.
// A leaf node automatically satisfies the rule because both children are null.

// Example 1:
// Input: root = [1,4,3,5]
// Output: false

// Platform : Striver SDE Sheet
// Level : Easy
// Time Complexity : O(N), Space Complexity : O(H)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class ChildrenSumProperty {
    public static boolean checkChildrenSum(TreeNode root) { 

        if (root == null) return true;

        if(root.left == null && root.right == null) return true;

        int leftSum = (root.left != null)?root.left.val : 0;
        int rightSum = (root.right != null)?root.right.val : 0;

        if(root.val != leftSum + rightSum){
            return false;
        }

        return checkChildrenSum(root.left) && checkChildrenSum(root.right);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(4);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(3);

        System.out.println(checkChildrenSum(root));
    }
}
