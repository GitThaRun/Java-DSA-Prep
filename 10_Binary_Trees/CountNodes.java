// Given the root of a complete binary tree, return the number of the nodes in the tree.

// According to Wikipedia, every level, except possibly the last, is completely filled in a complete binary tree, and all nodes in the last level are as far left as possible. It can have between 1 and 2h nodes inclusive at the last level h.

// Design an algorithm that runs in less than O(log n) time complexity.

// Input: root = [1,2,3,4,5,6]
// Output: 6

// Platform : Leetcode
// Level : Medium
// Time Complexity: O(log^2 n), Space Complexity: O(1)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class CountNodes {
    public static int countNodes(TreeNode root) {
        
        if(root == null) return 0;

        int left = getLeftHeight(root);
        int right = getRightHeight(root);

        if(left == right) return ((2 << (left)) - 1);

        else return countNodes(root.left) + countNodes(root.right) + 1;
    }

    private static int getLeftHeight(TreeNode Node){

        int count = 0;

        while(Node.left != null){
            count++;
            Node = Node.left;
        }
        return count;
    }

    private static int getRightHeight(TreeNode Node){

        int count = 0;

        while(Node.right != null){
            count++;
            Node = Node.right;
        }

        return count;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);

        System.out.println(countNodes(root)); 
    }
}
