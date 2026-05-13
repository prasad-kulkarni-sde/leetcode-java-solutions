package Recursion;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

class Solution90 {
    public void solve(List<List<Integer>> list, List<Integer>list1, int index, int[]nums){
        if(index>=nums.length){

            return;
        }

        for(int i=index;i<nums.length;i++){
            if(i>index && nums[i]==nums[i-1])continue;
            list1.add(nums[i]);
            list.add(new ArrayList<>(list1));
            solve(list,list1,i+1,nums);
            list1.remove(list1.size()-1);
        }

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> list= new ArrayList<>();
        list.add(new ArrayList<>());
        List<Integer>list1= new ArrayList<>();
        Arrays.sort(nums);

        solve(list,list1,0,nums);

        return list;


    }
}
public class Recursion_Med_90_Subsets_II {
    public static void main(String[] args) {
        List<List<Integer>>list= new Solution90().subsetsWithDup(new int[]{1,2,3});
        for (List<Integer> i :list) {
            for(int j : i) System.out.print(j+" ");
            System.out.println();
        }

    }
}
