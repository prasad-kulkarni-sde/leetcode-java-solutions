package Arrays;/*Given a 0-indexed integer array nums of length n and an integer k, return the number of pairs (i, j) where 0 <= i < j < n, such that
  nums[i] == nums[j] and (i * j) is divisible by k. I did it on my own */


class Solution2176 {
    public int countPairs(int[] nums, int k) {
        int count=0;
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1; j<nums.length;j++){
                if(nums[i] == nums[j] && (i * j) % k==0 ){
                    count++;
                }
            }
        }
        return count;
    }
}

public class Array_Prob_2176_Count_Equal_and_Divisible_Pairs_in_an_Array {
    public static void main(String[] args) {
     int[] nums = {3,1,2,2,2,1,3};
        int k = 2;
        Solution2176 sol= new Solution2176();
        int count= sol.countPairs(nums,k);
        System.out.println(count);
    }
}
