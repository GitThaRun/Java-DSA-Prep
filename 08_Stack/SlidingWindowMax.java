// You are given an array of integers nums, there is a sliding window of size k which is moving from the very left of the array to the very right. You can only see the k numbers in the window. Each time the sliding window moves right by one position.

// Return the max sliding window.

// Example 1:

// Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
// Output: [3,3,5,5,6,7]

// Platform : Leetcode
// Level : Hard
// Time Complexity : O(n), Space Complexity : O(n)

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class SlidingWindowMax {
    public static int[] maxSlidingWindow(int[] arr,int k){
        int n = arr.length;
        int idx = 0;

        int[] res = new int[n - k + 1];

        Deque<Integer> deq = new LinkedList<>();
        
        for(int i = 0;i < n;i++){
            if(!deq.isEmpty() && deq.peekFirst() <= i - k){
                deq.pollFirst();
            }

            while(!deq.isEmpty() && arr[deq.peekLast()] < arr[i]){
                deq.pollLast();
            }

            deq.offerLast(i);

            if(i >= k - 1){
                res[idx++] = arr[deq.peekFirst()];
            }
        }
        return res;
    }
    public static void main(String[] args) {
        int[] nums = {1,3,-1,-3,5,3,6,7};
        int k = 3;

        int[] result = maxSlidingWindow(nums, k);
        System.out.println(Arrays.toString(result));
    }
}
