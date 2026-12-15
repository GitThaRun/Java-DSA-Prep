
import java.util.ArrayList;
import java.util.List;

// Given the root of a binary tree, imagine yourself standing on the right side of it, return the values of the nodes you can see ordered from top to bottom.

// Example 1:

// Input: root = [1,2,3,null,5,null,4]
// Output: [1,3,4]

// Platform : LeetCode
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
public class RightViewOfBT {
    public static List<Integer> rightSideView(TreeNode root) {
        
        List<Integer> result = new ArrayList<>();

        rightView(root,0,result);

        return result;
    }

    private static void rightView(TreeNode node,int level, List<Integer> list){

        if(node == null) return;

        if(level == list.size()){
            list.add(node.val);
        }

        rightView(node.right,level + 1,list);
        rightView(node.left,level + 1,list);
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(4);

        List<Integer> rightViewNodes = rightSideView(root);
        System.out.println(rightViewNodes); 
    }
}
