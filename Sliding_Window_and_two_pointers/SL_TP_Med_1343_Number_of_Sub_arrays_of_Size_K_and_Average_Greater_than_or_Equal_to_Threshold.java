package Sliding_Window_and_two_pointers;
class Solution1343 {
    /*Given an array of integers arr and two integers k and threshold, return the number of sub-arrays of size k and average greater than or
     equal to threshold.
     OMO*/
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum=0,r=0,l=0,count=0;
        while(r<arr.length){
            sum+=arr[r];
            if((r-l+1)>k){
                while((r-l+1)>k){
                    sum-=arr[l];
                    l++;
                }
            }
            if((r-l+1)==k && (sum/k)>=threshold){
                count++;
            }
            r++;
        }
        return count;

    }
}
public class SL_TP_Med_1343_Number_of_Sub_arrays_of_Size_K_and_Average_Greater_than_or_Equal_to_Threshold {
    public static void main(String[] args) {
        int[]arr = {2,2,2,2,5,5,5,8};
        int k = 3, threshold = 4;
        System.out.println(new Solution1343().numOfSubarrays(arr,k,threshold));

    }
}
