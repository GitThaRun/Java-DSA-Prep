
import java.util.Stack;

// Given string num representing a non-negative integer num, and an integer k, return the smallest possible integer after removing k digits from num.

// Example 1:

// Input: num = "1432219", k = 3
// Output: "1219"

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(n), Space Complexity : O(n)

public class RemoveKDigits {
    public static String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        int rem = k;

        for(char c : num.toCharArray()){
            while(rem > 0 && !st.isEmpty() && st.peek() > c){
                st.pop();
                rem--;
            }
            st.push(c);
        }
        while(rem > 0 && !st.isEmpty()){
            st.pop();
            rem--;
        }

        StringBuilder res = new StringBuilder();


        while(!st.isEmpty()){
            res.append(st.pop());
        }

        res.reverse();

        int start = 0;
        while(start < res.length() && res.charAt(start) == '0'){
            start++;
        }

        if(start == res.length()) return "0";

        return res.substring(start);
    }
    public static void main(String[] args) {
        String num = "1432219";
        int k = 3;

        System.out.println(removeKdigits(num, k));
    }
}
