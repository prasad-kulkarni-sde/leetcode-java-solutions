package Binary_Search;
class Solution540 {
    public int singleNonDuplicate(int[] nums) {

        int low=1,n=nums.length-1,high=n-1,min=0;
        if(n+1==1)return nums[0];
        if(nums[0]!=nums[1])return nums[0];
        if(nums[n-1]!=nums[n])return nums[n];

        while(low<=high){
            int mid=(low+high)/2;

            if( nums[mid+1]!=nums[mid] && nums[mid-1]!=nums[mid]) return nums[mid];

            if((mid % 2==1 && nums[mid]==nums[mid-1]) || (mid%2==0 && nums[mid]==nums[mid+1]) ){
                low=mid+1;
            }
            else high=mid-1;


        }

        return -1;

    }
}
public class BS_Med_540_Single_Element_in_a_Sorted_Array {
    public static void main(String[] args) {
        System.out.println(new Solution540().singleNonDuplicate(new int[]{1,1,2,3,3,4,4,8,8}));

    }
}
