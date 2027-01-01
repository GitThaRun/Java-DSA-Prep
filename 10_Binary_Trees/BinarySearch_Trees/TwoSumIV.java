
import java.util.Stack;

// Given the root of a binary search tree and an integer k, return true if there exist two elements in the BST such that their sum is equal to k, or false otherwise.

// Input: root = [5,3,6,2,4,null,7], k = 9
// Output: true

// Platform : Leetcode
// Level : Easy
// Time Complexity : O(N), Space Complexity : O(H)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

class BstIterator{
    private Stack<TreeNode> st;
    private boolean reverse;

    private void pushAll(TreeNode root){

        while(root != null){
            st.push(root);

            if(reverse == true){
                root = root.right;
            }
            else{
                root = root.left;
            }
        }
    }

    public BstIterator(TreeNode root,boolean isReverse){

        st = new Stack<>();
        reverse = isReverse;
        pushAll(root);
    }

    public int next(){

        TreeNode currNode = st.pop();

        if(reverse == true){
            pushAll(currNode.left);
        }
        else{
            pushAll(currNode.right);
        }

        return currNode.val;
    }
}
public class TwoSumIV {
    public boolean findTarget(TreeNode root, int k) {
        
        if(root == null) return false;

        BstIterator leftSub = new BstIterator(root,false);
        BstIterator rightSub = new BstIterator(root,true);

        int i = leftSub.next();
        int j = rightSub.next();

        while(i < j){

            int currSum = i + j;

            if(currSum == k) return true;

            if(currSum < k){
                i = leftSub.next();
            }
            else{
                j = rightSub.next();
            }
        }
        return false;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);

        root.right.right = new TreeNode(7);

        TwoSumIV obj = new TwoSumIV();

        System.out.println(obj.findTarget(root,9));
    }
}
