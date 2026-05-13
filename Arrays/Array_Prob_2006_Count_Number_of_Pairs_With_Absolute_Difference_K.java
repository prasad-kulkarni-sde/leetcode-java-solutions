package Arrays;/*Given an integer array nums and an integer k, return the number of pairs (i, j) where i < j such that |nums[i] - nums[j]| == k.
* Did it on my own, but below is better solution*/

class Solution2006 {
    public int countKDifference(int[] nums, int k) {
        int[] freq = new int[101];
        int ans = 0;

        for (int num : nums) {
            if (num - k >= 0) ans += freq[num - k];
            if (num + k <= 100) ans += freq[num + k];
            freq[num]++;
        }

        return ans;
    }
}

public class Array_Prob_2006_Count_Number_of_Pairs_With_Absolute_Difference_K {
    public static void main(String[] args) {
        int[] nums = {1,2,2,1};
        Solution2006 sol= new Solution2006();
        int ans= sol.countKDifference(nums,1);
        System.out.println(ans);

    }
}
