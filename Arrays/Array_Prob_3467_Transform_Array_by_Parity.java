package Arrays;

class Solution3467 {
    public int[] transformArray(int[] nums) {
        int m=0;
        int n=nums.length-1;
        int[] nums2= new int[nums.length];
        for (int num : nums)
            if (num % 2 == 0) {
                nums2[m++] = 0;
            } else {
                nums2[n--] = 1;
            }
        return nums2;
    }
}
public class Array_Prob_3467_Transform_Array_by_Parity {
    public static void main(String[] args) {
        int[]nums={1,5,9,6,2,0};
        Solution3467 sol= new Solution3467();
        int[]arr2= sol.transformArray(nums);
        for(int i:arr2){
            System.out.print(i+" ");
        }

    }
}
