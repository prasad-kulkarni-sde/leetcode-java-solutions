/*
* You are given an integer array nums.

Return the smallest index i such that the sum of the digits of nums[i] is equal to i.

If no such index exists, return -1.
*
*   OMO ---- Marks 100th Problem :) :) :) */
package Math;
class Solution3550 {
    public int sum(int q){
        int o=0;
        while(q>0){
            o+= q%10;
            q/=10;
        }
        return o;
    }
    public int smallestIndex(int[] nums) {
        int o=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==i && i<=9){
                return i;
            }
            else{
                int p= nums[i];
                o= sum(p);
                if(o==i){
                    return i;
                }
            }
        }
        return -1;
    }
}
public class Math_3550_Smallest_Index_With_Digit_Sum_Equal_to_Index {
    public static void main(String[] args) {
       int[]nums = {1,3,2};
       Solution3550 sol= new Solution3550();
        System.out.println(sol.smallestIndex(nums));
    }
}
