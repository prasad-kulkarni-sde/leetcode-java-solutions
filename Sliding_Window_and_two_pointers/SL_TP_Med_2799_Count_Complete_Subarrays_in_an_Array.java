package Sliding_Window_and_two_pointers;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/*You are given an array nums consisting of positive integers.

We call a subarray of an array complete if the following condition is satisfied:

The number of distinct elements in the subarray is equal to the number of distinct elements in the whole array.
Return the number of complete subarrays.

A subarray is a contiguous non-empty part of an array.

I did it on my own */
class Solution2799 {
    public int countCompleteSubarrays(int[] nums) {
        Set<Integer> set= new HashSet<>();
        Map<Integer,Integer> map1= new HashMap<>();

        for (int num : nums) {
            set.add(num);
        }
        int limit= set.size(),l=0,r=0,count=0;
        while(r< nums.length){
            map1.put(nums[r], map1.getOrDefault(nums[r], 0) + 1);
            while(map1.size()==limit){
                count+= nums.length-r;
                map1.put(nums[l],map1.get(nums[l])-1);
                if (map1.get(nums[l])==0){
                    map1.remove(nums[l]);
                }
                l++;
            }
            r++;
        }
        return count;
    }
}
public class SL_TP_Med_2799_Count_Complete_Subarrays_in_an_Array {
    public static void main(String[] args) {
        int[]nums = {1,3,1,2,2};
        System.out.println(new Solution2799().countCompleteSubarrays(nums));

    }
}
