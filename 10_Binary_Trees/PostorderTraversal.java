
import java.util.ArrayList;
import java.util.List;

// Given the root of a binary tree, return the postorder traversal of its nodes' values.

// Example 1:

// Input: root = [1,null,2,3]
// Output: [3,2,1]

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
public class PostorderTraversal {

    private static void postorder(TreeNode root, List<Integer> list){
        if(root == null) return;

        postorder(root.left,list);
        postorder(root.right,list);

        list.add(root.val);
    }
    public static List<Integer> postorderTraversal(TreeNode root) {
        
        List<Integer> result = new ArrayList<>();

        if(root == null) return result;

        postorder(root,result);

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
        
        List<Integer> result = postorderTraversal(root);

        System.out.println("Postorder Traversal: " + result);
    }
}
