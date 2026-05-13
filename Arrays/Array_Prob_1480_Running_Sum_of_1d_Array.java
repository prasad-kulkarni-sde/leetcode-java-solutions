package Arrays;

class Solution1480 {
    public void runningSum(int[] nums) {
        for(int i=1;i<nums.length;i++){
            nums[i]= nums[i]+nums[i-1];
        }
    }
}
public class Array_Prob_1480_Running_Sum_of_1d_Array {
    public static void main(String[] args) {
        int[]nums = {5,3,1,1};
        Solution1480 sol= new Solution1480();
        sol.runningSum(nums);
        for(int i: nums){
            System.out.print(i+" ");
        }
    }
}
