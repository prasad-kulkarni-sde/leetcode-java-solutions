package Binary_Search;
class Solution410 {
    public boolean is_it(int[] nums, int k,int mid){
        int count=0;int sum=0;
        for(int i:nums){
            sum+=i;
            if(sum==mid){
                count++;
                sum=0;
            }
            else if(sum>mid){
                count++;
                sum=i;
            }
        }
        if(sum!=0)count++;

        return count<=k;
    }
    public int splitArray(int[] nums, int k) {
        int low=0,high=0,ans=0;
        for(int i:nums){
            low=Math.max(i,low);
            high+=i;
        }
        while(low<=high){
            int mid=(low+high)/2;
            if(is_it(nums,k,mid)){
                high=mid-1;
                ans=mid;
            }
            else low=mid+1;

        }
        return ans;

    }
}
public class BS_Hard_410_Split_Array_Largest_Sum {
    public static void main(String[] args) {
        System.out.println(new Solution410().splitArray(new int[]{7,2,5,10,8},2));

    }
}
