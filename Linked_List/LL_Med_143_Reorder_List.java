package Linked_List;

import java.util.ArrayList;
import java.util.List;

class Solution143 {
    public ListNode reorderList(ListNode head) {
        ListNode fast=head,slow=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode node = null,nxt;
        if(fast==null)nxt=slow;
        else nxt=slow.next;
        while(nxt!=null) {
            ListNode temp = nxt.next;
            nxt.next = node;
            node = nxt;
            nxt = temp;

        }



        ListNode temp=head,newHead=new ListNode(-1),pointer=newHead;
        while(temp!=null && node!=null){
            pointer.next=temp;
            pointer=temp;
            temp=temp.next;

            pointer.next=node;
            pointer=node;
            node=node.next;
        }
        if(temp!=null){
            pointer.next=temp;
            pointer=temp;
        }


        pointer.next=null;
        return newHead.next;
    }

}
public class LL_Med_143_Reorder_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,4,5});
        new Solution237().printLL(new Solution143().reorderList(head));

    }
}
