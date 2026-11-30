
import java.util.Stack;

// Given an array of integers arr, find the sum of min(b), where b ranges over every (contiguous) subarray of arr. Since the answer may be large, return the answer modulo 109 + 7.

// Example 1:

// Input: arr = [3,1,2,4]
// Output: 17

// Platform : Leetcode
// Level : Medium 
// Time Complexity : O(n), Space Complexity : O(n)

public class SumOfSubarrayMin {
    public static int[] findPse(int[] arr){
        int n = arr.length;
        int[] pse = new int[n];

        Stack<Integer> st = new Stack<>();
        
        for(int i = 0; i < n;i++){

            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            pse[i] = st.isEmpty()? -1 : st.peek();

            st.push(i);
        }
        return pse;
    }

    public static int[] findNse(int[] arr){
        int n = arr.length;
        int[] nse = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = n - 1;i >= 0;i--){
            
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }

            nse[i] = st.isEmpty()? n : st.peek();

            st.push(i);
        }
        return nse;
    }
    public static int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        long MOD = 1_000_000_007L;

        int[] pse = findPse(arr);
        int[] nse = findNse(arr);

        long sum = 0;

        for(int i = 0;i < n;i++){

            long left = i - pse[i];
            long right = nse[i] - i;

            long contribution = ((long) arr[i] * left % MOD) * right % MOD;

            sum = (sum + contribution) % MOD;
        }
        return (int) sum;
    }
    public static void main(String[] args) {
        int[] arr = {3,1,2,4};

        System.out.println(sumSubarrayMins(arr));
    }
}
