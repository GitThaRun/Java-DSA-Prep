
import java.util.ArrayList;
import java.util.List;

// Given root of binary tree, return the preorder traversal of the binary tree.

// Morris preorder Traversal is a tree traversal algorithm aiming to achieve a space complexity of O(1) without recursion or an external data structure.

// Platform : SDE Sheet
// Level : Easy
// Time Complexity : O(N),Space Complexity : O(1)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class MorrisPreOrder {
    public static List<Integer> preorderTraversal(TreeNode root) {

    List<Integer> result = new ArrayList<>();

    TreeNode current = root;

    while (current != null) {

        if (current.left == null) {

            result.add(current.val);
            current = current.right;

        } else {

            TreeNode predecessor = current.left;

            while (predecessor.right != null &&
                   predecessor.right != current) {

                predecessor = predecessor.right;
            }

            if (predecessor.right == null) {

                result.add(current.val);

                predecessor.right = current;
                current = current.left;

            } else {

                // Second visit: Remove thread
                predecessor.right = null;
                current = current.right;
            }
        }
    }
        return result;
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.left.right.right = new TreeNode(6);

        System.out.println(preorderTraversal(root));
    }
}
