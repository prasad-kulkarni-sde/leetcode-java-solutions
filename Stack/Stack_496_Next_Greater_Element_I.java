package Stack;

import java.util.Stack;

class Solution496 {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[]freq=new int[10000];
        Stack<Integer>stack= new Stack<>();
        for(int i=nums2.length-1;i>=0;i--){
            if(stack.isEmpty()){
                freq[nums2[i]]=-1;
            }
            else{
                while(!stack.isEmpty() && stack.peek()<nums2[i])stack.pop();
                if(stack.isEmpty())freq[nums2[i]]=-1;
                else{
                    freq[nums2[i]]=stack.peek();
                }

            }
            stack.push(nums2[i]);
        }
        for(int i=0;i<nums1.length;i++){
            nums1[i]=freq[nums1[i]];
        }
        return nums1;

    }
}
public class Stack_496_Next_Greater_Element_I {
    public static void main(String[] args) {
        int[]arr= new Solution496().nextGreaterElement(new int[]{2,1,3},new int[]{2,3,1,4});
        for(int i:arr) System.out.print(i+" ");

    }
}
