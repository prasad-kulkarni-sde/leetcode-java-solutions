package Binary_Search;
class Solution162 {
    public int findPeakElement(int[] nums) {
        int low=1,n=nums.length,high=n-1;
        if(n==1)return 0;
        if(n==2){
            if(nums[0]<=nums[1])return 1;
            else return 0;
        }
        if(nums[0]>nums[1])return 0;
        else if(nums[high]>nums[high-1])return high;

        while(true){
            int mid= (low+high)/2;
            if( nums[mid]>nums[mid-1] && nums[mid]>nums[mid+1])return mid;

            if( nums[mid]>nums[mid-1])low=mid+1;
            else high=mid-1;
        }


    }
}
public class BS_Med_162_Find_Peak_Element {
    public static void main(String[] args) {
        System.out.println(new Solution162().findPeakElement(new int[]{1,2,1,3,5,6,4}));

    }
}
