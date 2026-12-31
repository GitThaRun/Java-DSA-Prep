
import java.util.Stack;

// Implement the BSTIterator class that represents an iterator over the in-order traversal of a binary search tree (BST):

// BSTIterator(TreeNode root) Initializes an object of the BSTIterator class. The root of the BST is given as part of the constructor. The pointer should be initialized to a non-existent number smaller than any element in the BST.
// boolean hasNext() Returns true if there exists a number in the traversal to the right of the pointer, otherwise returns false.
// int next() Moves the pointer to the right, then returns the number at the pointer.

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(1), Space Complexity : O(1)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class BstIterator {
    private Stack<TreeNode> st;

    private void pushHelper(TreeNode root){

        while(root != null){
            st.push(root);
            root = root.left;
        }
    }
    public BstIterator(TreeNode root) {
        st = new Stack<>();

        pushHelper(root);
    }
    
    public int next() {
        
        TreeNode curr = st.pop();

        if(curr.right != null){
            pushHelper(curr.right);
        }

        return curr.val;
    }
    
    public boolean hasNext() {
        
        return !st.isEmpty();
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(7);

        root.left = new TreeNode(3);
        root.right = new TreeNode(15);

        root.right.left = new TreeNode(9);
        root.right.right = new TreeNode(20);

        BstIterator obj = new BstIterator(root);

        System.out.println(obj.next());
        System.out.println(obj.next());
        System.out.println(obj.hasNext());
        System.out.println(obj.next());
    }
}
