package Stack;
class Solution42 {
    public int trap(int[] nums) {
        int n=nums.length;
        int l=0,r=n-1;
        int sum=0,lmax=0,rmax=0;

        while(l<r){
            if(nums[l]<=nums[r]){
                if(nums[l]>lmax)lmax=nums[l];
                else sum+= lmax-nums[l];

                l++;
            }
            else{
                if(nums[r]>rmax)rmax=nums[r];
                else sum+=rmax-nums[r];
                r--;

            }

        }
        return sum;

    }
}
public class Stack_Hard_42_Trapping_Rain_Water {
    public static void main(String[] args) {
        System.out.println(new Solution42().trap(new int[]{4,2,3}));

    }
}
