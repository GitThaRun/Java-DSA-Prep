
import java.util.Stack;

// You are keeping the scores for a baseball game with strange rules. At the beginning of the game, you start with an empty record.

// You are given a list of strings operations, where operations[i] is the ith operation you must apply to the record and is one of the following:

// An integer x.
// Record a new score of x.
// '+'.
// Record a new score that is the sum of the previous two scores.
// 'D'.
// Record a new score that is the double of the previous score.
// 'C'.
// Invalidate the previous score, removing it from the record.
// Return the sum of all the scores on the record after applying all the operations.

// platform : Leetcode
// Level : Easy
// Time Complexity : O(n), Space Complexity : O(n)

public class BasebsllGame {
    public static int calPoints(String[] operations) {
        
        Stack<Integer> st = new Stack<>();

        for(String s : operations){

            if(s.equals("+")){

                int top1 = st.pop();
                int top2 = st.peek();

                int sum = top1 + top2;

                st.push(top1);
                st.push(sum);
            }

            else if(s.equals("D")){

                int doubled = st.peek() * 2;

                st.push(doubled);
            }

            else if(s.equals("C")){

                st.pop();
            }

            else{
                st.push(Integer.parseInt(s));
            }
        }

        int ans = 0;

        while(!st.isEmpty()){
            ans += st.pop();
        }

        return ans;
    }
    public static void main(String[] args) {
        
        String[] operations = {"5","2","C","D","+"};
        int result = calPoints(operations);
        System.out.println(result); 
    }
}
