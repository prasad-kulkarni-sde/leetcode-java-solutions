package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution977 {
    static int partition(int[] arr, int low, int high) {
        int pivot = arr[low]; // value, not index
        int i = low;
        int j = high;

        while (i < j) {
            while (i <= high && arr[i] <= pivot) i++;
            while (j >= low && arr[j] > pivot) j--;

            if (i < j) {
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Swap pivot (arr[low]) with arr[j]
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;
    }

    static void quick(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quick(arr, low, pi - 1);
            quick(arr, pi + 1, high);
        }}

    public int[] sortedSquares(int[] nums) {
        

        for(int i=0; i<nums.length;i++){
            nums[i]= nums[i]*nums[i];
        }
        quick(nums,0, nums.length-1);
        return nums;
    }
}

public class Array_Prob_977_squares_of_array {
    public static void main(String[] args) {
        int [] arr= {-9,-7,0,2,3,6};
        Solution977 sol= new Solution977();
        int [] nums= sol.sortedSquares(arr);
        for (int i : nums) {
            System.out.print(i+" ");

        }
    }
}


/* Best code
*
* class Solution {
    public int[] sortedSquares(int[] nums) {
        int res[]=new int[nums.length];
        int left=0;
        int right=nums.length-1;
        for(int i=nums.length-1;i>=0;i--){
            if(Math.abs(nums[left])>Math.abs(nums[right])){
                res[i]=nums[left]*nums[left];
                left++;
            }else{
                res[i]=nums[right]*nums[right];
                right--;
            }
        }
        return res;
    }
}*/