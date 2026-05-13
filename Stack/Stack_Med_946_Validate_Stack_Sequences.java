package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution946 {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int l=0,r=0,m=pushed.length,n=popped.length;
        Deque<Integer> stack= new ArrayDeque<>();
        while(r<n){
            stack.push(pushed[l]);
            while(!stack.isEmpty() && r<n && stack.peek()==popped[r]){
                stack.pop();
                r++;
            }
            if(!stack.isEmpty() && stack.peek() != popped[r] && l==m-1)return false;
            if(l+1<m)l++;

        }
        return true;

    }
}
public class Stack_Med_946_Validate_Stack_Sequences {
    public static void main(String[] args) {
        System.out.println(new Solution946().validateStackSequences(new int[]{1,2,3,4,5}, new int[]{4,3,5,1,2}));

    }
}
