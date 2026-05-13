package HashSet;

import java.util.HashSet;
import java.util.Set;

class Solution2441 {
    public int findMaxK(int[] nums) {
        Set<Integer> set= new HashSet<>();
        for(int i:nums) set.add(i);

        int largest=-1;
        for(int i= nums.length-1;i>=0;i--){
            if(nums[i]>0 && set.contains(-nums[i]) && nums[i]>largest) largest= nums[i];
        }
        return largest;

    }
}
public class HashSet_2441_Largest_Positive_Integer_That_Exists_With_Its_Negative {
    public static void main(String[] args) {
        int[]nums = {-1,10,6,7,-7,1};
        System.out.println(new Solution2441().findMaxK(nums));

    }
}
