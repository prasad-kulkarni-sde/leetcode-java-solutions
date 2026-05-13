package Arrays;/*needed to find element appearing majority times, where able to do using chatGPT*/

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class Solution169{
    public int majorityElement(int[] nums) {
        int count=0;
        int majority=nums[0];
        for(int i=0;i<nums.length;i++){
            if(nums[i]==majority){
                count++;
            }
            else{
                count--;
            }
            if(count==0){
                majority=nums[i+1];

            }
        }
        return majority;

    }
}
//class Solution {
//    public int majorityElement(int[] nums) {
//        Map<Integer, Integer> map= new HashMap<>();
//        for(int i : nums){
//            if(map.containsKey(i)){
//                map.put(i,map.get(i)+1);
//            }
//            else{
//                map.put(i,1);
//            }
//        }
//        int max=0;
//        for(var i: map.entrySet()){
//            max= Math.max(max,i.getValue());
//        }
//        return max;
//    }
//}


public class Array_Prob_169_Majority_element {
    public static void main(String[] args) {
        int[]nums={-1,1,1,1,2,1};
        Arrays.sort(nums);
        Solution169 sol= new Solution169();
        int result= sol.majorityElement(nums);
        System.out.println(result);
    }
}
