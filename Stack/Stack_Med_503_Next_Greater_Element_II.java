package Stack;

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;


class Solution503 {
    public int[] nextGreaterElements(int[] nums2) {
        int[]freq=new int[nums2.length];
        Stack<Integer>stack= new Stack<>();
        int n= nums2.length;



        for(int i=(n*2)-1;i>=0;i--){
            int j=i%n;
            while(!stack.isEmpty() && stack.peek()<=nums2[j])stack.pop();
            if(stack.isEmpty())freq[j]=-1;
            else{
                freq[j]=stack.peek();
            }

            stack.push(nums2[j]);
        }

        return freq;

    }
}

public class Stack_Med_503_Next_Greater_Element_II {
    public static void main(String[] args) {
        int[]arr= new Solution503().nextGreaterElements(new int[]{2,1,3});
        for(int i:arr) System.out.print(i+" ");

    }
}
