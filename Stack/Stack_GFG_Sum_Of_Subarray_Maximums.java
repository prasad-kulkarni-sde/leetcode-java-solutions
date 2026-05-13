package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution_GFG_08 {
    public int[] nse(int[]arr){
        int n=arr.length;
        int[]list= new int[n];
        Deque<Integer> stack= new ArrayDeque<>();

        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && arr[stack.peek()]<arr[i])stack.pop();
            list[i]= stack.isEmpty() ?  n : stack.peek();
            stack.push(i);
        }
        return list;

    }
    public int[] pse(int[]arr){
        int[] list= new int[arr.length];
        Deque<Integer>stack= new ArrayDeque<>();
        for(int i=0;i<arr.length;i++){
            while(!stack.isEmpty() && arr[stack.peek()]<=arr[i])stack.pop();
            list[i]= stack.isEmpty() ?  -1 : stack.peek();
            stack.push(i);
        }
        return list;
    }
    public int sumOfMax(int[] arr) {
        int[] list= nse(arr);
        int[]nums= pse(arr);
        long total=0;

        for(int i=0;i<arr.length;i++){
            long left= i - nums[i];
            long right= list[i]-i;

            total=(total+(right*left*1L*arr[i]));
        }

        return (int)total;

    }
}

public class Stack_GFG_Sum_Of_Subarray_Maximums {
    public static void main(String[] args) {
        System.out.println(new Solution_GFG_08().sumOfMax(new int[]{3,1,1,4,5}));

    }
}
