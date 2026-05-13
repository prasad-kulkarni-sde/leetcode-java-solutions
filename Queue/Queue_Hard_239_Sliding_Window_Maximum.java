package Queue;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;

class Solution239{
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deque= new ArrayDeque<>();
        Queue<Integer>queue= new ArrayDeque<>();

        int n= nums.length,index=0;
        int[]arr= new int[n-k+1];
        for(int i=0;i<n && index<n-k+1;i++){
            while (!deque.isEmpty() && nums[deque.peek()]<nums[i])deque.pop();
            deque.push(i);

            if(i>=k-1){
                arr[index++]=  i-deque.peekLast()>=k-1 ?  nums[deque.pollLast()]:nums[deque.peekLast()];

            }

        }
        return arr;

    }
}
public class Queue_Hard_239_Sliding_Window_Maximum {
    public static void main(String[] args) {
        int[]arr= new Solution239().maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7},3);
        for (int i :arr) System.out.print(i+" ");


    }
}
