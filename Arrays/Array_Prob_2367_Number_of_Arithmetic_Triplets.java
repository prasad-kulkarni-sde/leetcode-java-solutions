package Arrays;/*You are given a 0-indexed, strictly increasing integer array nums and a positive integer diff. A triplet (i, j, k) is an arithmetic triplet
  if the following conditions are met:

i < j < k,
nums[j] - nums[i] == diff, and
nums[k] - nums[j] == diff.
Return the number of unique arithmetic triplets.  I did it on my own, but its still a brute force approach, I need to change for better*/

class Solution2367 {
    public int arithmeticTriplets(int[] nums, int diff) {
        int count=0;
        for(int i=0; i<nums.length-2;i++){
            for(int j=i+1;j<nums.length-1;j++){
                if(nums[j] - nums[i] != diff){continue;}
                for(int k= j+1; k<nums.length;k++){
                    if(nums[k] - nums[j] == diff){
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
public class Array_Prob_2367_Number_of_Arithmetic_Triplets {
    public static void main(String[] args) {
       int[]nums = {0,1,4,6,7,10};
        int diff = 3;
        Solution2367 sol= new Solution2367();
        int count= sol.arithmeticTriplets(nums,diff);
        System.out.println(count);
    }
}
