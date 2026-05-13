package Arrays;/*Given the array of integers nums, you will choose two different indices i and j of that array. Return the maximum value of (nums[i]-1)*(nums[j]-1).
 Solved it by seeing description*/

class Solution1464 {
    public int maxProduct(int[] nums) {
        int max=0;
        int second_max=0;
        for(int i=0; i<nums.length;i++){
            if(nums[i]>max){
                second_max=max;
                max=nums[i];
            }
            else if(second_max<=max && nums[i]> second_max){
                second_max=nums[i];
            }
        }
        return ((max-1) * (second_max-1));

    }
}

public class Array_Prob_1464_Maximum_Product_of_Two_Elements_in_an_Array {
    public static void main(String[] args) {
        int [] nums = {3,4,5,2};
        Solution1464 sol= new Solution1464();
        int answer= sol.maxProduct(nums);
        System.out.println(answer);
    }
}
