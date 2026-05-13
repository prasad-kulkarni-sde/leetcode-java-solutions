package Binary_Search;
class Solution81 {
    public boolean search(int[] nums, int target) {
        int low=0,n=nums.length,high=n-1;
        while(low<=high){
            int mid= (low+high)/2;
            if(nums[mid]==target)return true;
            if(nums[low]==nums[mid]&&nums[high]==nums[mid]){
                low++;
                high--;
                continue;
            }
            if(nums[low]<=nums[mid]){
                if(nums[low]<=target && target<=nums[mid])high=mid-1;
                else low=mid+1;
            }
            else {
                if(nums[mid]<=target && target<=nums[high])low=mid+1;
                else high=mid-1;

            }
        }
        return false;
    }
}
public class BS_Med_81_Search_in_Rotated_Sorted_Array_II {
    public static void main(String[] args) {
        System.out.println(new Solution81().search(new int[]{2,5,6,0,0,1,2},0));

    }
}
