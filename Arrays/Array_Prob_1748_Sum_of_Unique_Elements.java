package Arrays;/*You are given an integer array nums. The unique elements of an array are the elements that appear exactly once in the array.

Return the sum of all the unique elements of nums. I did it on my own*/

class Solution1748 {
    public int sumOfUnique(int[] nums) {
        int[] freq= new int[101];
        int sum=0;
        for(int i: nums){
            freq[i]+=1;
        }
        for(int i:nums){
            if(freq[i]==1){
                sum+=i;
            }
        }
        return sum;
    }
}

public class Array_Prob_1748_Sum_of_Unique_Elements {
    public static void main(String[] args) {
        Solution1748 sol= new Solution1748();
        int []nums = {1,2,3,2};
        int sum= sol.sumOfUnique(nums);
        System.out.println(sum);
    }
}
