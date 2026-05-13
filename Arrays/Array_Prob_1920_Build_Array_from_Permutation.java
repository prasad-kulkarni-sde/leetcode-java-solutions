package Arrays;

/* Easy problem, solved on my own without even understanding the question*/
class Solution1920 {
    public int[] buildArray(int[] nums) {
        int []ans= new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]= nums[nums[i]];
        }
        return ans;
    }
}
public class Array_Prob_1920_Build_Array_from_Permutation {
    public static void main(String[] args) {
        int[] ans= {5,4,2,3,1,0};
        Solution1920 sol= new Solution1920();
        int[]arr2= sol.buildArray(ans);
        for(int i: arr2){
            System.out.print(i+ " ");
        }

    }
}
