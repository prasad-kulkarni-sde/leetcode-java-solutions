package Sliding_Window_and_two_pointers;
/*You are given a 0-indexed integer array nums. A pair of integers x and y is called a strong pair if it satisfies the condition:

|x - y| <= min(x, y)
You need to select two integers from nums such that they form a strong pair and their bitwise XOR is the maximum among all strong pairs
 in the array.

Return the maximum XOR value out of all possible strong pairs in the array nums.

Note that you can pick the same integer twice to form a pair.
*/
class Solution2932 {
    public int maximumStrongPairXor(int[] nums) {
        int max=0;
        for(int i:nums){
            for(int j:nums){
                if(Math.abs(i-j)<=Math.min(i,j) && max< (i^j)) max=Math.max(max,i^j);

            }
        }
        return max;

    }
}
public class SL_TP_2932_Maximum_Strong_Pair_XOR_I {
    public static void main(String[] args) {
        int[]nums = {1,2,3,4,5};
        System.out.println(new Solution2932().maximumStrongPairXor(nums));
    }
}
