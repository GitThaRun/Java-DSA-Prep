// Given a root node reference of a BST and a key, delete the node with the given key in the BST. Return the root node reference (possibly updated) of the BST.

// Basically, the deletion can be divided into two stages:

// Search for a node to remove.
// If the node is found, delete the node.

// Input: root = [5,3,6,2,4,null,7], key = 3
// Output: [5,4,6,2,null,null,7]

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(H), Space Complexity : o(1)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class DeleteNode {
    private static TreeNode helper(TreeNode root){

        if(root.left == null){
            return root.right;
        }

        if(root.right == null){
            return root.left;
        }

        TreeNode rightChild = root.right;
        TreeNode leftChild = root.left;

        TreeNode lastMost = rightChild;
        
        while(lastMost.left != null){
            lastMost = lastMost.left;
        }
        lastMost.left = leftChild;

        return rightChild;
    }

    public static TreeNode deleteNode(TreeNode root, int key) {
        
        if(root == null) return null;

        if(root.val == key) return helper(root);

        TreeNode curr = root;

        while(curr != null){

            if(curr.val > key){

                if(curr.left != null && curr.left.val == key){
                    curr.left = helper(curr.left);
                    break;
                }

                else{
                    curr = curr.left;
                }

            }
            else{
                if(curr.right != null && curr.right.val == key){
                    curr.right = helper(curr.right);
                    break;
                }

                else{
                    curr = curr.right;
                }
            }
        }
        return root;
    }

    private static void printOrder(TreeNode node) {

        if (node == null) return;

        System.out.print(node.val + " ");
        printOrder(node.left);
        printOrder(node.right);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);

        root.right.right = new TreeNode(7);

        int key = 3;

        deleteNode(root, key);

        printOrder(root);
    }
}
