package Arrays;/* The question was Given an array of integers nums, return the number of good pairs.

A pair (i, j) is called good if nums[i] == nums[j] and i < j.

I did it on my own :)*/

class Solution1512 {
    public int numIdenticalPairs(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=0; j<nums.length;j++){
                if(i<j && nums[i]==nums[j]){
                    count++;
                }
            }
        }
        return count;
    }
}
public class Array_Prob_1512_Number_of_Good_pairs {
    public static void main(String[] args) {
        int[]nums= new int[]{5,5,2,2,1,0};
        Solution1512 sol= new Solution1512();
        int result= sol.numIdenticalPairs(nums);
        System.out.println(result);
    }
}
