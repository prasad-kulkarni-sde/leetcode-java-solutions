package Arrays;

/*You are given 2 integer arrays nums1 and nums2 of lengths n and m respectively. You are also given a positive integer k.

A pair (i, j) is called good if nums1[i] is divisible by nums2[j] * k (0 <= i <= n - 1, 0 <= j <= m - 1).

Return the total number of good pairs. I did it on my own*/
class Solution3162 {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        int count=0;
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if((nums1[i]) % (nums2[j]*k)==0){
                    count++;
                }
            }
        }
        return count;
    }
}
public class Array_Prob_3162_Find_the_Number_of_Good_Pairs_I {
    public static void main(String[] args) {
        int[]nums1 = {1,3,4}, nums2 = {1,3,4};
        int k = 1;
        Solution3162 sol= new Solution3162();
        int count= sol.numberOfPairs(nums1,nums2,k);
        System.out.println(count);
    }
}
