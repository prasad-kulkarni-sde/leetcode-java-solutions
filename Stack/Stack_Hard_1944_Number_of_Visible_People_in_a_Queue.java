package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution1944 {
    public int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;
        int[] ans = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            int count = 0;

            while (!stack.isEmpty() && heights[i] > stack.peek()) {
                stack.pop();
                count++;
            }

            if (!stack.isEmpty()) {
                count++;
            }

            ans[i] = count;
            stack.push(heights[i]);
        }

        return ans;
    }
}
public class Stack_Hard_1944_Number_of_Visible_People_in_a_Queue {
    public static void main(String[] args) {
        int[]arr= new Solution1944().canSeePersonsCount(new int[]{5,1,2,3,10});
        for(int i:arr) System.out.print(i+" ");

    }
}
