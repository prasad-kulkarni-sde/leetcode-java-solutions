package Arrays;/* Here, I needed to find out the number of operations required to make each element in an array divisible by three
* did on my own, it was too easy */

class Solution3190{
    public int minimumOperations(int[] nums) {
        int count=0;
        for(int i:nums){
            if((i+1) %3==0 || (i-1) % 3==0){
                count++;
            }
        }
        return count;
    }
}

public class Array_Prob_3190_Find_Minimum_Operations_to_Make_All_Elements_Divisible_by_Three {
    public static void main(String[] args) {
      int []nums= new int[]{4,5,6};
      Solution3190 sol= new Solution3190();
      int x = sol.minimumOperations(nums);
        System.out.println("Min operations required are "+x);
    }

}
