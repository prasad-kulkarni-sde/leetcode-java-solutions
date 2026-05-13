package Bit_Manipulation;
/*The XOR total of an array is defined as the bitwise XOR of all its elements, or 0 if the array is empty.

For example, the XOR total of the array [2,5,6] is 2 XOR 5 XOR 6 = 1.
Given an array nums, return the sum of all XOR totals for every subset of nums.

Note: Subsets with the same elements should be counted multiple times.

An array a is a subset of an array b if a can be obtained from b by deleting some (possibly zero) elements of b.

I did it on my own though some corrections was made by chatGPT*/
class Solution1863 {
    public int subsetXORSum(int[] nums) {
        int sum=0;
        int subset= 1<<nums.length;

        for(int i=0;i<subset;i++){
            int total=0;
            for(int j=0;j<nums.length;j++){
                if((i & (1<<j))!=0){
                    total^= nums[j];
                }
            }
            sum+=total;
        }
        return sum;
    }
}
public class Bit_Manip_1863_Sum_of_All_Subset_XOR_Totals {
    public static void main(String[] args) {
        int [] nums = {1,3};
        Solution1863 sol = new Solution1863();
        System.out.println(sol.subsetXORSum(nums));

    }
}

