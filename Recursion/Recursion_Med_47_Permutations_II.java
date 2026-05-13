package Recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution47 {
    public void solve(int[]nums, Set<List<Integer>> list, List<Integer> list1, Set<Integer> set){

        if(list1.size()==nums.length){
            list.add(new ArrayList<>(list1));
            return;
        }
        for (int i=0;i< nums.length;i++) {
            //if(i>0 && nums[i]==nums[i-1])break;
            if (!set.contains(i)) {
                set.add(i);
                list1.add(nums[i]);
                solve(nums, list, list1, set);
                list1.removeLast();
                set.remove(i);
            }
        }


    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        Set<List<Integer>> list= new HashSet<>();
        List<Integer>list1= new ArrayList<>();
        Set<Integer>set= new HashSet<>();
        solve(nums,list,list1,set);

        return new ArrayList<>(list);

    }
}
public class Recursion_Med_47_Permutations_II {
    public static void main(String[] args) {
        List<List<Integer>>list= new Solution47().permuteUnique(new int[]{1,2,3});
        for (List<Integer> i :list) {
            for(int j : i) System.out.print(j+" ");
            System.out.println();
        }

    }
}
