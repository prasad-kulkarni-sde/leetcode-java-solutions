package Arrays;/* I did it on my own, needed to solve problem in less that n square tc, below method is only second to hashmap*/
import java.util.Arrays;

class Solution217 {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                return true;
            }
        }
        return false;
    }}
public class Array_Prob_217_contains_duplicate {
    public static void main(String[] args) {
        int [] nums={1,5,9,1,5};
        Solution217 sol= new Solution217();
        boolean what_is_it= sol.containsDuplicate(nums);
        System.out.println(what_is_it);

    }
}
