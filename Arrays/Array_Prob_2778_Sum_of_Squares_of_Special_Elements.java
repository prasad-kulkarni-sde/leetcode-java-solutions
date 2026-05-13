package Arrays;/*You are given a 1-indexed integer array nums of length n.

An element nums[i] of nums is called special if i divides n, i.e. n % i == 0.

Return the sum of the squares of all special elements of nums.

I did it on my own + using discussions*/

class Solution2778 {
    public int sumOfSquares(int[] nums) {
        int sum=0;
        int n= nums.length;
        for(int i=0; i<n;i++){
            if(n % (i+1)==0){
                sum+= nums[i]*nums[i];
            }
        }
        return sum;

    }
}

public class Array_Prob_2778_Sum_of_Squares_of_Special_Elements {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        Solution2778 sol= new Solution2778();
        int sum= sol.sumOfSquares(nums);
        System.out.println(sum);
    }
}
