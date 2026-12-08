// You are given a 0-indexed integer array nums of length n.

// The average difference of the index i is the absolute difference between the average of the first i + 1 elements of nums and the average of the last n - i - 1 elements. Both averages should be rounded down to the nearest integer.

// Return the index with the minimum average difference. If there are multiple such indices, return the smallest one.

// Note:

// The absolute difference of two numbers is the absolute value of their difference.
// The average of n elements is the sum of the n elements divided (integer division) by n.
// The average of 0 elements is considered to be 0.

// Platform : LeetCode
// Level : Medium
// Time Complexity : O(n), Space Complexity : O(1)

public class MinAvgDiff {
    public static int minimumAverageDifference(int[] nums) {
        
        int n = nums.length;
        long totalSum = 0;

        for(int num : nums){
            totalSum += num;
        }

        long firstSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for(int i = 0;i < n;i++){

            firstSum += nums[i];
            
            long firstAvg = firstSum / (i + 1);

            long lastSum = totalSum - firstSum;

            long lastAvg = 0;

            if(i != n - 1){
                lastAvg = lastSum / (n - i - 1);
            }

            long diff = Math.abs(firstAvg - lastAvg);

            if(diff < minDiff){
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {2,5,3,9,5,3};
        System.out.println(minimumAverageDifference(nums));
    }
}
