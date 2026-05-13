package Stack;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

class Solution907 {
    public int[] nse(int[]arr){
        int n=arr.length;
        int[]list= new int[n];
        Deque<Integer> stack= new ArrayDeque<>();

        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && arr[stack.peek()]>=arr[i])stack.pop();
            list[i]= stack.isEmpty() ?  n : stack.peek();
            stack.push(i);
        }
        return list;

    }
    public int[] pse(int[]arr){
        int[] list= new int[arr.length];
        Deque<Integer>stack= new ArrayDeque<>();
        for(int i=0;i<arr.length;i++){
            while(!stack.isEmpty() && arr[stack.peek()]>arr[i])stack.pop();
            list[i]= stack.isEmpty() ?  -1 : stack.peek();
            stack.push(i);
        }
        return list;
    }
    public int sumSubarrayMins(int[] arr) {
        int[] list= nse(arr);
        int[]nums= pse(arr);
        long total=0; long mod= (long) (Math.pow(10,9) +7);

        for(int i=0;i<arr.length;i++){
            long left= i - nums[i];
            long right= list[i]-i;

            total=(total+(right*left*1L*arr[i])%mod)%mod;
        }

        return (int)total;

    }
}
public class Stack_Med_907_Sum_of_Subarray_Minimums {
    public static void main(String[] args) {
        System.out.println(new Solution907().sumSubarrayMins(new int[]{3,1,2,4}));

    }
}
