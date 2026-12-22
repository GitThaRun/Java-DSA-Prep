
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

// Given two integer arrays preorder and inorder where preorder is the preorder traversal of a binary tree and inorder is the inorder traversal of the same tree, construct and return the binary tree.

// Input: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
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

public class ConstructBtInPre {
    Map<Integer,Integer> map = new HashMap<>();
    private int idx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        
        for(int i = 0;i < inorder.length;i++){
            map.put(inorder[i],i);
        }

        return construct(preorder,0,inorder.length - 1);
    }

    private TreeNode construct(int[] arr,int left,int right){

        if(left > right) return null;

        int val = arr[idx++];
        TreeNode node = new TreeNode(val);

        int mid = map.get(val);

        node.left = construct(arr,left,mid - 1);
        node.right = construct(arr,mid + 1,right);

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
        
        int[] preorder = {3,9,20,15,7};
        int[] inorder = {9,3,15,20,7};

        ConstructBtInPre obj = new ConstructBtInPre();

        TreeNode root = obj.buildTree(preorder,inorder);

        obj.printTree(root);
    }
}
