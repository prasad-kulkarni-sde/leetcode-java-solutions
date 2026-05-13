package Binary_Search;
class Solution3824 {
    public boolean is_it(int[]nums,long mid){
        long count=0;
        for(int i:nums){
            count+= (long) Math.ceil((long)i /  (double)mid);
        }
        return count<=((long)mid*(long)mid);
    }
    public int minimumK(int[] nums){
        long low=1;
        long high=0; long ans=0;
        for(int i:nums){
            high+=i;
        }
        while(low<=high){
            long mid= (low+high)/2;
            if(is_it(nums,mid)){
                high=mid-1;
                ans=mid;
            }
            else low=mid+1;
        }
        return (int)ans;


    }
}
public class BS_Med_3824_Minimum_K_to_Reduce_Array_Within_Limit {
    public static void main(String[] args) {
        System.out.println(new Solution3824().minimumK(new int[]{3,7,5}));

    }
}
