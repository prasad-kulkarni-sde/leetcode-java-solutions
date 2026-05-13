package Arrays;

class Solution1827 {
    public int minOperations(int[] nums) {
        if(nums.length <= 1) {
            return 0;
        }
        int sum=0;
        for(int i=1; i<nums.length;i++){
            if(nums[i-1]>=nums[i]){
                sum+= (nums[i-1]-nums[i])+1;
                nums[i]+= (nums[i-1]-nums[i])+1;
            }
        }
        return sum;
    }
}

public class Array_Prob_1827_Minimum_Operations_to_Make_the_Array_Increasing {
    public static void main(String[] args) {
        int[] nums= {1,1,1};
        Solution1827 sol= new Solution1827();
        int sum= sol.minOperations(nums);
        System.out.println(sum);
    }
}
