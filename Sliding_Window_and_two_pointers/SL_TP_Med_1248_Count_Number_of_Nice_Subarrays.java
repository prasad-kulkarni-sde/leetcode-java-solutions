package Sliding_Window_and_two_pointers;
class Solution1248 {
    public int numberOfSubarrays(int[] nums, int k) {
        int l=0,r=0,count=0,cnt=0;
        while(r<nums.length){
            if(nums[r]%2!=0){
                k--;
                cnt=0;
            }
            while(k==0){
                if(nums[l]%2!=0 ){
                    k++;
                }
                l++;
                cnt++;
            }

            count+=cnt;
            r++;

        }
        return count;
    }
}
public class SL_TP_Med_1248_Count_Number_of_Nice_Subarrays {
    public static void main(String[] args) {
        int[]nums = {1,1,2,1,1};
        int k = 3;
        System.out.println(new Solution1248().numberOfSubarrays(nums,k));

    }
}
