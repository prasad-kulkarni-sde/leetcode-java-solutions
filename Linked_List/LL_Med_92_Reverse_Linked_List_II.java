package Linked_List;

import java.util.Stack;

class Solution92 {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        Stack<Integer>stack= new Stack<>();
        int count=0;
        ListNode temp= head;
        while(temp!=null){
            count++;
            if (count>=left)stack.addFirst(temp.val);
            if (count==right)break;
            temp=temp.next;
        }
        count=0;
        temp= head;

        while (temp!=null){
            count++;
            if (count>=left){
                temp.val= stack.getFirst();
                stack.removeFirst();
            }
            if (count==right)break;
            temp=temp.next;

        }
        return head;

    }
}  class LL_Med_92_Reverse_Linked_List_II {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,4,5});
        new Solution237().printLL(new Solution92().reverseBetween(head,2,4));


    }
}
