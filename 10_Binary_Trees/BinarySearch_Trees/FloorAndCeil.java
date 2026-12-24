
import java.util.ArrayList;
import java.util.List;

// Given a root of binary search tree and a key(node) value, find the floor and ceil value for that particular key value.

// Floor Value Node: Node with the greatest data lesser than or equal to the key value. 
// Ceil Value Node: Node with the smallest data larger than or equal to the key value.
// If a particular floor or ceil value is not present then output -1.

// Example 1:
// Input : root = [8, 4, 12, 2, 6, 10, 14] , key = 11
// Output : [10, 12]

// Platform : SDE Sheet
// Level : Easy
// Time Complexity : O(H), Space Complexity : O(1)

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class FloorAndCeil {
    public static List<Integer> floorCeilOfBST(TreeNode root, int key) {

        List<Integer> result = new ArrayList<>();

        int floor = -1, ceil = -1;

        while(root != null){

            if(root.val == key){
                floor = root.val;
                ceil = root.val;

                result.add(floor);
                result.add(ceil);
                break;
            }

            if(root.val < key){

                floor = root.val;
                root = root.right;
            }

            else{

                ceil = root.val;
                root = root.left;
            }
        }
        result.add(floor);
        result.add(ceil);
        
        return result;
    }

    public static void main(String[] args) {
        
        TreeNode root = new TreeNode(8);
        root.left = new TreeNode(4);
        root.right = new TreeNode(12);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(6);
        root.right.left = new TreeNode(10);
        root.right.right = new TreeNode(14);

        int target = 5;

        System.out.println(floorCeilOfBST(root, target));
    }
}
