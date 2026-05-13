package Arrays;/*You are given an integer array nums. In one move, you can pick an index i where 0 <= i < nums.length and increment nums[i] by 1.

Return the minimum number of moves to make every value in nums unique.

The test cases are generated so that the answer fits in a 32-bit integer.

Did it on my own + help from discussion*/

import java.util.Arrays;

class Solution945 {
    public int minIncrementForUnique(int[] nums) {
        if(nums.length==1){
            return 0;
        }
        int sum=0;
        Arrays.sort(nums);
        System.out.println("Array after sort ");
        for(int i: nums){
            System.out.print(i + " ");
        }
        System.out.println();
        for(int i=1; i<nums.length;i++){
            if(nums[i-1]>=nums[i]){
                sum+= (nums[i-1]-nums[i])+1;
                nums[i]+= (nums[i-1]-nums[i])+1;
            }
        }
        return sum;

    }
}

public class Array_Prob_Med_945_Minimum_Increment_to_Make_Array_Unique {
    public static void main(String[] args) {

        int[] nums=  {3,2,1,2,1,7};
        Solution945 sol= new Solution945();
        int sum= sol.minIncrementForUnique(nums);
        System.out.println(sum);
        for(int i:nums){
            System.out.print(i + " ");
        }
    }
}
