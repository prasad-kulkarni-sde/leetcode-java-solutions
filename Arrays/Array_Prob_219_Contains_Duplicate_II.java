package Arrays;

import java.util.HashMap;
import java.util.Map;

class Solution219 {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],i);
            }
            else if(map.containsKey(nums[i])&& Math.abs(map.get(nums[i])-i)>k ){
                map.put(nums[i],i);
            }
            else{
                return true;
            }
        }
        return false;

    }
}
public class Array_Prob_219_Contains_Duplicate_II {
    public static void main(String[] args) {
        int[]nums = {1,2,3,1};
        int k = 3;
        System.out.println(new Solution219().containsNearbyDuplicate(nums,k));

    }
}
