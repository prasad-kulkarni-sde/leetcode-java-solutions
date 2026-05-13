package Greedy_Algorithm;
class Solution45 {
    public int jump(int[] nums) {
        int jumps=0,l=0,r=0;
        while(r<nums.length-1){
            int farthest=0;
            for(int i=l;i<=r;i++){
                farthest=Math.max(i+nums[i],farthest);
            }
            l=r+1;
            r=farthest;
            jumps++;
        }
        return jumps;
    }
}
public class Greedy_Med_45_Jump_Game_II {
    public static void main(String[] args) {
        int[]nums = {2,3,1,1,4};
        System.out.println(new Solution45().jump(nums));

    }
}
