/*There are 3n piles of coins of varying size, you and your friends will take piles of coins as follows:

In each step, you will choose any 3 piles of coins (not necessarily consecutive).
Of your choice, Alice will pick the pile with the maximum number of coins.
You will pick the next pile with the maximum number of coins.
Your friend Bob will pick the last pile.
Repeat until there are no more piles of coins.
Given an array of integers piles where piles[i] is the number of coins in the ith pile.

Return the maximum number of coins that you can have.


 Solved using 80% my own intuition and 20% through description */

package Arrays;

import java.util.Arrays;

class Solution1561 {
    public int maxCoins(int[] piles) {
        Arrays.sort(piles);
        int sum=0;
        for(int i=piles.length-2;i>=piles.length/3;i-=2) {
            sum += piles[i];
        }
        return sum;
    }
}
public class Array_Prob_Med_1561_Maximum_Number_of_Coins_You_Can_Get {
    public static void main(String[] args) {
        int[]piles = {9,8,7,6,5,1,2,3,4};
        Solution1561 sol= new Solution1561();
        System.out.println(sol.maxCoins(piles));

    }
}
