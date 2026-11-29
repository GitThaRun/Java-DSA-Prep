// We are given an array asteroids of integers representing asteroids in a row. The indices of the asteroid in the array represent their relative position in space.

// For each asteroid, the absolute value represents its size, and the sign represents its direction (positive meaning right, negative meaning left). Each asteroid moves at the same speed.

// Find out the state of the asteroids after all collisions. If two asteroids meet, the smaller one will explode. If both are the same size, both will explode. Two asteroids moving in the same direction will never meet.

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(n), Space Complexity : O(n)


import java.util.Stack;
public class AesteroidCollision {
    public static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        int n = asteroids.length;

        for(int a : asteroids){
            boolean isDestroyed = false;

            while(!st.isEmpty() && st.peek() > 0 && a < 0){

                if(st.peek() < Math.abs(a)){
                    st.pop();
                }

                else if(st.peek() == Math.abs(a)){
                    st.pop();
                    isDestroyed = true;
                    break;
                }
                else{
                    isDestroyed = true;
                    break;
                }
            }
            if(!isDestroyed){
                st.push(a);
            }
        }
        int[] result = new int[st.size()];

        for(int i = 0;i < st.size();i++){
            result[i] = st.get(i);
        }

        return result;
    }
    public static void main(String[] args) {
        int[] asteroids = {5, 10, -5};
        int[] result = asteroidCollision(asteroids);
        for(int i = 0;i < result.length;i++){
            System.out.print(result[i] + " ");
        }
    }
}
