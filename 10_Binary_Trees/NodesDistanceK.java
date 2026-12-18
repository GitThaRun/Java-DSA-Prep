
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

// Given the root of a binary tree, the value of a target node target, and an integer k, return an array of the values of all nodes that have a distance k from the target node.

// You can return the answer in any order.

// Input: root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
// Output: [7,4,1]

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

public class NodesDistanceK {
    
    public static List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        
        List<Integer> result = new ArrayList<>();
        Map<TreeNode,TreeNode> map = new HashMap<>();

        markParent(root,map);

        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        q.offer(target);
        visited.add(target);

        int d = 0;

        while(!q.isEmpty()){

            int size = q.size();

            if(d == k) break;

            d++;

            for(int i = 0;i < size;i++){

                TreeNode curr = q.poll();

                if(curr.left != null && visited.add(curr.left)){
                    q.offer(curr.left);
                }

                if(curr.right != null && visited.add(curr.right)){
                    q.offer(curr.right);
                }

                TreeNode par = map.get(curr);

                if(par != null && visited.add(par)){
                    q.offer(par);
                }
            }
        }

        while(!q.isEmpty()){
            result.add(q.poll().val);
        }

        return result;
    }

    private static void markParent(TreeNode root,Map<TreeNode,TreeNode> parent){

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while(!queue.isEmpty()){

            TreeNode curr = queue.poll();

            if((curr.left != null)){
                parent.put(curr.left,curr);
                queue.offer(curr.left);
            }

            if(curr.right != null){
                parent.put(curr.right,curr);
                queue.offer(curr.right);
            }
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        int k = 2;
        List<Integer> result = distanceK(root, root.left, k); 

        System.out.println(result); 
    }
}
