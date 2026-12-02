
import java.util.ArrayDeque;
import java.util.Deque;

// Given a rows x cols binary matrix filled with 0's and 1's, find the largest rectangle containing only 1's and return its area.

// Input: matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
// Output: 6

// Platform : Leetcode
// Level : Hard
// Time Complexity : O(r * c), Space Complexity : O(c)

public class MaximalRectangle {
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
    public static int maximalRectangle(char[][] matrix) {
        
        int maxArea = 0;
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        
        for(int i = 0;i < rows;i++){
            for(int j = 0; j < cols;j++){

                if(matrix[i][j] == '1'){
                    heights[j]++;
                }
                else{
                    heights[j] = 0;
                }
            }
            maxArea = Math.max(maxArea,largestRectangleArea(heights));
        }
        return maxArea;
    }
    public static void main(String[] args) {
        
        char[][] matrix = {
            {'1','0','1','0','0'},
            {'1','0','1','1','1'},
            {'1','1','1','1','1'},
            {'1','0','0','1','0'}
        };
        int result = maximalRectangle(matrix);
        System.out.println(result);
    }
}
