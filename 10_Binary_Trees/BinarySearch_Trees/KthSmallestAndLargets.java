// Given the root of a Binary Search Tree and a valid rank K, find the Kth smallest and Kth largest node values. Return an array containing the Kth smallest value first and the Kth largest value second. Ranks start from one, and K does not exceed the number of nodes in the tree.

// Example 1
// Input: Root of tree with nodes [5, 3, 6, 2, 4, null, null, 1], K = 3
// Output: [3, 4]

// Platform : Striver SDE Sheet
// Level : Medium
// Time Complexity : O(H + K), O(H)

import java.util.Arrays;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class KthSmallestAndLargets {
    private static int count1 = 0;
    private static int count2 = 0;

    private static int smallestVal = -1;
    private static int largestVal = -1;

    private static void findSmallest(TreeNode root,int k){

        if(root == null || count1 >= k) return;

        findSmallest(root.left,k);

        if(count1 >= k) return;
        
        count1++;

        if(count1 == k){
            smallestVal = root.val;
            return;
        }

        findSmallest(root.right, k);
    }

    private static void findLargest(TreeNode root,int k){

        if(root == null || count2 >= k) return;

        findLargest(root.right,k);

        if(count2 >= k) return;

        count2++;
        if(count2 == k){
            largestVal = root.val;
            return;
        }

        findLargest(root.left,k);
    }

    private static int[] findSmallestAndLargest(TreeNode root,int k){

        count1 = count2 = 0;
        smallestVal = largestVal = -1;

        findSmallest(root, k);
        findLargest(root, k);

        int[] result = new int[2];
        result[0] = smallestVal;
        result[1] = largestVal;

        return result;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(2);
        root.left.left.left = new TreeNode(1);

        root.left.right = new TreeNode(4);

        int k = 3;

        int[] res = findSmallestAndLargest(root, k);

        System.out.println(Arrays.toString(res));
    }    
}
