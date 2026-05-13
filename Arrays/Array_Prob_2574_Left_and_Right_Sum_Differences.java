package Arrays;/* I needed to Define two arrays leftSum and rightSum where:

leftSum[i] is the sum of elements to the left of the index i in the array nums. If there is no such element, leftSum[i] = 0.
rightSum[i] is the sum of elements to the right of the index i in the array nums. If there is no such element, rightSum[i] = 0.
Return an integer array answer of size n where answer[i] = |leftSum[i] - rightSum[i]|.

I did it on my own, but runtime was not so good, it was 3 m/s */

class Solution2574 {
    public void leftRightDifference(int[] nums) {
        int [] leftsum= new int[nums.length];
        int [] rightsum= new int[nums.length];
        int [] answer= new int[nums.length];
        leftsum[0]=0;
        rightsum[nums.length-1]=0;
        for(int i=0;i<nums.length;i++) {
            if (i != 0) {
                leftsum[i] += nums[i - 1] + leftsum[i - 1];
            }
        }
        for(int i=nums.length-1;i>=0;i--){
            if(i!=nums.length-1){
                rightsum[i]= rightsum[i+1] + nums[i+1];
            }
            answer[i]= Math.abs(leftsum[i]-rightsum[i]);
        }
        for(int i : leftsum){
            System.out.print(i+" ");
        }
        System.out.println();
        for(int i : rightsum){
            System.out.print(i+" ");
        }
        System.out.println();
        for(int i : answer){
            System.out.print(i+" ");
        }
    }
}
public class Array_Prob_2574_Left_and_Right_Sum_Differences {
    public static void main(String[] args) {
       int []nums= {10,4,8,3};
       Solution2574 sol= new Solution2574();
       sol.leftRightDifference(nums);
    }
}
