package Arrays;/*You are given an integer array nums.

You replace each element in nums with the sum of its digits.

Return the minimum element in nums after all replacements. I did it on my own and it was the best*/

class Solution3300 {
    public int minElement(int[] nums) {
        int smallest= Integer.MAX_VALUE;
        for(int i=0; i<nums.length;i++){
            int o=0;
            while(nums[i]>0){
                int p= nums[i]%10;
                o+= p;
                nums[i]/=10;
            }
            if (o<smallest){
                smallest=o;
            }
        }
        return smallest;
    }
}

public class Array_Prob_3300_Minimum_Element_After_Replacement_With_Digit_Sum {
    public static void main(String[] args) {
        int[] nums = {999,19,199};
        Solution3300 sol= new Solution3300();
        int smallest= sol.minElement(nums);
        System.out.println(smallest);

    }
}
