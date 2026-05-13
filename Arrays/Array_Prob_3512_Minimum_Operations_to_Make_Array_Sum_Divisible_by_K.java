package Arrays;/*You are given an integer array nums and an integer k. You can perform the following operation any number of times:

Select an index i and replace nums[i] with nums[i] - 1.
Return the minimum number of operations required to make the sum of the array divisible by k.

Did it on my own, unfortunately, hint was the answer*/

class Solution3512 {
    public int minOperations(int[] nums, int k) {
        int sum=0;
        for(int i:nums){
            sum+=i;
        }
        return sum%k;
    }
}
public class Array_Prob_3512_Minimum_Operations_to_Make_Array_Sum_Divisible_by_K {
    public static void main(String[] args) {
        int[]nums={6,5,2,0,4};
        Solution3512 sol= new Solution3512();

        int result= sol.minOperations(nums,5);
        System.out.println(result);

    }
}
