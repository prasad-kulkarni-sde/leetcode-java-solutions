package Sliding_Window_and_two_pointers;
/*Given an array of integers nums and an integer k, return the number of contiguous subarrays where the product of all the elements in
 the subarray is strictly less than k.

 OMO*/
class Solution713 {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int l=0,r=0, sum=1,count=0;
        while(r<nums.length){
            sum*=nums[r];
            while(sum>=k && l<nums.length){
                sum/=nums[l];
                if (sum==0) {sum=1;break;}
                l++;
            }
            if(sum<k)count+= r-l+1;
            r++;

        }
        return count;

    }
}
public class SL_TP_Med_713_Subarray_Product_Less_Than_K {
    public static void main(String[] args) {
        int[]nums={1,2,3,4,5};
        int k=1;
        System.out.println(new Solution713().numSubarrayProductLessThanK(nums,k));

    }
}
