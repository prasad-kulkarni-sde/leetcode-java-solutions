package Recursion;

import java.util.ArrayList;
import java.util.List;

class Solution39 {
    public void solve(List<List<Integer>> list, int index, int target, List<Integer>list1, int[]nums){
        if(index== nums.length){
            if(target==0)list.add(new ArrayList<>(list1));
            return;
        }

        if(nums[index]<=target){
            list1.add(nums[index]);
            solve(list,index,target-nums[index],list1,nums);
            list1.remove(list1.size() - 1);

        }

        solve(list,index+1,target,list1,nums);

    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans= new ArrayList<>();
        List<Integer> list= new ArrayList<>();
        solve(ans,0,target,list,nums);
        return ans;

    }
}
public class Recursion_Med_39_Combination_Sum {
    public static void main(String[] args) {
        List<List<Integer>>list= new Solution39().combinationSum(new int[]{2,3,6,7},7);
        for (List<Integer> i :list) {
            for(int j : i) System.out.print(j+" ");
            System.out.println();
        }

    }
}
