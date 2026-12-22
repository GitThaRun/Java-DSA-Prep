
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

// Given a target node data and a root of binary tree. If the target is set on fire, determine the shortest amount of time needed to burn the entire binary tree.

// It is known that in 1 second all nodes connected to a given node get burned. That is its left child, right child, and parent.

// Example 1:
// Input : root = [1, 2, 3, 4, null, 5, 6, null, 7]. target = 1
// Output : 3

// Platform : SDE Sheet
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
public class MinTimeToBurn {
    private static void buildParent(TreeNode node,Map<TreeNode,TreeNode> map){

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(node);

        map.put(node,null);

        while(!queue.isEmpty()){

            TreeNode temp = queue.poll();

            if(temp.left != null){
                map.put(temp.left,temp);
                queue.offer(temp.left);
            }


            if(temp.right != null){
                map.put(temp.right,temp);
                queue.offer(temp.right);
            }
        }
    }
    public static int timeToBurnTree(TreeNode root, int start) {

        if(root == null) return 0;

        Map<TreeNode,TreeNode> map = new HashMap<>();

        buildParent(root,map);

        TreeNode target = null;

        for(TreeNode node : map.keySet()){

            if(node.val == start){
                target = node;
                break;
            }
        }

        if(target == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        queue.offer(target);
        visited.add(target);

        int minTime = 0;

        while(!queue.isEmpty()){

            int size = queue.size();

            boolean spread = false;

            for(int i = 0;i < size;i++){

                TreeNode node = queue.poll();

                if(node.left != null && !visited.contains(node.left)){

                    visited.add(node.left);
                    queue.offer(node.left);
                    spread = true;
                }

                if(node.right != null && !visited.contains(node.right)){

                    visited.add(node.right);
                    queue.offer(node.right);
                    spread = true;
                }

                TreeNode parent = map.get(node);

                if(parent != null && !visited.contains(parent)){
                    visited.add(parent);
                    queue.offer(parent);
                    spread = true;
                }
            }

            if(spread){
                minTime++;
            }
        }

        return minTime;
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.left.right = new TreeNode(7);

        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(6);

        int target = 1;

        System.out.println(timeToBurnTree(root, target));
    }
}
