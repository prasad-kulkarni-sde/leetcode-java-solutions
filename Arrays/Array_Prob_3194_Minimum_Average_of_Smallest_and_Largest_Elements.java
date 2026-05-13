package Arrays;

import java.util.Arrays;

class Solution3194 {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        int m=0;
        double smallest= Double.MAX_VALUE;
        int n= nums.length-1;
        while(m<n){
            if(( (nums[m] + nums[n]) /2.0)<smallest){
                smallest= ( (nums[m] + nums[n]) /2.0);
            }
            m++;
            n--;
        }
        return smallest;
    }
}
public class Array_Prob_3194_Minimum_Average_of_Smallest_and_Largest_Elements {
    public static void main(String[] args) {
        int[] nums= {7,8,3,4,15,13,4,1};
        Solution3194 sol= new Solution3194();
        double smallest= sol.minimumAverage(nums);
        System.out.println(smallest);


    }
}
