
import java.util.ArrayList;
import java.util.List;

// Given the root of a binary tree. Return all the root-to-leaf paths in the binary tree.

// A leaf node of a binary tree is the node which does not have a left and right child.

// Example 1:
// Input : root = [1, 2, 3, null, 5, null, 4]
// Output : [ [1, 2, 5] , [1, 3, 4] ]

// Platform : Striver SDE Sheet
// Level : Medium
// Time Complexity : O(N), Space Complexity : O(H)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class PathToLeaf {
    public static List<List<Integer>> allRootToLeaf(TreeNode root) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        findPath(root,result,path);

        return result;
    }

    private static void findPath(TreeNode node, List<List<Integer>> res, List<Integer> temp){

        if(node == null) return;

        temp.add(node.val);

        if(node.left == null && node.right == null){
            res.add(new ArrayList<>(temp));
        }

        else{

            findPath(node.left,res,temp);

            findPath(node.right,res,temp);
        }

        temp.remove(temp.size() - 1);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);

        List<List<Integer>> paths = allRootToLeaf(root);

        System.out.println(paths); 
    }
}
