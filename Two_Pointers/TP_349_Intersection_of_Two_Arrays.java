package Two_Pointers;

import java.util.HashSet;
import java.util.Set;
// OMO
class Solution349 {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set= new HashSet<>();
        Set<Integer> set1= new HashSet<>();
        for(int i:nums1){
          set.add(i);
        }
        for (int i :nums2) {
            if (set.contains(i)) set1.add(i);
        }
        int []arr= new int[set1.size()];
        int index=0;
        for(int i :set1){
            arr[index++]= i;
        }
        return arr;

    }
}
public class TP_349_Intersection_of_Two_Arrays {
    public static void main(String[] args) {
        int[]nums1 = {4,9,5}, nums2 = {9,4,9,8,4};
        int [] arr2= new Solution349().intersection(nums1,nums2);
        for(int i: arr2) System.out.print(i+" ");

    }
}
