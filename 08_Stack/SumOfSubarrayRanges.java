
import java.util.Stack;

// You are given an integer array nums. The range of a subarray of nums is the difference between the largest and smallest element in the subarray.
// Return the sum of all subarray ranges of nums.
// A subarray is a contiguous non-empty sequence of elements within an array.

// Example 1:
// Input: nums = [1,2,3]
// Output: 4

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(n), Space Complexity : O(n)

public class SumOfSubarrayRanges {
    public static int[] findPse(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] pse = new int[n];

        for(int i = 0;i < n;i++){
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
        Stack<Integer> st = new Stack<>();
        int[] nse = new int[n];

        for(int i = n - 1;i >= 0;i--){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            nse[i] = st.isEmpty()? n : st.peek();

            st.push(i);
        }
        return nse;
    }

    public static int[] findPge(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] pge = new int[n];

        for(int i = 0;i < n;i++){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]){
                st.pop();
            }

            pge[i] = st.isEmpty()? -1 : st.peek();

            st.push(i);
        }
        return pge;
    }

    public static int[] findNge(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] nge = new int[n];

        for(int i = n - 1;i >= 0;i--){

            while(!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop();
            }

            nge[i] = st.isEmpty()? n : st.peek();

            st.push(i); 
        }
        return nge;
    }
    public static long sumOfSubarrayMin(int[] arr){
        
        int n = arr.length;

        int[] pse = findPse(arr);
        int[] nse = findNse(arr);

        long sum = 0;

        for(int i = 0;i < n;i++){

            long left = i - pse[i];
            long right = nse[i] - i;

            sum += (long) arr[i] * left * right;
        }
        return sum;
    }

    public static long sumOfSubarrayMax(int[] arr){
        int n = arr.length;

        int[] pge = findPge(arr);
        int[] nge = findNge(arr);

        long sum = 0;

        for(int i = 0;i < n;i++){

            int left = i - pge[i];
            int right = nge[i] - i;

            sum += (long) arr[i] * left * right;
        }
        return sum;
    }
    public static long subArrayRanges(int[] nums) {
        
        long maxRange = sumOfSubarrayMax(nums);
        long minRange = sumOfSubarrayMin(nums);

        return maxRange - minRange;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,3};

        System.out.println(subArrayRanges(nums));
    }
}
