package Binary_Search;
class Solution154 {
    public int findMin(int[] nums) {
        int low=0,n=nums.length,high=n-1,min=5000;
        while(low<=high){
            int mid=(low+high)/2;
            min=Math.min(min,nums[mid]);
            if(nums[low]>=min && nums[high]>=min){
                low++;
                if(high-1>=0)high--;
                continue;
            }
            if(nums[low]< nums[high])high=mid-1;
            else low=mid+1;

        }
        return min;

    }
}
public class BS_Hard_154_Find_Minimum_in_Rotated_Sorted_Array_II {
    public static void main(String[] args) {
        System.out.println(new Solution154().findMin(new int[]{1,3,5,8,0}));

    }
}
