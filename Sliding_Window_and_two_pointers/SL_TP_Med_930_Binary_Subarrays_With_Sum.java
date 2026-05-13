package Sliding_Window_and_two_pointers;
/*Given a binary array nums and an integer goal, return the number of non-empty subarrays with a sum goal.

A subarray is a contiguous part of the array.

Did it using chatGpt
*/
class Solution930 {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    private int atMost(int[] nums, int k) {
        if (k < 0) return 0;
        int l = 0, sum = 0, res = 0;
        for (int r = 0; r < nums.length; r++) {
            sum += nums[r];
            while (sum > k) {
                sum -= nums[l++];
            }
            res += (r - l + 1);
        }
        return res;
    }
}

public class SL_TP_Med_930_Binary_Subarrays_With_Sum {
    public static void main(String[] args) {
        int []nums = {1,0,1,0,1};
        int goal=2;
        System.out.println(new Solution930().numSubarraysWithSum(nums,goal));

    }
}
