package Bit_Manipulation;

import java.util.ArrayList;
import java.util.List;
/*Given an integer array nums of unique elements, return all possible subsets (the power set).

The solution set must not contain duplicate subsets. Return the solution in any order.

Did seeing striver's video on this */

class Solution78 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> new_list= new ArrayList<>();
        int subsets= 1<<nums.length;
        for (int i = 0; i < subsets; i++) {
            List<Integer>list= new ArrayList<>();
            for (int j=0;j<nums.length;j++) {
                if ((i & (1<<j))!=0){
                    list.add(nums[j]);
                }
            }
            new_list.add(list);

        }
        return new_list;

    }
}
public class Bit_Manip_Med_78_subsets {
    public static void main(String[] args) {
        int []nums = {1,2,3};
        Solution78 sol= new Solution78();
        System.out.println(sol.subsets(nums));

    }
}
