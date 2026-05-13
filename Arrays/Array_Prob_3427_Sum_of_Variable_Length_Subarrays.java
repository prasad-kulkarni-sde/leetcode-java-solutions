package Arrays;
/*You are given an integer array nums of size n. For each index i where 0 <= i < n, define a subarray nums[start ... i] where start = max(0, i - nums[i]).

Return the total sum of all elements from the subarray defined for each index in the array.

OMO*/
class Solution3427 {
    public int subarraySum(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        int sum= nums[0];
        for(int i=1;i<nums.length;i++){
            int start= Math.max(0,i-nums[i]);
            for(int j= start;j<=i;j++){
                sum+= nums[j];
            }
        }
        return sum;
    }
}
public class Array_Prob_3427_Sum_of_Variable_Length_Subarrays {
    public static void main(String[] args) {
        int[] nums = {2,3,1};
        Solution3427 sol= new Solution3427();
        System.out.println(sol.subarraySum(nums));


    }
}
