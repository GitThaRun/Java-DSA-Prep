
import java.util.Stack;

// Given a string s, remove duplicate letters so that every letter appears once and only once. The relative order of the letters that were not removed must be preserved. You must make sure your result is the smallest in lexicographical order among all possible results.

// Example 1:

// Input: s = "bcabc"
// Output: "abc"

// Platform: Leetcode
// Level: Medium
// Time Complexity: O(n), Space Complexity: O(n)

public class RemoveDuplicateLetters {
    public static String removeDuplicateLetters(String s) {
        
        int[] freq = new int[26];
        boolean visited[] = new boolean[26];
        Stack<Character> st = new Stack<>();

        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }

        for(char ch : s.toCharArray()){

            int idx = ch - 'a';

            freq[idx]--;

            if(visited[idx]) continue;

            while(!st.isEmpty() &&
                    st.peek() > ch &&
                    freq[st.peek() - 'a'] > 0){

                    char removed = st.pop();

                    visited[removed - 'a'] = false;
            }

            st.push(ch);
            visited[idx] = true;
        }

        StringBuilder result = new StringBuilder();

        for(char ch : st){
            result.append(ch);
        }

        return result.toString();
    }
    public static void main(String[] args) {
        
        String s = "bcabc";
        String result = removeDuplicateLetters(s);
        System.out.println(result);
    }
}
