// You are given a 0-indexed string hamsters where hamsters[i] is either:

// 'H' indicating that there is a hamster at index i, or
// '.' indicating that index i is empty.
// You will add some number of food buckets at the empty indices in order to feed the hamsters. A hamster can be fed if there is at least one food bucket to its left or to its right. More formally, a hamster at index i can be fed if you place a food bucket at index i - 1 and/or at index i + 1.

// Return the minimum number of food buckets you should place at empty indices to feed all the hamsters or -1 if it is impossible to feed all of them.

// Input: hamsters = "H..H"
// Output: 2

// Platform : Leetcode
// Level : Medium
// Time Complexity : O(n), Space Complexity : O(n)

public class MinFoodBuckets {
    public static int minimumBuckets(String hamsters) {
        
        char[] arr = hamsters.toCharArray();

        int count = 0;

        for(int i = 0;i < arr.length;i++){

            if(arr[i] != 'H') continue;

            if(i > 0 && arr[i - 1] == 'B') continue;

            if(i + 1 < arr.length && arr[i + 1] == '.'){
                
                arr[i + 1] = 'B';

                count++;
            }

            else if(i > 0 && arr[i - 1] == '.'){
                arr[i - 1] = 'B';
                count++;
            }
            else{
                return -1;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        
        String hamsters = "H..H";
        int result = minimumBuckets(hamsters);
        System.out.println(result);
    }
}
