package HashSet;

import java.util.HashSet;
import java.util.Set;

/*You are given a 0-indexed integer array nums. In one operation, you may do the following:

Choose two integers in nums that are equal.
Remove both integers from nums, forming a pair.
The operation is done on nums as many times as possible.

Return a 0-indexed integer array answer of size 2 where answer[0] is the number of pairs that are formed and answer[1] is the number of leftover integers in nums after
doing the operation as many times as possible.

Did it on my own */

class Solution2341{
    public int[] numberOfPairs(int[] nums) {
        Set<Integer> set= new HashSet<>();
        int count=0;
        for(int i:nums){
            if (set.contains(i)){
                count++;
                set.remove(i);
            }
            else{
                set.add(i);
            }
        }
        return new int[]{count,set.size()};
    }
}
public class HashSet_2341_Maximum_Number_of_Pairs_in_Array {
    public static void main(String[] args) {
        int[]nums = {1,3,2,1,3,2,2};
        Solution2341 solution = new Solution2341();
       int []arr=solution.numberOfPairs(nums);
       for(int i:arr){
           System.out.print(i+" ");

       }

    }
}
