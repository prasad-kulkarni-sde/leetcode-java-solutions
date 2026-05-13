package Arrays;/* Two sorted array were given, and I was supposed to merge nums1 and nums2 into one sorted array nums1, nums1 had enough space for nums2
* I did it on my own, though tc can be made a lot better*/

class Solution88 {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        for(int i=0;i < (nums1.length);i++){
            if(nums1[0]==0 && nums1.length==1){
                nums1[i]=nums2[i];
            }

            if(i >= (m)){
                nums1[i]=nums2[(i-n)];
            }
        }

         for(int i=0; i < nums1.length-1;i++){
             for(int j=nums1.length-1; j > i; j--){
                if(nums1[i]>nums1[j]){
                  int temp= nums1[i];
                  nums1[i]= nums1[j];
                  nums1[j]=temp;
                }

             }
         }

    }

}


public class Array_Prob_88_MergeSorted_Array {
    public static void main(String[] args) {
        int[] arr1= new int[]{1,2,3,0,0,0};
        int m=3;
        int n=3;
        int [] arr2= new int[]{2,5,6};
        Solution88 sol= new Solution88();
        sol.merge(arr1,m,arr2,n);
        for (int  ar: arr1){
            System.out.print(ar+ " ");
        }

    }
}



/* Optimized code from chatGPT
*
* class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1; // pointer at end of initial elements in nums1
        int p2 = n - 1; // pointer at end of nums2
        int p = m + n - 1; // pointer at end of nums1

        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p--] = nums1[p1--];
            } else {
                nums1[p--] = nums2[p2--];
            }
        }

        // If nums2 still has remaining elements
        while (p2 >= 0) {
            nums1[p--] = nums2[p2--];
        }
    }
}
*/