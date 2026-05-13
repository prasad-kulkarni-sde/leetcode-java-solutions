package Sliding_Window_and_two_pointers;

import java.util.HashMap;
import java.util.Map;

class Solution3191 {
    public int minOperations(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length-2;i++){
            if(nums[i]==0 ){
                nums[i]=1;
                nums[i+1]= nums[i+1] ^1;
                nums[i+2]= nums[i+2] ^1;
                count++;
            }
        }
        if(nums[nums.length-1]==0 || nums[nums.length-2]==0){
            return -1;
        }
        return count;
    }
}

public class SL_TP_Med_3191_Minimum_Operations_to_Make_Binary_Array_Elements_Equal_to_One_I {
    public static void main(String[] args) {
        int[]nums = {0,1,1,1,0,0};
        System.out.println(new Solution3191().minOperations(nums));

    }
}


/* worst case - my own
*
*     public int minOperations(int[] nums) {
        Map<Integer,Integer> map= new HashMap<>();
        int count=0;
        for(int i=0; i< nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        for(int i=0;i<nums.length-2;i++){
            if(nums[i]==0 && map.containsKey(0)){
                nums[i]=1;
                nums[i+1]= nums[i+1] ^1;
                nums[i+2]= nums[i+2] ^1;
                map.put(0, map.get(0)-1);
                if(nums[i+1]==1){
                    map.put(0, map.get(0)-1);
                }
                else map.put(0, map.get(0)+1);
                if(nums[i+2]==1){
                    map.put(0, map.get(0)-1);
                }
                else map.put(0, map.get(0)+1);
                if(map.get(0)<1){
                    map.remove(0);
                }
                count++;
            }
        }
        if(map.containsKey(0)){
            return -1;
        }
        return count;

    }
}*/