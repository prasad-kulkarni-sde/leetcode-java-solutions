package Linked_List;

import java.util.Stack;

class Solution206 {
    public ListNode reverseList(ListNode head) {
        Stack<Integer> stack= new Stack<>();
        ListNode temp= head;
        while(temp!=null){
            stack.push(temp.val);
            temp=temp.next;
        }
        temp=head;
        while(temp!=null){
            temp.val=stack.pop();
            temp=temp.next;
        }
        return  head;

    }
}
public class LL_206_Reverse_Linked_List {
    public static void main(String[] args) {
        new Solution237().printLL(new Solution206().reverseList(new Solution237().convert(new int[]{1,2,3,4,5})));

    }
}
