package Sliding_Window_and_two_pointers;
/*You are given an integer array nums and two integers minK and maxK.

A fixed-bound subarray of nums is a subarray that satisfies the following conditions:

The minimum value in the subarray is equal to minK.
The maximum value in the subarray is equal to maxK.
Return the number of fixed-bound subarrays.

A subarray is a contiguous part of an array.

Did it using chatGPT
*/
class Solution2444 {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long res = 0;
        int lastMin = -1, lastMax = -1, leftBound = -1;

        for (int r = 0; r < nums.length; r++) {
            if (nums[r] < minK || nums[r] > maxK) {
                leftBound = r;
            }
            if (nums[r] == minK) lastMin = r;
            if (nums[r] == maxK) lastMax = r;

            res += Math.max(0, Math.min(lastMin, lastMax) - leftBound);
        }
        return res;
    }
}

public class SL_TP_Hard_2444_Count_Subarrays_With_Fixed_Bounds {
    public static void main(String[] args) {
        int[] nums = {1,3,5,2,7,5};
        int  minK = 1, maxK = 5;
        System.out.println(new Solution2444().countSubarrays(nums,minK,maxK));

    }
}
