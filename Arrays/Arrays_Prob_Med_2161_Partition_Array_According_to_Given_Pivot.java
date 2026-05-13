package Arrays;/* I solved my first ever medium leetcode problem, it was to arrange all the elements less than pivot to left and higher than pivot to right*/

class Solution2161{
    public int[] pivotArray(int[] nums, int pivot) {
        int m=0;
        int n= nums.length-1;
        int[] ans= new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot){
                ans[m++]=nums[i];
            }
        }
        for(int i=0;i<nums.length;i++){
            if (nums[i]==pivot){
                ans[m++]=pivot;
            }
        }
        for(int i=0;i<nums.length;i++) {
            if (nums[i] > pivot) {
                ans[m++] = nums[i];
            }
        }

        return ans;
    }
}
public class Arrays_Prob_Med_2161_Partition_Array_According_to_Given_Pivot {

    public static void main(String[] args) {
        int[]nums={1,5,9,3,2,4,5,6};
        Solution2161 sol= new Solution2161();
        int []arr2= sol.pivotArray(nums,5);
        for(int i: arr2){
            System.out.print(i+" ");
        }

    }
}
