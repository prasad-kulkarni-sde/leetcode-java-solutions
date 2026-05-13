package Arrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Arrays;

class Solution2221 {
    public int triangularSum(int[] nums) {
        int n= nums.length;
        List<Integer> list= new ArrayList<>();
        for(int i:nums)list.add(i);
        while(list.size()>1){
            List<Integer> list1= new ArrayList<>();
            for(int j=0;j+1<list.size();j++){
                list1.add(j,((list.get(j)+list.get(j+1))%10));
            }
            list.clear();
            list.addAll(list1);
        }
        return list.getFirst();
    }
}
public class Arrays_Med_2221_Find_Triangular_Sum_of_an_Array {
    public static void main(String[] args) {
        int[]nums = {1,2,3,4,5};
        System.out.println(new Solution2221().triangularSum(nums));

    }
}

/**
 class Solution {
 public int triangularSum(int[] nums) {
 int n= nums.length;
 int index=1;
 for(int i=1;i<nums.length;i++){
 for(int j=0;j<n-i;j++){
 nums[j]= (nums[j]+nums[j+1])%10;
 index++;
 }
 }
 return nums[0];
 }
 }
 */