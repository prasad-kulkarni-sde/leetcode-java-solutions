package Sliding_Window_and_two_pointers;
/*Given a binary array nums, you should delete one element from it.

Return the size of the longest non-empty subarray containing only 1's in the resulting array. Return 0 if there is no such subarray.

 On my Own*/
class Solution1493 {
    public int longestSubarray(int[] nums) {
        int l=0,r=0,max_len=0,limit=0,zeroes=0;
        while(r<nums.length){
            if(nums[r]==0){
                zeroes++;
            }
            while(zeroes>1 && l<nums.length-1){
                if(nums[l]==0 ){
                    zeroes--;
                }
                l++;
            }
            max_len= Math.max(max_len,r-l+1);
            r++;
        }
        return max_len-1;
    }
}
public class SL_TP_1493_Longest_Subarray_of_1s_After_Deleting_One_Element {
    public static void main(String[] args) {
        int[]nums = {0,1,1,1,0,1,1,0,1};
        System.out.println(new Solution1493().longestSubarray(nums));

    }
}
