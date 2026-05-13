package Bit_Manipulation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*Given an integer array nums, in which exactly two elements appear only once and all the other elements appear exactly twice. Find the two elements that appear only once. You can return the answer in any order.

You must write an algorithm that runs in linear runtime complexity and uses only constant extra space.

Did it on my own but should've been able to use bit manipulation */

//}
class Solution260 {
    public int[] singleNumber(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] arr = new int[2];
        for (int i : nums) {
            if (map.containsKey(i)) {
                map.put(i, map.get(i) + 1);
            } else {
                map.put(i, 1);
            }
        }
        int index = 0;
        for (var i : map.entrySet()) {
            if (i.getValue() == 1) {
                arr[index++] = i.getKey();
            }

        }
        return arr;
    }
}
public class Bit_Manip_Med_260_Single_Number_III {
    public static void main(String[] args) {
        int[] nums = {1,2,1,3,2,5};
        Solution260 sol= new Solution260();
        int []arr= sol.singleNumber(nums);
        for(int i:arr){
            System.out.print(i+" ");
        }

    }
}

/* better approach is as follows:
class Solution {
    public int[] singleNumber(int[] nums) {
            int right_most= 0;
            for(int i:nums){
                right_most^=i;
            }
            right_most=(( right_most) & (right_most-1)) ^ right_most;
            int b1=0,b2=0;
            for(int i:nums){
                if((i & right_most)!=0){
                    b1^=i;
                }
                else{
                    b2^=i;
                }
            }
        return new int[]{b1,b2};

 */
 /* Approach 1
 *
 * //class Solution260 {
//    public int[] singleNumber(int[] nums) {
//        if(nums.length==2){
//            return nums;
//        }
//        Arrays.sort(nums);
//        int index=0;
//
//        int[]arr=new int[2];
//        if(nums[1]!=nums[0]){
//            arr[index++]=nums[0];
//        }
//        for(int i=1;i<nums.length-1;i++){
//            if(index<=1){
//
//                if(nums[i]!=nums[i-1] && nums[i]!=nums[i+1]){
//                    arr[index++]=nums[i];
//                }
//                if(nums[i]!=nums[i+1]&& (i+1)==nums.length-1){
//                    arr[index++]=nums[i+1];
//                }
//            }
//        }
//        return arr;
//    }*/
