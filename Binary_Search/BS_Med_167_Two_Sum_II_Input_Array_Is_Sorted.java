package Binary_Search;
class Solution167 {
    public int[] twoSum(int[] nums, int target) {
        int low=0,n=nums.length,high=n-1;
        if(n==2)return new int[]{low+1,high+1};
        while (low < high) {
            int sum = nums[low] + nums[high];
            if (sum == target) return new int[]{low+1, high+1};
            if (sum < target) low++;
            else high--;
        }
        return new int[]{low,high};
    }
}
public class BS_Med_167_Two_Sum_II_Input_Array_Is_Sorted {
    public static void main(String[] args) {
        int[]arr=new Solution167().twoSum(new int[]{2,7,11,15},9);
        for (int i:arr) System.out.print(i+" ");

    }
}
