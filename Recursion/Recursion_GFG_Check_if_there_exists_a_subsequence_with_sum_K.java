package Recursion;
class Solution_GFG_01 {

    public  boolean checkSubsequenceSum(int N, int[] arr, int K) {

        boolean[] dp = new boolean[K + 1];
        dp[0] = true;

        for (int i = 0; i < N; i++) {

            for (int j = K; j >= arr[i]; j--) {
                dp[j] = dp[j] || dp[j - arr[i]];
            }

        }

        return dp[K];
    }
}
public class Recursion_GFG_Check_if_there_exists_a_subsequence_with_sum_K {
    public static void main(String[] args) {
        int[]arr= new int[]{10,1,2,7,6,1,5};
        System.out.println(new Solution_GFG_01().checkSubsequenceSum(7,arr,8));

    }
}


/**class Solution {

 public static boolean solve(int index, int target, int sum, int[] nums) {

 if (index == nums.length) {
 return sum == target;
 }

 // include element
 if (solve(index + 1, target, sum + nums[index], nums))
 return true;

 // exclude element
 if (solve(index + 1, target, sum, nums))
 return true;

 return false;
 }

 public static boolean checkSubsequenceSum(int N, int[] arr, int K) {

 return solve(0, K, 0, arr);

 }
 }**/