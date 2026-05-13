package Arrays;

import java.util.Arrays;
/*You are given a 0-indexed integer array nums of even length and there is also an empty array arr. Alice and Bob decided to play a game where in every round Alice and Bob will do one move. The rules of the game are as follows:

Every round, first Alice will remove the minimum element from nums, and then Bob does the same.
Now, first Bob will append the removed element in the array arr, and then Alice does the same.
The game continues until nums becomes empty.
Return the resulting array arr.         I did it on my own using a hint*/

class Solution2974 {
    public int[] numberGame(int[] nums) {
        Arrays.sort(nums);
        int [] ans= new int[nums.length];
        for(int i=1;i<nums.length;i+=2){
            ans[i-1]=nums[i];
            ans[i]=nums[i-1];
        }
        return ans;

    }
}
public class Array_Prob_2974_Minimum_Number_Game {
    public static void main(String[] args) {
        int[]nums = {5,4,2,3};
        Solution2974 sol= new Solution2974();
        int []arr2 = sol.numberGame(nums);
        for(int i: arr2){
            System.out.print(i+ " ");
        }

    }
}
