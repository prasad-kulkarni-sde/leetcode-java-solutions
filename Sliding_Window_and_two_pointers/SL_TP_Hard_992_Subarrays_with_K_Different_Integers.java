package Sliding_Window_and_two_pointers;

import java.util.HashMap;
import java.util.Map;
/*Given an integer array nums and an integer k, return the number of good subarrays of nums.

A good array is an array where the number of different integers in that array is exactly k.

For example, [1,2,3,1,2] has 3 different integers: 1, 2, and 3.
A subarray is a contiguous part of an array.

I did it on my own : ) */
class Solution992 {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
    public int atMost(int[] nums, int k) {
        Map<Integer,Integer> map= new HashMap<>();
        int l=0,r=0,count=0;
        while(r<nums.length){
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            while(map.size()>k){
                map.put(nums[l],map.get(nums[l])-1);
                if(map.get(nums[l])==0) map.remove(nums[l]);
                l++;
            }

            count+=r-l+1;

            r++;

        }
        return count;

    }
}
public class SL_TP_Hard_992_Subarrays_with_K_Different_Integers {
    public static void main(String[] args) {
        int[]nums = {1,2,1,2,3};
        int k=2;
        System.out.println(new Solution992().atMost(nums,k));

    }
}
