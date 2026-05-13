package Arrays;/*You are given an array of positive integers nums.

Alice and Bob are playing a game. In the game, Alice can choose either all single-digit numbers or all double-digit numbers from nums, and the rest of the numbers are given to Bob. Alice wins if the sum of her numbers is strictly greater than the sum of Bob's numbers.

Return true if Alice can win this game, otherwise, return false. Did it on my own*/

class Solution3232{
    public boolean canAliceWin(int[] nums) {
        int one_digit=0;
        int two_digit=0;
        for(int i:nums){
            if(i<10){
                one_digit+=i;
            }
            else{two_digit+=i;}
        }
        return one_digit != two_digit;
    }
}

public class Array_Prob_3232_Find_if_Digit_Game_Can_Be_Won {
    public static void main(String[] args) {
      int[]nums = {1,2,3,4,10};
      Solution3232 sol= new Solution3232();
      boolean is_it= sol.canAliceWin(nums);
        System.out.println(is_it);
    }
}
