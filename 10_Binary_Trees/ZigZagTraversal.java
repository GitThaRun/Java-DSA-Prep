
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

// Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. (i.e., from left to right, then right to left for the next level and alternate between).

// Input: root = [3,9,20,null,null,15,7]
// Output: [[3],[20,9],[15,7]]

// Plaform : Leetcode
// Level : Medium
// Time Complexity : O(N), Space Complexity : O(W)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class ZigZagTraversal {
    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        
        List<List<Integer>> result = new ArrayList<>();

        if(root == null) return result;

        Deque<TreeNode> deque = new ArrayDeque<>();

        deque.offerLast(root);
        boolean flag = true;

        while(!deque.isEmpty()){

            int size = deque.size();

            List<Integer> temp = new ArrayList<>();

            for(int i = 0;i < size;i++){

                if(flag){

                    TreeNode node = deque.pollFirst();
                    temp.add(node.val);

                    if(node.left != null){
                        deque.offerLast(node.left);
                    }

                    if(node.right != null){
                        deque.offerLast(node.right);
                    }
                }
                else{

                    TreeNode node = deque.pollLast();
                    temp.add(node.val);

                    if(node.right != null){
                        deque.offerFirst(node.right);
                    }

                    if(node.left != null){
                        deque.offerFirst(node.left);
                    }
                }
            }

            result.add(temp);
            flag = !flag;
        }
        return result;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(8);
        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println(zigzagLevelOrder(root));
    }
}
