package HashSet;

import java.util.HashSet;
import java.util.Set;
/*Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.

You must write an algorithm that runs in O(n) time.

Did it using Manvi Ma'am's lecture*/
class Solution128 {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set= new HashSet<>();
        int max=0;
        for(int i:nums) set.add(i);
        for(int i: set){
            int count=0;
            if(!set.contains(i-1)){
                int currentNum=i;
                count++;
                while(set.contains(currentNum+1)){
                    currentNum++;
                    count++;
                }
                if(count>max){
                    max=count;
                }

            }
        }
        return max;
    }
}
public class HashSet_Med_128_Longest_Consecutive_Sequence {
    public static void main(String[] args) {
        int[]nums = {0,3,7,2,5,8,4,6,0,1};
        Solution128 sol= new Solution128();
        System.out.println(sol.longestConsecutive(nums));
    }
}
