
import java.util.ArrayList;
import java.util.List;

// Given the root of a binary tree, return the preorder traversal of its nodes' values.

// Example 1:

// Input: root = [1,null,2,3]
// Output: [1,2,3]

// Platform : Leetcode
// Level : Easy
// Time Complexity : O(n), Space Complexity : O(H), where H is height of tree

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class PreorderTravesal {
    private static void preorder(TreeNode root, List<Integer> list){

        if(root == null) return;

        list.add(root.val);

        preorder(root.left,list);
        preorder(root.right,list);

    }
    public static List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> result = new ArrayList<>();

        if(root == null) return result;

        preorder(root,result);

        return result;
    }
    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.left.right.left = new TreeNode(6);

        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(8);

        root.right.right.left = new TreeNode(9);
        root.right.right.right = new TreeNode(10);
        
        List<Integer> result = preorderTraversal(root);

        System.out.println("Preorder Traversal: " + result);
    }
}
