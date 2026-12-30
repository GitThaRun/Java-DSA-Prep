
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// Given an array of integers preorder, which represents the preorder traversal of a BST (i.e., binary search tree), construct the tree and return its root.

// It is guaranteed that there is always possible to find a binary search tree with the given requirements for the given test cases.

// Input: preorder = [8,5,1,7,10,12]
// Output: [8,5,10,1,7,null,12]

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(N), Space Complexity : O(H)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class ConstructBstPreorder {
    public static TreeNode bstFromPreorder(int[] preorder) {
        
        return buildBst(preorder,Integer.MAX_VALUE,new int[]{0});
    }

    private static TreeNode buildBst(int[] preorder,int upperBound,int[] idx){

        if(idx[0] == preorder.length || preorder[idx[0]] > upperBound){
            return null;
        }

        TreeNode root = new TreeNode(preorder[idx[0]++]);

        root.left = buildBst(preorder,root.val,idx);
        root.right = buildBst(preorder,upperBound,idx);

        return root;
    }

    private static void printTree(TreeNode root){
        Queue<TreeNode> queue = new LinkedList<>();
        List<String> result = new ArrayList<>();

        queue.offer(root);

        while (!queue.isEmpty()) {

        TreeNode node = queue.poll();

        if (node == null) {
            result.add("null");
            continue;
        }

        result.add(String.valueOf(node.val));

        queue.offer(node.left);
        queue.offer(node.right);
    }

   
    while (!result.isEmpty() &&
           result.get(result.size() - 1).equals("null")) {
        result.remove(result.size() - 1);
    }

    System.out.println(String.join(" ", result));
}

    public static void main(String[] args) {
        
        int[] preorder = {8,5,1,7,10,12};

        TreeNode root = bstFromPreorder(preorder);

        printTree(root);
    }
}
