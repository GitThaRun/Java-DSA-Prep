// Given the root of a binary tree, flatten the tree into a "linked list":

// The "linked list" should use the same TreeNode class where the right child pointer points to the next node in the list and the left child pointer is always null.
// The "linked list" should be in the same order as a pre-order traversal of the binary tree.

// Input: root = [1,2,5,3,4,null,6]
// Output: [1,null,2,null,3,null,4,null,5,null,6]

// Platform : Leetcode
// Level : Medium
// Time Complexity: O(n), Space Complexity: O(1)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class FlattenBt {
    public static TreeNode flatten(TreeNode root) {
        
        TreeNode curr = root;

        while(curr != null){

            if(curr.left != null){
                TreeNode prev = curr.left;

                while(prev.right != null){
                    prev = prev.right;
                }

                prev.right = curr.right;
                curr.right = curr.left;

                curr.left = null;
            }

            curr = curr.right;
        }
        return root;
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(6);
 
        
        root = flatten(root);
 
        while (root != null) {
            System.out.print(root.val + " ");
            root = root.right;
        }
    }
}
