package Arrays;/* I had to find the missing number, let's suppose array is [3,0,1] here n=3, so range is from 0 to 3, element missing is 2
*  I needed to return that, I did it on my own :) */

class Solution268 {
    public int missingNumber(int[] nums) {
        int n= nums.length;
        int[] freq= new int[10000];
        for (int num : nums) {
            freq[num] += 1;
        }

        for(int i=0;i<=n;i++){
            if(freq[i]==0){
                return i;
            }
        }

        return 0;
    }
}

public class Array_Prob_268_Missing_number {
    public static void main(String[] args) {
      int[] nums={3,0,2};
      Solution268 sol= new Solution268();
      int missing= sol.missingNumber(nums);
        System.out.println(missing);
    }
}
