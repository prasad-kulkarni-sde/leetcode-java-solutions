package Greedy_Algorithm;
class Solution55 {
    public boolean canJump(int[] nums) {
        int max=0;
        for(int i=0;i<nums.length;i++){
            if(max<i)return false;
            max= Math.max(max,i+nums[i]);

        }
        return true;

    }
}
public class Greedy_Med_55_Jump_Game {
    public static void main(String[] args) {
        int[]nums = {2,3,1,1,4};
        System.out.println(new Solution55().canJump(nums));

    }
}
