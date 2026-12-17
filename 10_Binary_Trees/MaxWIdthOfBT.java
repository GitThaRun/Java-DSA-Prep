
import java.util.LinkedList;
import java.util.Queue;

// Given the root of a binary tree, return the maximum width of the given tree.

// The maximum width of a tree is the maximum width among all levels.

// The width of one level is defined as the length between the end-nodes (the leftmost and rightmost non-null nodes), where the null nodes between the end-nodes that would be present in a complete binary tree extending down to that level are also counted into the length calculation.

// It is guaranteed that the answer will in the range of a 32-bit signed integer.

// Input: root = [1,3,2,5,3,null,9]
// Output: 4

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(N), Space Complexity : O(N)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class MaxWIdthOfBT {
    
    static class Pair{
        TreeNode node;
        int num;

        Pair(TreeNode node,int num){
            this.node = node;
            this.num = num;
        }
    }

    public static int widthOfBinaryTree(TreeNode root) {
        
        if(root == null) return 0;

        int ans = 0;
        Queue<Pair> queue = new LinkedList<>();

        queue.offer(new Pair(root,0));

        while(!queue.isEmpty()){
            
            int size = queue.size();
            int min = queue.peek().num;

            int start = 0,last = 0;

            for(int i = 0;i < size;i++){
                
                Pair currNode = queue.poll();
                int currIdx = currNode.num - min;
                
                if(i == 0) start = currIdx;

                if(i == size - 1) last = currIdx;

                if(currNode.node.left != null){
                    queue.offer(new Pair(currNode.node.left, 2 * currIdx + 1));
                }

                if(currNode.node.right != null){
                    queue.offer(new Pair(currNode.node.right, 2 * currIdx + 2));
                }

            }

            ans = Math.max(ans,last - start + 1);
        }

        return ans;
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(3);
        root.right = new TreeNode(2);
        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(3);
        root.right.right = new TreeNode(9);

        int maxWidth = widthOfBinaryTree(root);

        System.out.println(maxWidth); 
    }
}
