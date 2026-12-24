
import java.util.Arrays;

// You are given the root of a Binary Search Tree (BST) containing integer values.

// Your task is to find the minimum and maximum values present in the BST.

// In a Binary Search Tree:

// All values in the left subtree of a node are smaller than the node's value.
// All values in the right subtree of a node are greater than the node's value.
// Return the minimum and maximum values present in the BST, as a 2-element array/list, where the first element is the minimum value and the second element is the maximum value:

// Input: root = [8, 4, 12, 2, 6, 10, 14]
// Output: [2, 14]

// Platform : SDE Sheet
// Level : Easy
// Time Complexity : O(H), Space Complexity : O(1)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class MinAndMax {
    public static int[] findMinMax(TreeNode root) {
        
        TreeNode min = root;
        TreeNode max = root;

        while(min.left != null){
            min = min.left;
        }

        while(max.right != null){
            max = max.right;
        }
        return new int[] {min.val,max.val};
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(8);
        root.left = new TreeNode(4);
        root.right = new TreeNode(12);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(6);
        root.right.left = new TreeNode(10);
        root.right.right = new TreeNode(14);

        int[] result = findMinMax(root);
        System.out.println(Arrays.toString(result));
    }
}
