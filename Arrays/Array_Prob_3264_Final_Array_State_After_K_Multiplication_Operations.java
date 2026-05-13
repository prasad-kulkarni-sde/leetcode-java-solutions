package Arrays;/*You are given an integer array nums, an integer k, and an integer multiplier.

You need to perform k operations on nums. In each operation:

Find the minimum value x in nums. If there are multiple occurrences of the minimum value, select the one that appears first.
Replace the selected minimum value x with x * multiplier.
Return an integer array denoting the final state of nums after performing all k operations.


I did it on my own, that too in O(n*k) tc with runtime as 1 m/s : )*/

class Solution3264 {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        Integer smallest= Integer.MAX_VALUE;
        int iteration=0;
        while(k>0){
            for(int i=0;i< nums.length;i++){
                if(nums[i]<smallest){
                    smallest= nums[i];
                    iteration=i;
                    System.out.println("the smallest element at iteration "+i+" is "+smallest);
                }
            }
            System.out.print("working on iteration "+iteration+"---");
            nums[iteration]*=multiplier;
            smallest= Integer.MAX_VALUE;
            System.out.print("-updated array after multiplying "+ nums[iteration]+ " with multiplier :--");
            for (int i :nums){
                System.out.print(i+" ");
            }
            System.out.print("----current value of k is "+k);
            System.out.println();
            k--;
        }

        return nums;}
}

public class Array_Prob_3264_Final_Array_State_After_K_Multiplication_Operations {
    public static void main(String[] args) {
       int[]nums = {5,3,1,1};

       int k = 4, multiplier = 3;
       Solution3264 sol= new Solution3264();
       int[]arr= sol.getFinalState(nums,k,multiplier);
       for(int i: arr){
           System.out.print(i+" ");
       }

    }
}
