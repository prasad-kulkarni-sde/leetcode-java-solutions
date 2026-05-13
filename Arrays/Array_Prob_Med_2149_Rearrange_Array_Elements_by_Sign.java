package Arrays;
/*You are given a 0-indexed integer array nums of even length consisting of an equal number of positive and negative integers.

You should return the array of nums such that the the array follows the given conditions:

Every consecutive pair of integers have opposite signs.
For all integers with the same sign, the order in which they were present in nums is preserved.
The rearranged array begins with a positive integer.
Return the modified array after rearranging the elements to satisfy the aforementioned conditions.

I did it on my own
*/
class Solution2149 {
    public int[] rearrangeArray(int[] nums) {
        int[]negative= new int[nums.length/2];
        int []positive= new int[nums.length/2];
        int index=0;
        int index_2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                negative[index++]= nums[i];
            }
            else{
                positive[index_2++]=nums[i];
            }
        }
        index=0;
        index_2=0;
        for(int i=0;i<nums.length;i+=2){
            nums[i+1]= negative[index++];
            nums[i]= positive[index_2++];

        }
        return nums;
    }
}
public class Array_Prob_Med_2149_Rearrange_Array_Elements_by_Sign {
    public static void main(String[] args) {
        int[]nums = {3,1,-2,-5,2,-4};
        Solution2149 sol= new Solution2149();
        int[]arr2= sol.rearrangeArray(nums);
        for(int i:arr2){
            System.out.print(i+" ");
        }
    }
}
  // below is the better solution
/*class Solution {
    public int[] rearrangeArray(int[] nums)
    {
        int[] ans = new int[nums.length];
        int i = 0;
        int even = 0;
        int odd = 1;
        while(i < nums.length)
        {
            if(nums[i] > 0)
            {
                ans[even]=nums[i];
                even+=2;
                i++;
            }
            else
            {
                ans[odd]=nums[i];
                odd+=2;
                i++;
            }
        }
        return ans;
    }
}*/
