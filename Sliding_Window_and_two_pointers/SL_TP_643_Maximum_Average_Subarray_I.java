package Sliding_Window_and_two_pointers;
/*You are given an integer array nums consisting of n elements, and an integer k.

Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value. Any answer with a calculation
 error less than 10-5 will be accepted.

 Solved using striver's video and chatGPT */
class Solution643 {
    public double findMaxAverage(int[] nums, int k) {
        int m=0,n=k-1;
        double sum=0;
        for(int i=m;i<=n;i++){
            sum+=nums[i];
        }
        double max=sum;
        while(n<nums.length-1){
            sum-= nums[m];
            m++;
            n++;
            sum+=nums[n];
            max=Math.max(max,sum);
        }
        return max/k;
    }
}
public class SL_TP_643_Maximum_Average_Subarray_I {
    public static void main(String[] args) {
        Solution643 sol = new Solution643();
        int[] nums= {1,12,-5,-6,50,3};
        int k=4;
        System.out.println(sol.findMaxAverage(nums, k));

    }
}

/* Preferred approach
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum = 0;

        // Step 1: sum of first k elements
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        double max = sum;

        // Step 2: slide the window
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k]; // add new element, remove old one
            max = Math.max(max, sum);
        }

        // Step 3: return average
        return max / k;
    }
}

 */