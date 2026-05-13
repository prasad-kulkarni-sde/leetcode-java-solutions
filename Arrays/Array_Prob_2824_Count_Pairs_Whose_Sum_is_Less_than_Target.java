package Arrays;/* Given a 0-indexed integer array nums of length n and an integer target, return the number of pairs (i, j) where 0 <= i < j < n
    and nums[i] + nums[j] < target.
     I did it on my own, though tc could've been better*/

import java.util.ArrayList;
import java.util.List;

class Solution2824 {
    public int countPairs(List<Integer> nums, int target) {
        int count=0;
        for (int i=0;i< nums.size();i++) {
            for (int j = i+1; j < nums.size(); j++) {
                if (nums.get(i) + nums.get(j) < target && i < j) {
                    count++;
                }
            }
        }
        return count;
    }
}

public class Array_Prob_2824_Count_Pairs_Whose_Sum_is_Less_than_Target {
    public static void main(String[] args) {
       List<Integer> li= new ArrayList<>();
       li.add(-1);
       li.add(1);
        li.add(2);
        li.add(3);
        li.add(1);
        Solution2824 sol= new Solution2824();
        int count= sol.countPairs(li,2);
        System.out.println(count);
    }
}
