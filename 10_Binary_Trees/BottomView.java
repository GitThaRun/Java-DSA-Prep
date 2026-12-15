// Given root of binary tree, return the bottom view of the binary tree.

// The bottom view of a binary tree is the set of nodes visible when the tree is viewed from the bottom. Return nodes from the leftmost node to the rightmost node. Also if 2 nodes are outside the shadow of the tree and are at the same position then consider the node that appears later in level traversal.

// Input : root = [20, 8, 22, 5, 3, null, 25, null, null, 10 ,14]
// Output : [5, 10, 3, 14, 25]

// Platform : SDE Sheet
// Level : Medium
// Time Complexity : O(N log N), Space Complexity : O(N)

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class BottomView {
    static class Pair{
            TreeNode node;
            int d;

            Pair(TreeNode node,int d){
                this.node = node;
                this.d = d;
            }
    }
    public static List<Integer> bottomView(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        if(root == null) return result;

        TreeMap<Integer,Integer> map = new TreeMap<>();
        Queue<Pair> queue = new LinkedList<>();

        queue.offer(new Pair(root,0));

        while(!queue.isEmpty()){

            Pair curr = queue.poll();

            TreeNode node = curr.node;
            int hd = curr.d;

            map.put(hd,node.val);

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
        
        TreeNode root = new TreeNode(20);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        root.left.right.left = new TreeNode(8);
        root.left.right.right = new TreeNode(9);
        
        List<Integer> result = bottomView(root);
        System.out.println(result);
    }
}
