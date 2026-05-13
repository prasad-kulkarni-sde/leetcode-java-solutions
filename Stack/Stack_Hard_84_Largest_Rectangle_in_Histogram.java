package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution84 {
    public int[] nse1(int[]arr){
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
    public int[] pse1(int[]arr){
        int[] list= new int[arr.length];
        Deque<Integer>stack= new ArrayDeque<>();
        for(int i=0;i<arr.length;i++){
            while(!stack.isEmpty() && arr[stack.peek()]>arr[i])stack.pop();
            list[i]= stack.isEmpty() ?  -1 : stack.peek();
            stack.push(i);
        }
        return list;
    }
    public int largestRectangleArea(int[] heights) {
        int[]nse= nse1 (heights);
        int[]pse= pse1 (heights);
        int max=0;
        for(int i=0;i<heights.length;i++){
            max=Math.max(max,heights[i]*(nse[i]-pse[i]-1));
        }
        return max;


    }
}
public class Stack_Hard_84_Largest_Rectangle_in_Histogram {
    public static void main(String[] args) {
        System.out.println(new Solution84().largestRectangleArea(new int[]{2,1,5,6,2,3}));

    }
}
