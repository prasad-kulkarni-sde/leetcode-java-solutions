package Arrays;

import java.util.*;

class Solution442 {
    public List<Integer> findDuplicates(int[] nums) {
        Set<Integer> set= new HashSet<>();
        List<Integer>list= new ArrayList<>();
        for(int i:nums){
            if(set.contains(i)) list.add(i);
            else set.add(i);
        }
        return list;
    }
}

public class Arrays_Prob_Med_442_Find_All_Duplicates_in_an_Array {
    public static void main(String[] args) {
        int[]nums = {4,3,2,7,8,2,3,1};
        System.out.println(new Solution442().findDuplicates(nums));

    }
}
