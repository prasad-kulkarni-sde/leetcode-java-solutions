package Recursion;

import java.util.*;

class Solution40 {
    public void solve(List<List<Integer>> list, List<Integer> curr, int target, int index,int[] nums){

        if(target == 0){
            list.add(new ArrayList<>(curr));
            return;
        }

        for(int i = index; i < nums.length; i++){
            if(i > index && nums[i] == nums[i-1]) continue;
            if(nums[i] > target) break;
            curr.add(nums[i]);
            solve(list, curr, target - nums[i], i+1, nums);
            curr.removeLast();
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> list = new ArrayList<>();
        solve(list, new ArrayList<>(), target, 0, candidates);
        return list;
    }
}
public class Recursion_Med_40_Combination_Sum_II{
    public static void main(String[] args) {
        List<List<Integer>>list= new Solution40().combinationSum2(new int[]{10,1,2,7,6,1,5},8);
        for (List<Integer> i :list) {
            for(int j : i) System.out.print(j+" ");
            System.out.println();
        }

    }
}