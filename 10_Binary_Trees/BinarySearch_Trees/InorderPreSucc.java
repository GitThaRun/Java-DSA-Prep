
import java.util.ArrayList;
import java.util.List;

// Given the root node of a binary search tree (BST) and an integer key. Return the Inorder predecessor and successor of the given key from the provided BST.

// Note: key will always present in given BST.

// If predecessor or successor is missing then return -1.

// Example 1:
// Input : root = [5, 2, 10, 1, 4, 7, 12] , key = 10
// Output : [7, 12]

// Platform : Striver SDE Sheet
// Level : Medium
// Time Complexity : O(H), Space Complexity : O(1)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class InorderPreSucc {
    public static List<Integer> succPredBST(TreeNode root, int key) {
        int predecessor = -1;
        int successor = -1;

        List<Integer> result = new ArrayList<>();

        TreeNode curr = root;

        while(curr != null){

            if(curr.val < key){
                predecessor = curr.val;

                curr = curr.right;
            }
            else{
                curr = curr.left;
            }
        }

        curr = root;
        
        while(curr != null){

            if(curr.val > key){
                successor = curr.val;

                curr = curr.left;
            }
            else{
                curr = curr.right;
            }
        }
        result.add(predecessor);
        result.add(successor);

        return result;
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(2);
        root.right = new TreeNode(10);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(12);

        int key = 10;
        List<Integer> result = succPredBST(root, key);

        System.out.println(result);
    }
}
