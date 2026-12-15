
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

// Given the root of a binary tree, return the top view of the binary tree.
// The top view of a binary tree consists of the set of nodes visible when the tree is observed from above.
// Return the values of these nodes ordered from the leftmost to the rightmost position.

// If multiple nodes share the same horizontal distance from the root, only the node that appears first when traversing from left to right (i.e., the leftmost node) should be included in the result.

// Example 1:
// Input : root = [1, 2, 3, 4, 5, 6, 7]
// Output : [4, 2, 1, 3, 7]

// Platform : Striver SDE Sheet
// Level : Medium
// Time Complexity : O(N log N), Space Complexity : O(N)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class TopView {
    static class Pair{
            TreeNode node;
            int d;

            Pair(TreeNode node,int d){
                this.node = node;
                this.d = d;
            }
    }
    public static List<Integer> topView(TreeNode root) {

        List<Integer> result = new ArrayList<>();

        if(root == null) return result;

        TreeMap<Integer,Integer> map = new TreeMap<>();
        Queue<Pair> queue = new LinkedList<>();

        queue.offer(new Pair(root,0));

        while(!queue.isEmpty()){

            Pair curr = queue.poll();

            TreeNode node = curr.node;
            int hd = curr.d;

            map.putIfAbsent(hd,node.val);

            if(node.left != null) {
                queue.offer(new Pair(node.left,hd - 1));
            }

            if(node.right != null){
                queue.offer(new Pair(node.right,hd + 1));
            }
        }
        result.addAll(map.values());

        return result;
    }  

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        List<Integer> topViewNodes = topView(root);
        System.out.println(topViewNodes); 
    }
}
