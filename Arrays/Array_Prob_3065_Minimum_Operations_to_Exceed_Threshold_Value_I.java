package Arrays;

class Solution3065 {
    public int minOperations(int[] nums, int k) {
        int count=0;
        for(int i=0; i<nums.length;i++){
            if(nums[i]<k){
                count++;
            }
        }
        return count;
    }
}
public class Array_Prob_3065_Minimum_Operations_to_Exceed_Threshold_Value_I {
    public static void main(String[] args) {
        int[]nums = {2,11,10,1,3};
        int k = 10;
        Solution3065 sol= new Solution3065();
        int count= sol.minOperations(nums,k);
        System.out.println(count);
    }
}
