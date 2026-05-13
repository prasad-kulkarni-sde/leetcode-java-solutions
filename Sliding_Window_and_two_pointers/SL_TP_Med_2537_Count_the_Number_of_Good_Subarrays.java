package Sliding_Window_and_two_pointers;

import java.util.HashMap;
import java.util.Map;
// Did it using chatGPT
class Solution2537 {
    public long countGood(int[] nums, int k) {
        long count = 0;
        long pairs = 0;
        int l = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for (int r = 0; r < nums.length; r++) {
            pairs += map.getOrDefault(nums[r], 0);
            map.put(nums[r], map.getOrDefault(nums[r], 0) + 1);

            while (pairs >= k) {
                count += nums.length - r;
                map.put(nums[l], map.get(nums[l]) - 1);
                pairs -= map.get(nums[l]);
                l++;
            }
        }
        return count;
    }
}

public class SL_TP_Med_2537_Count_the_Number_of_Good_Subarrays {
    public static void main(String[] args) {
        int[]nums = {3,1,4,3,2,2,4};
        int k = 2;
        System.out.println(new Solution2537().countGood(nums,k));

    }
}
