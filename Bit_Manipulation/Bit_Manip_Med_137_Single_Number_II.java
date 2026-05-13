package Bit_Manipulation;
/*
Given an integer array nums where every element appears three times except for one, which appears exactly once. Find the single element and return it.

You must implement a solution with a linear runtime complexity and use only constant extra space.

 OMO and striver */
class Solution137 {
    public int singleNumber(int[] nums) {
        int ones=0,twos=0;
        for(int i:nums){
            ones= (ones ^ i) & ~twos;
            twos= (twos^i)& ~ones;
        }
        return ones;
    }
}
public class Bit_Manip_Med_137_Single_Number_II {
    public static void main(String[] args) {
        int []nums = {2,2,3,2};
        Solution137 sol= new Solution137();
        System.out.println(sol.singleNumber(nums));
    }
}

/*My approach

class Solution {
    public int singleNumber(int[] nums) {
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i+=3){
            if(nums[i]!=nums[i-1]){
                return nums[i-1];
            }
        }
        return nums[nums.length-1];
    }
}
 */