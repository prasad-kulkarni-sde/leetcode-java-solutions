package Arrays;/* Discussion gave me idea on how to solve this question, question was -
*
* Given two arrays of integers nums and index. Your task is to create target array under the following rules:

Initially target array is empty.
From left to right read nums[i] and index[i], insert at index -  index[i] the value nums[i] in target array.
Repeat the previous step until there are no elements to read in nums and index.
Return the target array.

It is guaranteed that the insertion operations will be valid. */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution1389 {
    public int[] createTargetArray(int[] nums, int[] index) {
        List <Integer>target = new ArrayList();
        for (int i = 0; i < nums.length; i++) {
            target.add(index[i],nums[i]);
        }
        int[] target2= new int[nums.length];
        int index1=0;
        for(int i: target){
            target2[index1++]= i;
        }
        return target2;
    }
}
public class Array_Prob_1389_Create_Target_Array_in_the_Given_Order {
    public static void main(String[] args) {
       int[] nums = {0,1,2,3,4}, index = {0,1,2,2,1};
       Solution1389 sol= new Solution1389();
       int[]arr2= sol.createTargetArray(nums,index);
       for(int i: arr2){
           System.out.print(i + " ");
       }

    }
}
