package Binary_Search;
class Solution33 {
    public int search(int[] nums, int target) {
        int low=0,n=nums.length,high=n-1;
        while(low<=high){
            int mid= (high+low)/2;
            if(nums[mid]==target)return mid;
            if(nums[low]<=nums[mid]){
                if(nums[low]<=target && target<=nums[mid])high=mid-1;
                else low=mid+1;
            }
            else {
                if(nums[mid]<=target && target<=nums[high])low=mid+1;
                else high=mid-1;

            }
        }
        return -1;

    }
}
public class BS_Med_33_Search_in_Rotated_Sorted_Array {
    public static void main(String[] args) {
        System.out.println(new Solution33().search(new int[]{4,5,6,7,0,1,2},0));

    }
}
