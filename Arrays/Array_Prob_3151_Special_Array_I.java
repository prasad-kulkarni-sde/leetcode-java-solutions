package Arrays;/*An array is considered special if the parity of every pair of adjacent elements is different. In other words, one element in each pair must be even, and the other must be odd.

You are given an array of integers nums. Return true if nums is a special array, otherwise, return false.

I did it on my own but below is solution with best tc*/

class Solution3151 {
    public boolean isArraySpecial(int[] nums) {
        if(nums.length==1){
            return true;
        }
        for(int i=1;i<nums.length;i++){
            if((nums[i] % 2) == (nums[i - 1] % 2)){
                return false;
            }
        }
        return true;
    }
}

public class Array_Prob_3151_Special_Array_I {
    public static void main(String[] args) {
        int[]nums={5,2,4,1};
        Solution3151 sol= new Solution3151();
        boolean is_it= sol.isArraySpecial(nums);
        System.out.println(is_it);
    }
}
