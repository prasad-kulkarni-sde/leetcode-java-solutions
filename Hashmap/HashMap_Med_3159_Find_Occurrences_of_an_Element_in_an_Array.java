package Hashmap;

import java.util.HashMap;
import java.util.Map;

class Solution3159 {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        int count=0; int q=1;
        Map<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]==x){
                count++;
                map.put(q++,i);
            }

        }
        int[]arr= new int[queries.length];
        for(int i=0;i<arr.length;i++){
            if(count<queries[i]) arr[i]=-1;
            else arr[i]=map.get(queries[i]);

        }
        return arr;


    }
}
public class HashMap_Med_3159_Find_Occurrences_of_an_Element_in_an_Array {
    public static void main(String[] args) {
        int[]nums = {1,3,1,7}, queries = {1,3,2,4};
        int x=1;
        Solution3159 sol= new Solution3159();
        int[]arr= sol.occurrencesOfElement(nums,queries,x);
        for(int i: arr) System.out.print(i+" ");


    }
}
