package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution735 {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = asteroids.length - 1; i >= 0; i--) {
            if (stack.isEmpty() || asteroids[i] < 0 && stack.peek() > 0)
                stack.push(asteroids[i]);
            else if (asteroids[i] > 0 && stack.peek() < 0 && Math.abs(stack.peek()) < Math.abs(asteroids[i])) {

                while (!stack.isEmpty() && asteroids[i] > 0 && stack.peek() < 0
                        && Math.abs(stack.peek()) < Math.abs(asteroids[i])) {
                    stack.pop();
                }
                if (!stack.isEmpty() && asteroids[i] != stack.peek()
                        && Math.abs(asteroids[i]) == Math.abs(stack.peek())) {

                    stack.pop();
                    continue;
                }
                if(!stack.isEmpty() && asteroids[i]>0 && stack.peek()<0)continue;
                stack.push(asteroids[i]);

            } else if (asteroids[i] != stack.peek() && Math.abs(asteroids[i]) == Math.abs(stack.peek())) {
                stack.pop();
            }

            else if (stack.peek() > 0 && asteroids[i] > 0 || stack.peek() < 0 && asteroids[i] < 0) {
                stack.push(asteroids[i]);
            }

        }
        int[] ans = new int[stack.size()];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = stack.pop();
        }
        return ans;

    }
}
public class Stack_Med_735_Asteroid_Collision {
    public static void main(String[] args) {
        int[]arr= new Solution735().asteroidCollision(new int[]{5,10,-5});
        for (int i : arr) System.out.print(i+" ");


    }
}
