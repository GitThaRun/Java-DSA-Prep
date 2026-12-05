import java.util.Stack;

// You are given a string expression representing a valid infix mathematical expression. Your task is to convert this expression into its equivalent postfix notation, also known as Reverse Polish Notation (RPN).

// The expression may include:

// Operands: single lowercase English letters (a to z) or single-digit numbers (0 to 9)
// Binary operators: +, -, *, /, ^
// Parentheses: ( and ) to indicate grouping and precedence
// Operator precedence (from highest to lowest):

// ^ (exponentiation)
// *, / (multiplication and division)
// +, - (addition and subtraction)
// Associativity:

// ^ is right-associative
// All other operators are left-associative
// Parentheses override standard precedence
// You must return the corresponding postfix expression as a string.

// The result must not contain any spaces or separators between characters.

// Platform : Striver SDE Sheet
// Time Complexity : O(N), Space Complexity : O(N)

public class InfixToPostFix {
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
    public static String convertToPostfix(String s){

        Stack<Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();

        for(int i = 0;i < s.length();i++){
            char ch = s.charAt(i);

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
                while(!st.isEmpty() && st.peek() != '(' && 
                        (priority(st.peek()) > priority(ch) ||
                        priority(st.peek()) == priority(ch) && ch != '^')){

                            ans.append(st.pop());
                }
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            ans.append(st.pop());
        }

        return ans.toString();
    }
    public static void main(String[] args) {
        String expression = "a+b*(c^d-e)";

        System.out.println(convertToPostfix(expression));
    }
}
