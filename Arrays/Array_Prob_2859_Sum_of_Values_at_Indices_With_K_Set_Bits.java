/*You are given a 0-indexed integer array nums and an integer k.

Return an integer that denotes the sum of elements in nums whose corresponding indices have exactly k set bits in their binary representation.

The set bits in an integer are the 1's present when it is written in binary.

For example, the binary representation of 21 is 10101, which has 3 set bits.

Solved with the help of discussion*/

package Arrays;

import java.util.ArrayList;
import java.util.List;

class Solution2859 {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int sum=0;
        for (int i = 0; i < nums.size(); i++) {
            if (Integer.bitCount(i)==k){
                sum+= nums.get(i);
            }
        }
        return sum;
    }
}
public class Array_Prob_2859_Sum_of_Values_at_Indices_With_K_Set_Bits {
    public static void main(String[] args) {
        List<Integer>nums = new ArrayList<>();
        nums.add(5);
        nums.add(10);
        nums.add(1);
        nums.add(5);
        nums.add(2);
        int k = 1;
        Solution2859 sol= new Solution2859();
        System.out.println(sol.sumIndicesWithKSetBits(nums,k));

    }
}
