
import java.util.Stack;

// You are given a stack of integers. Your task is to reverse the stack using recursion. You may only use standard stack operations (push, pop, top/peek, isEmpty). You are not allowed to use any loop constructs or additional data structures like arrays or queues.

// Your solution must modify the input stack in-place to reverse the order of its elements.

// Example 1:
// Input: stack = [4, 1, 3, 2]

// Output: [2, 3, 1, 4]

// Platform : Striver SDE sheet
// Level : Medium
// Time Complexity : O(n^2), Space Complexity : O(n)

public class ReverseAStack {
    public static void reverseStack(Stack<Integer> st) {
        // Your code goes here

        if(st.isEmpty()) return;

        int top = st.pop();

        reverseStack(st);

        insertAtBottom(st,top);
    }

    private static void insertAtBottom(Stack<Integer> st,int val){

        if(st.isEmpty()){
            st.push(val);
            return;
        }

        int top = st.pop();

        insertAtBottom(st,val);

        st.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(4);
        st.push(1);
        st.push(3);
        st.push(2);

        reverseStack(st);

        System.out.println(st);
    }
}
