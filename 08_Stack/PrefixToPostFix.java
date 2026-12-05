
import java.util.Stack;

// You are given a valid prefix expression consisting of binary operators and single-character operands. Your task is to convert it into a valid postfix expression.

// Prefix (Polish) notation places the operator before operands.

// Postfix (Reverse Polish) notation places the operator after operands.

// Platform : Striver SDE Sheet
// Time Complexity : O(n), Space Complexity : O(n)

public class PrefixToPostFix {
    public static String convertToPostfix(String s){
        
        Stack<String>  ans = new Stack<>();

        for(int i = s.length() - 1;i >= 0;i--){
            char ch = s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                ans.push(String.valueOf(ch));
            }
            else{
                String top1 = ans.pop();
                String top2 = ans.pop();

                String expression = top1 + top2 + ch;

                ans.push(expression);
            }
        }
        return ans.pop();
    }
    public static void main(String[] args) {
        String exp = "/-AB*+DEF";

        System.out.println(convertToPostfix(exp));
    }
}
