package Arrays;/*You are given two integer arrays nums1 and nums2 of sizes n and m, respectively. Calculate the following values:

answer1 : the number of indices i such that nums1[i] exists in nums2.
answer2 : the number of indices i such that nums2[i] exists in nums1.
Return [answer1,answer2]. Did it on my own, though worst tc*/

class Solution2956 {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int [] answer= new int[2];
        int index=0;
        int iteration=-1;
        int count=0;
        for(int i=0; i<nums1.length;i++){
            for(int j=0; j<nums2.length;j++){
                if(nums1[i]==nums2[j]&& iteration !=i){
                    iteration=i;
                    count++;
                }
            }
        }
        answer[index++]=count;
        count=0;
        iteration=-1;
        for(int i=0; i<nums2.length;i++){
            for(int j=0; j<nums1.length;j++){
                if(nums2[i]==nums1[j] && iteration !=i){
                    iteration=i;
                    count++;
                }
            }
        }
        answer[index]=count;

        return answer;
    }
}
public class Array_Prob_2956_Find_Common_Elements_Between_Two_Arrays {
    public static void main(String[] args) {
         int[]nums1 = {2,3,2}, nums2 = {1,2};
         Solution2956 sol= new Solution2956();
         int[]nums3= sol.findIntersectionValues(nums1,nums2);
         for(int i: nums3){
             System.out.print(i + " ");
         }
    }
}

/*
*
* Superior code -
*
* class Solution2956 {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        boolean[] freq1 = new boolean[101];
        boolean[] freq2 = new boolean[101];

        for (int num : nums1) freq1[num] = true;
        for (int num : nums2) freq2[num] = true;

        int common1 = 0;
        for (int num : nums1) {
            if (freq2[num]) common1++;
        }

        int common2 = 0;
        for (int num : nums2) {
            if (freq1[num]) common2++;
        }

        return new int[] {common1, common2};
    }
}
*/