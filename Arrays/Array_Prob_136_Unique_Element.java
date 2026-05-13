package Arrays;

/* needed to find a unique number from array, where able to complete using old codes*/
class Solution136 {
    public int singleNumber(int[] nums) {
        int unique=0;
        for(int i=0; i<nums.length;i++){
            boolean is_it= false;
            for(int j=nums.length-1;j>=0;j--){
                if(i!=j && nums[i]==nums[j]){
                    is_it=true;
                }
            }
            if(!is_it){
                unique=nums[i];
            }
        }
        return unique;
    }
}
public class Array_Prob_136_Unique_Element {
    public static void main(String[] args) {
        int [] nums= {1,2,3,3,2};
        Solution136 sol= new Solution136();
        int res= sol.singleNumber(nums);
        System.out.println(res);

    }
}
