
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeMap;

// Given the root of a binary tree, calculate the vertical order traversal of the binary tree.

// For each node at position (row, col), its left and right children will be at positions (row + 1, col - 1) and (row + 1, col + 1) respectively. The root of the tree is at (0, 0).

// The vertical order traversal of a binary tree is a list of top-to-bottom orderings for each column index starting from the leftmost column and ending on the rightmost column. There may be multiple nodes in the same row and same column. In such a case, sort these nodes by their values.

// Return the vertical order traversal of the binary tree.

// Input: root = [3,9,20,null,null,15,7]
// Output: [[9],[3,15],[20],[7]]

// Platform : LeetCode
// Level : Hard
// Time Complexity : O(NlogN), Space Complexity : O(N)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class VerticalOrderTraversal {
     static class Pair{
        TreeNode node;
        int row;
        int col;

        Pair(TreeNode node,int row,int col){
            this.node = node;
            this.row = row;
            this.col = col;
        }
    }
    public static List<List<Integer>> verticalTraversal(TreeNode root) {
        
        List<List<Integer>> result = new ArrayList<>();

        if(root == null) return result;

        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>> map = new TreeMap<>();

        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(root,0,0));

        while(!queue.isEmpty()){

            Pair curr = queue.poll();

            TreeNode node = curr.node;
            int row = curr.row;
            int col = curr.col;

            map.putIfAbsent(col,new TreeMap<>());
            map.get(col).putIfAbsent(row,new PriorityQueue<>());
            map.get(col).get(row).offer(node.val);

            if(node.left != null){
                queue.offer(new Pair(node.left,row + 1,col - 1));
            }

            if(node.right != null){
                queue.offer(new Pair(node.right,row + 1,col + 1));
            }
        }

        for(TreeMap<Integer,PriorityQueue<Integer>> rows : map.values()){

            List<Integer> temp = new ArrayList<>();

            for(PriorityQueue<Integer> val : rows.values()){

                while(!val.isEmpty()){
                    temp.add(val.poll());
                }
            }
            result.add(temp);
        }

        return result;
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(9);
        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        List<List<Integer>> result = verticalTraversal(root);
        System.out.println(result);
    }
}
