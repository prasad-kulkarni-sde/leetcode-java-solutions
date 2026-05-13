package Arrays;
/*You are given two arrays of equal length, nums1 and nums2.

Each element in nums1 has been increased (or decreased in the case of negative) by an integer, represented by the variable x.

As a result, nums1 becomes equal to nums2. Two arrays are considered equal when they contain the same integers with the same frequencies.

Return the integer x.

Did it using description */
class Solution3131 {
    public int addedInteger(int[] nums1, int[] nums2) {
        int min1=1001;
        int min2=1001;
        for(int i=0;i<nums1.length;i++){
            if(nums1[i]<min1){
                min1=nums1[i];
            }
            if(nums2[i]<min2){
                min2=nums2[i];
            }
        }
        return min2-min1;

    }
}
public class Array_Prob_3131_Find_the_Integer_Added_to_Array_I {
    public static void main(String[] args) {
        int[] nums1 = {2,6,4}, nums2 = {9,7,5};
        Solution3131 sol= new Solution3131();
        System.out.println(sol.addedInteger(nums1,nums2));
    }
}
