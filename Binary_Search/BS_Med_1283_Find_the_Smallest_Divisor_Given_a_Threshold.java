package Binary_Search;
class Solution1283 {
    public boolean is_it(int[]nums,int threshold,int mid){
        long count=0;
        for(int i:nums){
            count+= (long) Math.ceil((double)i / (double)mid);
        }
        System.out.println("for mid as "+mid+" count is "+count);
        return count<=threshold;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low=1,high=0,ans=0;
        for(int i:nums)high=Math.max(i,high);

        while(low<=high){
            int mid=(low+high)/2;
            if(is_it(nums,threshold,mid)){
                high=mid-1;
                ans=mid;
            }
            else low=mid+1;
        }
        return ans;

    }
}
public class BS_Med_1283_Find_the_Smallest_Divisor_Given_a_Threshold {
    public static void main(String[] args) {
        System.out.println(new Solution1283().smallestDivisor(new int[]{1,2,5,9},6));

    }
}
