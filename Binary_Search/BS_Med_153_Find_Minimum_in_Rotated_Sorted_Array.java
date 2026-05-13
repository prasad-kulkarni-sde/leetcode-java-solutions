package Binary_Search;
class Solution153 {
    public int findMin(int[] nums) {
        int low=0,n=nums.length,high=n-1,min=5000;
        while(low<=high){
            int mid=(low+high)/2;
            min=Math.min(min,nums[mid]);
            if(nums[high]>min && nums[low]>min){
                if(high-1>=0)high--;
                if(low-1>=0)low--;
                continue;
            }
            if(nums[low]<nums[high]){
                high=mid-1;
            }
            else {
                low=mid+1;
            }
        }
        return min;

    }
}
public class BS_Med_153_Find_Minimum_in_Rotated_Sorted_Array {
    public static void main(String[] args) {
        System.out.println(new Solution153().findMin(new int[]{3,4,5,1,2}));

    }
}
