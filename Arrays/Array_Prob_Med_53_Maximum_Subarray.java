package Arrays;

import java.util.ArrayList;
import java.util.List;

/*Given an integer array nums, find the subarray with the largest sum, and return its sum.
*
* Did it using striver's video */
class Solution53 {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int max= Integer.MIN_VALUE;
        for(int i:nums){
            sum+=i;
            max= Math.max(max,sum);
            if(sum<0){
                sum=0;
            }
        }
        return max;
    }
}
public class Array_Prob_Med_53_Maximum_Subarray {
    public static void main(String[] args) {
        int[]nums = {-2,1,-3,4,-1,2,1,-5,4};
        Solution53 sol = new Solution53();
        System.out.println(sol.maxSubArray(nums));
    }
}
