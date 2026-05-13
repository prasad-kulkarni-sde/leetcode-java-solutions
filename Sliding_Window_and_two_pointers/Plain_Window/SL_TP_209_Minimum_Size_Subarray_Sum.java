package Sliding_Window_and_two_pointers.Plain_Window;
/*Given an array of positive integers nums and a positive integer target, return the minimal length of a subarray whose sum is greater
 than or equal to target. If there is no such subarray, return 0 instead.

 tried hard, Solved using chatGPT : ( */

class Solution209 {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0,r=0,sum=0,min_len=nums.length;
        for(int i:nums){
            sum+=i;
        }
        if(sum<target){
            return 0;
        }
        if(sum==target){
            return min_len;
        }
        sum=0;
        while (r < nums.length || sum >= target) {
            if (sum < target && r < nums.length) {
                sum += nums[r++];
            } else {
                min_len = Math.min(min_len, r - l);
                sum -= nums[l++];
            }
        }
        return min_len;
    }
}
public class SL_TP_209_Minimum_Size_Subarray_Sum {
    public static void main(String[] args) {
        int[]nums = {2,3,1,2,4,3};
        Solution209 sol= new Solution209();
        System.out.println(sol.minSubArrayLen(7, nums));


    }
}

/*Preferred approach
*
* class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l = 0, sum = 0, min_len = Integer.MAX_VALUE;

        for (int r = 0; r < nums.length; r++) {
            sum += nums[r];

            // shrink while window is valid
            while (sum >= target) {
                min_len = Math.min(min_len, r - l + 1);
                sum -= nums[l++];
            }
        }

        return (min_len == Integer.MAX_VALUE) ? 0 : min_len;
    }
}
*/