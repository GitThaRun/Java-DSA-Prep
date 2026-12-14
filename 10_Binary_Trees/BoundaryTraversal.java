
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

// Given a root of Binary Tree, perform the boundary traversal of the tree. 

// The boundary traversal is the process of visiting the boundary nodes of the binary tree in the anticlockwise direction, starting from the root.

// The boundary of a binary tree is the concatenation of the root, the left boundary, the leaves ordered from left-to-right, and the reverse order of the right boundary.

// The left boundary is the set of nodes defined by the following:

// The root node's left child is in the left boundary. If the root does not have a left child, then the left boundary is empty.
// If a node in the left boundary and has a left child, then the left child is in the left boundary.
// If a node is in the left boundary, has no left child, but has a right child, then the right child is in the left boundary.
// The leftmost leaf is not in the left boundary.
// The right boundary is similar to the left boundary, except it is the right side of the root's right subtree. Again, the leaf is not part of the right boundary, and the right boundary is empty if the root does not have a right child.

// Platform : SDE Sheet
// Level : Hard
// Time Complexity : O(N), Space Complexity : O(H)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class BoundaryTraversal {
    private static boolean isLeaf(TreeNode node){
        return node.left == null && node.right == null;
    }

    private static void addLeftBoundary(TreeNode node,List<Integer> result){

        while(node != null){

            if(!isLeaf(node)){
                result.add(node.val);
            }

            if(node.left != null){
                node = node.left;
            }

            else{
                node = node.right;
            }
        }
    }

    private static void addLeaves(TreeNode node,List<Integer> result){

        if(node == null) return;

        if(isLeaf(node)){
            result.add(node.val);
            return;
        }

        addLeaves(node.left,result);
        addLeaves(node.right,result);
    }

    private static void addRightBoundary(TreeNode node,List<Integer> result){

        Stack<Integer> st = new Stack<>();

        while(node != null){

            if(!isLeaf(node)){
                st.push(node.val);
            }

            if(node.right != null){
                node = node.right;
            }
            
            else{
                node = node.left;
            }
        }

        while(!st.isEmpty()){
            result.add(st.pop());
        }
    } 
    public static List<Integer> boundary(TreeNode root) {

        List<Integer> result = new ArrayList<>();

        if(root == null) return result;

        if(!isLeaf(root)){
            result.add(root.val);
        }

        else{
            result.add(root.val);
            return result;
        }

        addLeftBoundary(root.left,result);

        addLeaves(root,result);

        addRightBoundary(root.right,result);

        return result;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);

        root.left.right = new TreeNode(5);
        root.left.right.left = new TreeNode(8);
        root.left.right.right = new TreeNode(9);
        
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        List<Integer> boundaryNodes = boundary(root);
        System.out.println("Boundary Traversal: " + boundaryNodes);
    }
}
