package Arrays;/*
* You are given a 0-indexed integer array nums and an integer k. Your task is to perform the following operation exactly k times in order to maximize your score:

Select an element m from nums.
Remove the selected element m from the array.
Add a new element with a value of m + 1 to the array.
Increase your score by m.
Return the maximum score you can achieve after performing the operation exactly k times.
*
* Did it on my own, below is the best version*/

class Solution2656 {
    public int maximizeSum(int[] nums, int k) {
        int largest= 0;
        for(int i:nums){
            if(i>largest){
                largest=i;
            }
        }
        return k * largest + (k * (k - 1)) / 2;
    }
}

public class Array_Prob_2656_Maximum_Sum_With_Exactly_K_Elements {
    public static void main(String[] args) {
        int[]nums= {1,2,3,4,5};
        int k=3;
        Solution2656 sol= new Solution2656();
        int result= sol.maximizeSum(nums,k);
        System.out.println(result);

    }
}
