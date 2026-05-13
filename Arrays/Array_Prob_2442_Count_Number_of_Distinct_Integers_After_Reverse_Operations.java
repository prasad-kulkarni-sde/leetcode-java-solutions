package Arrays;/*You are given an array nums consisting of positive integers.

You have to take each integer in the array, reverse its digits, and add it to the end of the array. You should apply this operation to the original integers in nums.

Return the number of distinct integers in the final array.

It's a chatGPT code*/

import java.util.Arrays;

class Solution2442 {
    public int countDistinctIntegers(int[] nums) {
        int n = nums.length;
        int[] all = new int[2 * n];

        for (int i = 0; i < n; i++) {
            all[i] = nums[i];
            all[n + i] = reverse(nums[i]);
        }

        Arrays.sort(all);

        int count = 1;
        for (int i = 1; i < all.length; i++) {
            if (all[i] != all[i - 1]) {
                count++;
            }
        }

        return count;
    }

    private int reverse(int num) {
        int rev = 0;
        while (num > 0) {
            rev = rev * 10 + num % 10;
            num /= 10;
        }
        return rev;
    }
}


public class Array_Prob_2442_Count_Number_of_Distinct_Integers_After_Reverse_Operations {
    public static void main(String[] args) {
        int[]nums = {1,13,10,12,31};
        Solution2442 sol= new Solution2442();
        int count= sol.countDistinctIntegers(nums);
        System.out.println(count);

    }
}
