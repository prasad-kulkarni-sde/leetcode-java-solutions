package Arrays;/*The product difference between two pairs (a, b) and (c, d) is defined as (a * b) - (c * d).

For example, the product difference between (5, 6) and (2, 7) is (5 * 6) - (2 * 7) = 16.
Given an integer array nums, choose four distinct indices w, x, y, and z such that the product difference between pairs (nums[w], nums[x]) and (nums[y], nums[z]) is maximized.

Return the maximum such product difference. I did it on my own cheesy peasy*/

class Solution1913 {
    public int maxProductDifference(int[] nums) {
        int greater=0;
        int second_great=0;
        int smaller= 10001;
        int second_small=smaller;
        for(int i: nums){
            if(i>greater){
                second_great=greater;
                greater= i;
            }
            else if(i>second_great){
                second_great= i;
            }
            if(i<smaller){
                second_small= smaller;
                smaller=i;
            }
            else if(i<second_small){
                second_small=i;
            }

        }
        return (greater*second_great) - (smaller*second_small);
    }
}
public class Array_Prob_1913_Maximum_Product_Difference_Between_Two_Pairs {
    public static void main(String[] args) {
        int[]nums = {5,6,2,7,4};
        Solution1913 sol= new Solution1913();
        int sum= sol.maxProductDifference(nums);
        System.out.println(sum);

    }
}
