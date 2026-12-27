// You are given the root node of a binary search tree (BST) and a value to insert into the tree. Return the root node of the BST after the insertion. It is guaranteed that the new value does not exist in the original BST.

// Notice that there may exist multiple valid ways for the insertion, as long as the tree remains a BST after insertion. You can return any of them.

// Input: root = [4,2,7,1,3], val = 5
// Output: [4,2,7,1,3,5]

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(H), Space Complexity : O(H)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class InsertNode {
     public static TreeNode insertIntoBST(TreeNode root, int val) {
        
        if(root == null) return new TreeNode(val);

        if(val < root.val){
            root.left = insertIntoBST(root.left,val);
        }

        else{
            root.right = insertIntoBST(root.right,val);
        }

        return root;
    }

    private static void printInOrder(TreeNode node) {
        if (node == null) return;
        printInOrder(node.left);
        System.out.print(node.val + " ");
        printInOrder(node.right);
    }
    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        int value = 5;

        insertIntoBST(root, value);

        printInOrder(root);
    }
}
