package Binary_Search;
class Solution704 {
    public int search(int[] nums, int low,int high,int target) {
          //recursive approach
            if (low>high)return -1;
            int mid= low+((high-low)/2);
            if(nums[mid]==target)return mid;
            else if(target<nums[mid]) return search(nums,low,mid-1,target);
            else return search(nums,mid+1,high,target);


    }
}
public class BS_704_Binary_Search {
    public static void main(String[] args) {
        System.out.println(new Solution704().search(new int[]{1,2,6,7,8},0,4,6));

    }
}

/**class Solution704 {
 public int search(int[] nums, int target) {
 int n= nums.length,low=0,high=n-1;  //iterative approach
 while(low<=high){
 int mid= (high+low)/2;
 if(nums[mid]==target)return mid;
 else if(target<nums[mid]){
 high=mid-1;
 }
 else low=mid+1;
 }
 return -1;



 }*/