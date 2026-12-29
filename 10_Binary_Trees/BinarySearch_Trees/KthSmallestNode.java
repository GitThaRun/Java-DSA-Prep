// Given the root of a binary search tree, and an integer k, return the kth smallest value (1-indexed) of all the values of the nodes in the tree.

// Input: root = [5,3,6,2,4,null,null,1], k = 3
// Output: 3

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(H + K), Space Complexity : O(H)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class KthSmallestNode {
    private static int count = 0;
    private static int answer = 0;

    public static int kthSmallest(TreeNode root, int k) {
        
        findSmallest(root,k);
        return answer;
    }

    private static void findSmallest(TreeNode root,int k){

        if(root == null || count >= k) return;

        findSmallest(root.left,k);

        if(count >= k) return;
        
        count++;

        if(count == k){
            answer = root.val;
            return;
        }

        findSmallest(root.right, k);
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(2);
        root.left.left.left = new TreeNode(1);

        root.left.right = new TreeNode(4);

        int k = 3;

        int result = kthSmallest(root, k);
        
        System.out.println(result);
    }
}
