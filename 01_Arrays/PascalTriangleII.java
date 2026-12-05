
import java.util.ArrayList;
import java.util.List;

// Given an integer rowIndex, return the rowIndexth (0-indexed) row of the Pascal's triangle.

// In Pascal's triangle, each number is the sum of the two numbers directly above it

// Example 1:

// Input: rowIndex = 3
// Output: [1,3,3,1]

public class PascalTriangleII {
    public static List<Integer> getRow(int rowIndex) {
        List<Integer> res = new ArrayList<>();

        long curr = 1;
        res.add(1);

        for(int i = 1; i <= rowIndex;i++){
            curr = curr * (rowIndex - i + 1) / i;

            res.add((int) curr);
        }
        return res;
    }
    public static void main(String[] args) {
        int rowIndex = 3;
        System.out.println(getRow(rowIndex));
    }
}
