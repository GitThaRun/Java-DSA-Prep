// A celebrity is a person who is known by everyone else at the party but does not know anyone in return. Given a square matrix M of size N x N where M[i][j] is 1 if person i knows person j, and 0 otherwise, determine if there is a celebrity at the party. Return the index of the celebrity or -1 if no such person exists.

// Note that M[i][i] is always 0.

// Example 1:
// Input: M = [ [0, 1, 1, 0], [0, 0, 0, 0], [1, 1, 0, 0], [0, 1, 1, 0] ]

// Output: 1

// Plaform: Leetcode
// Level : Medium
// Time Complexity: O(N), Space Complexity: O(1)

public class CandidateProblem {
    public static int celebrity(int[][] M) {
      int n = M.length;

      int top = 0, down = n - 1;

    while(top < down) {

        if(M[top][down] == 1){
            top++;
        }
        else{
            down--;
        }
    }
        int candidate = top;

        for(int i = 0;i < n;i++){

            if(i == candidate) continue;

            if(M[candidate][i] == 1 || M[i][candidate] == 0) return -1;
        }
        return top;
    }
    public static void main(String[] args) {

        int[][] M = { {0, 1, 1, 0}, {0, 0, 0, 0}, {1, 1, 0, 0}, {0, 1, 1, 0} };
        System.out.println(celebrity(M));
    }
}
