package Sliding_Window_and_two_pointers.Plain_Window;
/*Given a binary array nums and an integer k, return the maximum number of consecutive 1's in the array if you can flip at most k 0's.*/
class Solution1004 { //best approach
    public int longestOnes(int[] nums, int k) {
        int zeroes=0, max_len=0,l=0,r=0;
        while(r<nums.length){
            if (nums[r]==0){
                zeroes++;
            }
            if (zeroes<=k){
                max_len= Math.max(max_len,r-l+1);
            }
            else {
                if (nums[l]==0){
                    zeroes--;
                }
                 l++;
            }
            r++;
        }
        return max_len;
    }
}
public class SL_TP_Med_1004_Max_Consecutive_Ones_III {
    public static void main(String[] args) {
        int[]nums = {1,1,1,0,0,0,1,1,1,1,0};
        int k = 2;
        System.out.println(new Solution1004().longestOnes(nums, k));

    }
}


/* n^2 approach
*
* class Solution1004 {
    public int longestOnes(int[] nums, int k) {
        int zeroes, max_len=0;
        for(int i=0;i<nums.length;i++){
            zeroes=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]==0){
                    zeroes++;
                }
                if(zeroes<=k){
                    max_len= Math.max(max_len,j-i+1);
                }
                else{
                    break;
                }
            }
        }
        return max_len;

    }
}*/

/*better approach
*
* public int longestOnes(int[] nums, int k) {
        int zeroes=0,max_len=0,l=0,r=0;
        while(r<nums.length){
            if(nums[r]==0){
                zeroes++;
            }
            while(zeroes>k){
                if(nums[l]==0) zeroes--;
                l++;
            }
            max_len = Math.max(max_len, r - l + 1);
            r++;
        }
        return max_len;
    }*/