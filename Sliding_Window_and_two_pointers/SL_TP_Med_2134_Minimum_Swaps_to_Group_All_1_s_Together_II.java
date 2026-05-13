package Sliding_Window_and_two_pointers;
class Solution2134 {
    public int minSwaps(int[] nums) {
        int totalOnes = 0;
        for (int n : nums) if (n == 1) totalOnes++;
        if (totalOnes == 0) return 0;

        int n = nums.length;
        int[] arr = new int[2 * n];
        for (int i = 0; i < 2 * n; i++) arr[i] = nums[i % n];

        int currOnes = 0, maxOnes = 0;

        for (int r = 0; r < arr.length; r++) {
            currOnes += arr[r];
            if (r >= totalOnes)
                currOnes -= arr[r - totalOnes];

            maxOnes = Math.max(maxOnes, currOnes);
        }

        return totalOnes - maxOnes;
    }
}

public class SL_TP_Med_2134_Minimum_Swaps_to_Group_All_1_s_Together_II {
    public static void main(String[] args) {
          int[]nums = {1,1,0,0,1};
        System.out.println(new Solution2134().minSwaps(nums));
    }
}
