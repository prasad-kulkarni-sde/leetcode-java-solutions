package Arrays;
/*Given an integer array nums, return the most frequent even element.

If there is a tie, return the smallest one. If there is no such element, return -1.*/

import java.util.HashMap;
import java.util.Map;

class Solution2404 {
public int mostFrequentEven(int[] nums) {
    if(nums.length==1 && nums[0]%2==0){
        return nums[0];
    }
    int greatest=100005;
    int greatest1=0;
    Map<Integer, Integer> frequent= new HashMap<>();

    for(int i:nums){

        if (!frequent.containsKey(i)){
            frequent.put(i,1);
        }
        else{
            frequent.put(i, frequent.get(i)+1);
        }
        if (frequent.get(i)>greatest1 && i%2==0 ){
            greatest1= frequent.get(i);
        }
    }
    for(int i:nums){
        if(frequent.get(i)==greatest1 && i<greatest && i%2==0){
            greatest=i;
        }
    }
    if(greatest==100005){
        return -1;
    }
    return greatest;
}
}
public class Array_Prob_2404_Most_Frequent_Even_Element {
    public static void main(String[] args) {
      int[]nums = {0,1,4,4,2,2,1};
      Solution2404 sol= new Solution2404();
        System.out.println(sol.mostFrequentEven(nums));
    }
}
