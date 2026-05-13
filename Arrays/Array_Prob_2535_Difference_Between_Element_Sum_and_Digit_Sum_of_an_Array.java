package Arrays;

class Solution2535 {
    public int differenceOfSum(int[] nums) {
        int sum=0;
        int p=0;
        int n=0;

        for(int i=0;i<nums.length;i++){
            sum+=nums[i];

            while(nums[i]>0){
                p= nums[i]%10;
                n+=p;
                nums[i]/=10;

            }
        }

        return Math.abs(n-sum);

    }
}
public class Array_Prob_2535_Difference_Between_Element_Sum_and_Digit_Sum_of_an_Array {
    public static void main(String[] args) {
      int[]nums = {1,15,6,3};
      Solution2535 sol= new Solution2535();
      int difference= sol.differenceOfSum(nums);
        System.out.println(difference);
    }
}
