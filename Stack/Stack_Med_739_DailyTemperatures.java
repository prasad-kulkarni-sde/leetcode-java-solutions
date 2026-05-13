package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution739 {
    public int[] dailyTemperatures(int[] nums) {
        Deque<Integer> stack= new ArrayDeque<>();
        int n=nums.length;
        stack.push(n-1);
        int[]arr= new int[n];
        arr[n-1]=0;
        n-=2;

        while(n>=0){
            while(!stack.isEmpty() && nums[stack.peek()]<=nums[n]){
                stack.pop();
            }
            if(stack.isEmpty())arr[n]=0;
            else arr[n]=stack.peek()-n;
            stack.push(n);
            n--;
        }
        return arr;
    }
}
public class Stack_Med_739_DailyTemperatures {
    public static void main(String[] args) {
        int[]arr= new Solution739().dailyTemperatures(new int[]{30,40,50,60});
        for(int i:arr) System.out.print(i+" ");

    }
}
