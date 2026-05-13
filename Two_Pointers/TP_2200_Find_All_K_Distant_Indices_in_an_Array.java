package Two_Pointers;

import java.util.ArrayList;
import java.util.List;
// OMO

class Solution2200 {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        int l=0,r=0;
        List<Integer> list= new ArrayList<>();
        while(r<nums.length && l<nums.length){
            if(Math.abs(r-l)<=k && nums[r]==key) list.add(l);
            if(Math.abs(r-l)>k && l>r) r++;
            if(nums[r]==key)l++;
            if(nums[r]!=key)r++;

        }
        return list;
    }
}
public class TP_2200_Find_All_K_Distant_Indices_in_an_Array {
    public static void main(String[] args) {
        int[]nums = {3,4,9,1,3,9,5};
        int key = 9, k = 1;
        System.out.println(new Solution2200().findKDistantIndices(nums,key,k));

    }
}
