package HashSet;

import java.util.*;

class Solution3731 {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        List<Integer>list= new ArrayList<>();
        Set<Integer> set= new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for(int i=nums[0];i<nums[nums.length-1];i++){
            if(!set.contains(i)) list.add(i);
        }
        return list;

    }
}
public class HashSet_3731_Find_Missing_Elements {
    public static void main(String[] args) {
        int[] nums = {1,4,2,5};
        System.out.println(new Solution3731().findMissingElements(nums));

    }
}
