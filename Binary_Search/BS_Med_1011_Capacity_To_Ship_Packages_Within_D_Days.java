package Binary_Search;
class Solution1011 {
    public boolean is_it(int[]arr,int days, int mid){
        long sum=0;
        int count=0;

        for(int i:arr){
            sum+=i;
            if(sum>mid){
                sum=i;
                count++;
            }
            else if(sum==mid){
                count++;
                sum=0;
            }
        }
        if (sum>0)count++;
        System.out.println("mid is "+mid+" and count is "+count+" at  and sum is "+ sum);
        return count<=days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low=1,high=0;
        for(int i:weights){
            low=Math.max(low,i);
            high+=i;
        }
        int ans=0;

        while(low<=high){
            int mid=(low+high)/2;
            if(is_it(weights,days,mid)){
                ans=mid;
                high=mid-1;
            }
            else low=mid+1;
        }
        return ans;

    }
}
public class BS_Med_1011_Capacity_To_Ship_Packages_Within_D_Days {
    public static void main(String[] args) {
        System.out.println(new Solution1011().shipWithinDays(new int[]{3,3,3,3,3,3},2));

    }
}
