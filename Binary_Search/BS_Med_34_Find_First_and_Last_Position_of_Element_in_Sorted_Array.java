package Binary_Search;
class Solution34 {
    public int[] searchRange(int[] nums, int target) {
        int low=0,n=nums.length,high=n-1;
        int[]foundIt=new int[2];
        foundIt[0]=-1;
        foundIt[1]=-1;
        while(low<=high){
            int mid=low+((high-low)/2);
            if(nums[mid]==target){
                foundIt[0]=mid;
                high=mid-1;
            }
            else if(nums[mid]<target)  low=mid+1;
            else high=mid-1;
        }

        low=0;
        high=n-1;

        while(low<=high){
            int mid=low+((high-low)/2);
            if(nums[mid]==target){
                foundIt[1]=mid;
                low=mid+1;
            }
            else if(nums[mid]<target)  low=mid+1;
            else high=mid-1;
        }
        return foundIt;


    }
}
public class BS_Med_34_Find_First_and_Last_Position_of_Element_in_Sorted_Array {
    public static void main(String[] args) {
        int[]arr= new Solution34().searchRange(new int[]{5,7,7,8,8,10},8);
        for(int i:arr) System.out.print(i+" ");

    }
}
