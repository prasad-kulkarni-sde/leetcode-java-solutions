package Bit_Manipulation;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

class Solution90 {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> new_list= new ArrayList<>();
        int subsets= 1<<nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < subsets; i++) {
            List<Integer>list= new ArrayList<>();
            for (int j=0;j<nums.length;j++) {
                if ((i & (1<<j))!=0){
                    list.add(nums[j]);
                }
            }
            if (!new_list.contains(list)){
                new_list.add(list);
            }
        }
        return new_list;

    }
}

public class Bit_Manip_Med_90_Subsets_II {
    public static void main(String[] args) {
        int []nums = {1,2,2};
        Solution90 sol= new Solution90();
        System.out.println(sol.subsetsWithDup(nums));

    }
}

/* efficient version will be

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Set<List<Integer>> new_list= new HashSet<>();
        int subsets= 1<<nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < subsets; i++) {
            List<Integer>list= new ArrayList<>();
            for (int j=0;j<nums.length;j++) {
                if ((i & (1<<j))!=0){
                    list.add(nums[j]);
                }
            }
            new_list.add(list);
        }
        return new ArrayList<>(new_list);

    }
}*/