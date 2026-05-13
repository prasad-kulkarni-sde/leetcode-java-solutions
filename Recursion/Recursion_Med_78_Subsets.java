package Recursion;

import java.util.ArrayList;
import java.util.List;

class Solution78 {
    public void do_it(List<List<Integer>> list,List<Integer> list1,
                      int n,int index,int[] nums){
        if(index>=n){
            list.add(new ArrayList<>(list1));
            return;
        }
        list1.add(nums[index]);
        do_it(list,list1,n,index+1,nums);
        list1.remove(list1.size()-1);
        do_it(list,list1,n,index+1,nums);


    }
    public List<List<Integer>> subsets(int[] nums) {
        int n= nums.length;
        List<List<Integer>> list= new ArrayList<>();
        List<Integer> list1= new ArrayList<>();
        do_it(list,list1,n,0,nums);
        return list;



    }
}
public class Recursion_Med_78_Subsets {
    public static void main(String[] args) {
        List<List<Integer>>list= new Solution78().subsets(new int[]{1,2,3});
        for (List<Integer> i :list) {
            for(int j : i) System.out.print(j+" ");
            System.out.println();
        }

    }
}
