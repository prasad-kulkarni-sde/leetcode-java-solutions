package Recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution46 {
    public void solve(int[]nums, List<List<Integer>> list, List<Integer> list1, Set<Integer> set){

        if(list1.size()==nums.length){
            list.add(new ArrayList<>(list1));
            return;
        }
        for (int num : nums) {
            if (!set.contains(num)) {
                set.add(num);
                list1.add(num);
                solve(nums, list, list1, set);
                list1.removeLast();
                set.remove(num);
            }
        }


    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list= new ArrayList<>();
        List<Integer>list1= new ArrayList<>();
        Set<Integer>set= new HashSet<>();
        solve(nums,list,list1,set);
        return list;
    }
}
public class Recursion_Med_46_Permutations {
    public static void main(String[] args) {
        List<List<Integer>>list= new Solution46().permute(new int[]{1,2,3});
        for (List<Integer> i :list) {
            for(int j : i) System.out.print(j+" ");
            System.out.println();
        }

    }
}

//**class Solution {
//    public void solve(int[]nums,List<List<Integer>> list, int index){
//
//       if(index==nums.length){
//            List<Integer> list1= new ArrayList<>();
//            for(int i:nums)list1.add(i);
//            list.add(new ArrayList<>(list1));
//            return;
//        }
//        for(int i=index;i<nums.length;i++){
//            swap(i,index,nums);
//            solve(nums,list,index+1);
//            swap(i,index,nums);
//        }
//
//    }
//    public void swap(int i,int j,int[]arr){
//        int t=arr[i];
//        arr[i]=arr[j];
//        arr[j]=t;
//    }
//    public List<List<Integer>> permute(int[] nums) {
//        List<List<Integer>> list= new ArrayList<>();
//
//        solve(nums,list,0);
//        return list;
//    }
//}**/ better soln