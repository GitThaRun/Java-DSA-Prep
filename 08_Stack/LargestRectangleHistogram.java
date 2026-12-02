
import java.util.ArrayDeque;
import java.util.Deque;

// Given an array of integers heights representing the histogram's bar height where the width of each bar is 1, return the area of the largest rectangle in the histogram.

// Input: heights = [2,1,5,6,2,3]
// Output: 10

// Platform : Leetcode
// Level : Hard
// Time Complexity : O(n), Space Complexity : O(n)

public class LargestRectangleHistogram {
    public static int largestRectangleArea(int[] heights) {

        Deque<Integer> dq = new ArrayDeque<>();
        int n = heights.length;
        int maxArea = 0;

        for(int i = 0;i <= n;i++){

            int currHeight = i == n? 0 : heights[i];

            while(!dq.isEmpty() && heights[dq.peek()] >= currHeight){

                int height = heights[dq.pop()];

                int width = dq.isEmpty()?i : i - dq.peek() - 1;

                int area =  height * width;

                maxArea = Math.max(maxArea,area);
            }

            if(i < n){
                dq.push(i);
            }
        }
        return maxArea;
    }   
    public static void main(String[] args) {
        int[] heights = {2,1,5,6,2,3};
        int result = largestRectangleArea(heights);
        System.out.println(result);
    }
}
