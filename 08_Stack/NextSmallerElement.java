
import java.util.Stack;

// Given an array of integers arr, your task is to find the Next Smaller Element (NSE) for every element in the array.
// The Next Smaller Element for an element x is defined as the first element to the right of x that is smaller than x.
// If there is no smaller element to the right, then the NSE is -1.

// Example 1:
// Input: arr = [4, 8, 5, 2, 25]
// Output: [2, 5, 2, -1, -1]

// Platform : Striver SDE Sheet
// Level : Easy
// Time Complexity : O(n), Space Complexity : O(n)

public class NextSmallerElement {
    public static int[] nextSmallerElements(int[] arr) {
       
        int n = arr.length;
        int[] nse = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = n - 1;i >= 0;i--){
            while(!st.isEmpty() && st.peek() >= arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                nse[i] = -1;
            }
            else{
                nse[i] = st.peek();
            }

            st.push(arr[i]);
        }
        return nse;
    }
    public static void main(String[] args) {
        int[] nums = {4,8,5,2,25};
        int[] result = nextSmallerElements(nums);
        for(int i = 0;i < result.length;i++){
            System.out.print(result[i] + " ");
        }
    }
}
