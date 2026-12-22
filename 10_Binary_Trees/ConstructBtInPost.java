
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

// Given two integer arrays inorder and postorder where inorder is the inorder traversal of a binary tree and postorder is the postorder traversal of the same tree, construct and return the binary tree.

// Input: inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
// Output: [3,9,20,null,null,15,7]

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(n), Space Complexity : O(n)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class ConstructBtInPost {
    private int idx;
    private Map<Integer,Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        
        if(inorder == null || postorder == null || inorder.length != postorder.length) return null;

        idx = postorder.length - 1;

        for(int i = 0;i < inorder.length;i++){
            map.put(inorder[i],i);
        }

        return construct(postorder,0,inorder.length - 1);
    }

    private TreeNode construct(int[] arr,int left,int right){

        if(left > right) return null;

        int val = arr[idx--];

        TreeNode node = new TreeNode(val);

        int mid = map.get(val);

        node.right = construct(arr,mid + 1,right);
        node.left = construct(arr,left,mid - 1);

        return node;
    }

    private void printTree(TreeNode root) {

    if (root == null) return;

    Queue<TreeNode> queue = new LinkedList<>();
    queue.offer(root);

    while (!queue.isEmpty()) {

        int size = queue.size();

        while (size-- > 0) {

            TreeNode node = queue.poll();

            System.out.print(node.val + " ");

            if (node.left != null)
                queue.offer(node.left);

            if (node.right != null)
                queue.offer(node.right);
        }
    }
}

    public static void main(String[] args) {
        ConstructBtInPost obj = new ConstructBtInPost();
        int[] inorder = {9, 3, 15, 20, 7};
        int[] postorder = {9, 15, 7, 20, 3};
        TreeNode root = obj.buildTree(inorder, postorder);
        obj.printTree(root);
    }
}
