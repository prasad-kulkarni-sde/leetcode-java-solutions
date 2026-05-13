package Binary_Search;
class Solution1482 {
    public long is_it(int[]arr,int k,int mid){
        long count=0,max=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=mid)count++;
            else if(arr[i]>mid){
                max+=count/k;
                count=0;
            }
            if(i==arr.length-1)max+=count/k;
        }
        return max;
    }
    public int minDays(int[] nums, int m, int k) {
        int low=Integer.MAX_VALUE,high=0,ans=-1;
        if(m*k>nums.length)return -1;
        for(int i:nums){
            low=Math.min(i,low);
            high=Math.max(i,high);
        }
        while(low<=high){
            int mid=(low+high)/2;
            long target= is_it(nums,k,mid);
            if(target>=m){
                high=mid-1;
                ans=mid;
            }
            else low=mid+1;

        }
        return ans;
    }
}
public class BS_Med_1482_Minimum_Number_of_Days_to_Make_m_Bouquets {
    public static void main(String[] args) {
        System.out.println(new Solution1482().minDays(new int[]{1,10,3,10,2},3,1));

    }
}
