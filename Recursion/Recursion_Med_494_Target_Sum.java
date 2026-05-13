package Recursion;
class Solution494 {
    public int solve(int[]nums,int target,int index,int sum){
        if(index==nums.length){
            if(target==sum)return 1;
            else return 0;
        }
        int left= solve(nums,target,index+1,sum-nums[index]);
        int right= solve(nums,target,index+1,sum+nums[index]);

        return left+right;
    }
    public int findTargetSumWays(int[] nums, int target) {
        return solve(nums,target,0,0);


    }
}
public class Recursion_Med_494_Target_Sum {
    public static void main(String[] args) {
        System.out.println(new Solution494().findTargetSumWays(new int[]{1,1,1,1,1},3));

    }
}
