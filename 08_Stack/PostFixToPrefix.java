// You are given a valid postfix expression as a string, where:

// Operands are single lowercase English letters ('a' to 'z')
// Operators are binary: '+', '-', '*', '/'
// The expression contains no spaces and is guaranteed to be valid.
// Write a function to convert the postfix expression into a prefix expression, also as a string without spaces.

// Platform : Striver SDE Sheet
// Time Complexity : O(N), Space Complexity : O(N)

import java.util.Stack;

public class PostFixToPrefix {
    public static String convertToPrefix(String s){
        
        Stack<String>  ans = new Stack<>();

        for(int i = 0;i < s.length();i++){
            char ch = s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                ans.push(String.valueOf(ch));
            }
            else{
                String top1 = ans.pop();
                String top2 = ans.pop();

                String expression = ch + top2 + top1;

                ans.push(expression);
            }
        }
        return ans.pop();
    }
    public static void main(String[] args) {
        String exp = "AB-DE+F*/";

        System.out.println(convertToPrefix(exp));
    }
}
