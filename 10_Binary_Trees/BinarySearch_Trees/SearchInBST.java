// You are given the root of a binary search tree (BST) and an integer val.

// Find the node in the BST that the node's value equals val and return the subtree rooted with that node. If such a node does not exist, return null.

// Input: root = [4,2,7,1,3], val = 2
// Output: [2,1,3]

// Platform : Leetcode
// Level : Easy
// Approach 1(Iterative) : Time Complexity : O(H), Space Complexity : O(1)
// Approach 2(Recursive) : Time Complexity : O(H), Space Complexity : O(H)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class SearchInBST {

    // Iterative 
    public static TreeNode searchBST(TreeNode root, int val) {

        while(root != null){

            if(root.val == val) return root;

            if(val < root.val){
                root = root.left;
            }

            else{
                root = root.right;
            }
        }
         return root;
    }

    // Recursive
    public static TreeNode RecursiveSearchBST(TreeNode root, int val) {

        if(root == null) return null;

        if(root.val == val) return root;

        if(val < root.val){
            return RecursiveSearchBST(root.left, val);
        }

        return RecursiveSearchBST(root.right, val);
    }
    private static void printPreorder(TreeNode root) {
        if (root == null) {
            return;
        }

        System.out.print(root.val + " ");

        printPreorder(root.left);
        printPreorder(root.right);
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(4);

        root.left = new TreeNode(2);
        root.right = new TreeNode(7);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        int target = 2;

        // TreeNode res = searchBST(root, target);

        TreeNode res = RecursiveSearchBST(root, target);

        System.out.print("[");
        printPreorder(res);
        System.out.print("]");
    }
}
