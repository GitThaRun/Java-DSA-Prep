// You are given a valid postfix expression as a string, where:

// Operands are single lowercase English letters ('a' to 'z')
// Operators are binary: '+', '-', '*', '/'
// The expression contains no spaces and is guaranteed to be syntactically valid.

// Write a function to convert the given postfix expression into a valid infix expression.

// Use parentheses to clearly represent the evaluation order of the expression.

// Platfrom: Striver SDE Sheet
// Time Complexity: O(n), where n is the length of the postfix expression.
// Space Complexity: O(n), for the stack used to store intermediate expressions.

import java.util.Stack;

public class PostFixToInfix {
    public static String convertToInfix(String s){
        Stack<String> ans = new Stack<>();

        for(int i = 0;i < s.length();i++){
            char ch = s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                ans.push(String.valueOf(ch));
            }

            else{
                String top1 = ans.pop();
                String top2 = ans.pop();

                String expression = "(" + top2 + ch + top1 + ")";

                ans.push(expression);
            }
        }
        return ans.pop();
    }
    public static void main(String[] args) {
        String exp = "AB-DE+F*/";

        System.out.println(convertToInfix(exp));
    }
}
