package Arrays;
class Solution3701 {
    public int alternatingSum(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0) sum+=nums[i];
            else sum-=nums[i];
        }
        return sum;

    }
}
public class Array_Prob_3701_Compute_Alternating_Sum {
    public static void main(String[] args) {
        int[]nums = {1,3,5,7};
        System.out.println(new Solution3701().alternatingSum(nums));
        int[]arr= nums.clone();

    }
}
