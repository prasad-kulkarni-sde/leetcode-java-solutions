package Sliding_Window_and_two_pointers.Plain_Window;
/* 90% my credit, 10% goes to chatGPT */
class Solution1658 {
    public int minOperations(int[] nums, int x) {
        if((nums[0])>x && (nums[nums.length-1])>x) return -1;
        int l=nums.length-1,r=0,count=0, sum=0,cnt=0,min_len=Integer.MAX_VALUE;
        int total = 0;
        for (int num : nums) total += num;
        if (x > total) return -1;

        while(sum<=x && r<nums.length){
            sum+=nums[r++];
            count++;
            if(sum==x) min_len= Math.min(count,min_len);

        }
        for(int i=r-1;i>=0;i--){
            sum-=nums[i];
            count--;
            while(sum<x && l>=0){
                sum+=nums[l];
                l--;
                count++;
            }
            if(sum==x) min_len= Math.min(count,min_len);
        }

        if(min_len!= Integer.MAX_VALUE) return min_len;
        else return -1;

    }
}
public class SL_TP_Med_1658_Minimum_Operations_to_Reduce_X_to_Zero {
    public static void main(String[] args) {
        int[]nums={1,1};
        System.out.println(new Solution1658().minOperations(nums,10));



    }
}
