package Arrays;/*You are given an integer array nums consisting of 2 * n integers.

You need to divide nums into n pairs such that:

Each element belongs to exactly one pair.
The elements present in a pair are equal.
Return true if nums can be divided into n pairs, otherwise return false.

I did it on my own*/

class Solution2206 {
    public boolean divideArray(int[] nums) {
        int []freq= new int[502];
        for(int i:nums){
            freq[i]+=1;
        }

        for(int i:nums){
            if(freq[i]%2!=0){
                return false;
            }
        }
        return true;
    }
}

public class Array_Prob_2206_Divide_Array_Into_Equal_Pairs {
    public static void main(String[] args) {
        int[]nums = {3,2,3,2,2,2};
        Solution2206 sol= new Solution2206();
        boolean is_it= sol.divideArray(nums);
        System.out.println(is_it);
    }
}
