
import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

// Serialization is the process of converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment.

// Design an algorithm to serialize and deserialize a binary tree. There is no restriction on how your serialization/deserialization algorithm should work. You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized to the original tree structure.

// Platform : Leetcode
// Level : Hard
// Time Complexity : O(n), Space Complexity : O(n)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class SerializeDesearilize {
    public static String serialize(TreeNode root) {
        
        if(root == null) return "#";

        StringBuilder data = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();

        queue.offer(root);

        while(!queue.isEmpty()){

            TreeNode node = queue.poll();

            if(node == null){
                data.append("#,");
                continue;
            }

            data.append(node.val).append(",");

            queue.offer(node.left);
            queue.offer(node.right);
        }

        return data.toString();
    }

    public static TreeNode deserialize(String data) {
        
        if(data.equals("#")){
            return null;
        }

        String[] values = data.split(",");

        TreeNode root = new TreeNode(Integer.parseInt(values[0]));
        Queue<TreeNode> queue = new ArrayDeque<>();

        queue.offer(root);
        int idx = 1;

        while(!queue.isEmpty() && idx < values.length){

            TreeNode node = queue.poll();

            if(!values[idx].equals("#")){
                node.left = new TreeNode(Integer.parseInt(values[idx]));

                queue.offer(node.left);
            }

            idx++;

            if(idx < values.length && !values[idx].equals("#")){
                node.right = new TreeNode(Integer.parseInt(values[idx]));

                queue.offer(node.right);
            }
            idx++;

        }
        return root;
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
        
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(5);

        String data = serialize(root);
        System.out.println(data);

        TreeNode newNode = deserialize(data);
        printPreorder(newNode);
    }
}
