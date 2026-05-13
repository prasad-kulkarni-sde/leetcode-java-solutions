package Linked_List;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Solution1019 {
    public int[] nextLargerNodes(ListNode head) {

        List<Integer> values = new ArrayList<>();
        while (head != null) {
            values.add(head.val);
            head = head.next;
        }

        int n = values.size();
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && values.get(i) > values.get(stack.peek())) {
                int index = stack.pop();
                result[index] = values.get(i);
            }
            stack.push(i);
        }

        return result;
    }
}

public class LL_Med_1019_Next_Greater_Node_In_Linked_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,7,5,1,9,2,5,1});
        int[]arr= new Solution1019().nextLargerNodes(head);
        for(int i:arr) System.out.print(i+" ");
    }
}
