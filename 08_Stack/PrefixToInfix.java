// You are given a valid arithmetic expression in prefix notation. Your task is to convert it into a fully parenthesized infix expression.

// Prefix notation (also known as Polish notation) places the operator before its operands. In contrast, infix notation places the operator between operands.

// Your goal is to convert the prefix expression into a valid fully parenthesized infix expression.

// Platform : Striver SDE Sheet
// Time Complexity : O(n), Space Complexity : O(n) 

import java.util.Stack;

public class PrefixToInfix {
    public static String convertToInfix(String s){

        Stack<String> ans = new Stack<>();

        for(int i = s.length() - 1;i >= 0;i--){

            char ch = s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                ans.push(String.valueOf(ch));
            }

            else{
                String top1 = ans.pop();
                String top2 = ans.pop();

                String expression = "(" + top1 + ch + top2 + ")";

                ans.push(expression);
            }
        }

        return ans.pop();
    }
    public static void main(String[] args) {
        String exp = "*+PQ-MN";

        System.out.println(convertToInfix(exp));
    }
}
