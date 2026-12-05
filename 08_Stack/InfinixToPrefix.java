// Given a valid arithmetic expression in infix notation, return its equivalent prefix (Polish) notation.

// The expression can contain:
// - lowercase letters a–z as operands
// - the four binary operators + - * /
// - and round parentheses ( ) that enforce evaluation order
// - No whitespace appears in the input.
// The input is guaranteed to be syntactically correct (parentheses are balanced, every operator has two operands, etc.).

// Platform : Striver SDE Sheet
// Time Complexity : O(N), Space Complexity : O(N)

import java.util.Stack;

public class InfinixToPrefix {
    private static int priority(char ch){

        switch(ch){
            case '^' :
                return 3;

            case '*' : 
            case '/' :
                return 2;

            case '+':
            case '-':
                return 1;
            
            default:
                return -1;
        }
    }

    public static String convertToPreFix(String s){

        StringBuilder reversed = new StringBuilder(s).reverse();

        for(int i = 0;i < reversed.length();i++){

            if(reversed.charAt(i) == '('){
                reversed.setCharAt(i, ')');
            }

            else if(reversed.charAt(i) == ')'){
                reversed.setCharAt(i, '(');
            }
        }

        Stack<Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();

        for(int i = 0;i < reversed.length();i++){
            char ch = reversed.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                ans.append(ch);
            }

            else if(ch == '('){
                st.push(ch);
            }

            else if(ch == ')'){
                while(!st.isEmpty() && st.peek() != '('){
                    ans.append(st.pop());
                }

                st.pop();
            }

            else{

                while(!st.isEmpty() && 
                      st.peek() != '(' &&
                      priority(st.peek()) > priority(ch)){
                      
                      ans.append(st.pop());
                }
                st.push(ch);
            }
        }

        while(!st.isEmpty()){
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }

    public static void main(String[] args) {
        String expression = "(A+B)*C-D+F";

        System.out.println(convertToPreFix(expression));
    }
}
