
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class PreOrderStack {
    public static List<Integer> preorderTraversal(TreeNode root){

        List<Integer> result = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();

        if(root == null) return result;

        st.push(root);

        while(!st.isEmpty()){

            root = st.pop();

            result.add(root.val);

            if(root.right != null){
                st.push(root.right);
            }

            if(root.left != null){
                st.push(root.left);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.left.right.left = new TreeNode(6);

        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(8);

        root.right.right.left = new TreeNode(9);
        root.right.right.right = new TreeNode(10);
        
        List<Integer> result = preorderTraversal(root);

        System.out.println("Preorder Traversal: " + result);
        

    }
}
