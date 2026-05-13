package Linked_List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution147 {
    public ListNode insertionSortList(ListNode head) {
        List<Integer> list= new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            list.add(temp.val);
            temp=temp.next;
        }
        Collections.sort(list);
        temp=head;int index=0;
        while(temp!=null){
            temp.val=list.get(index++);
            temp=temp.next;
        }
        return head;

    }
}
public class LL_Med_147_Insertion_Sort_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{4,2,1,3});
        new Solution237().printLL(new Solution147().insertionSortList(head));

    }
}

/**class Solution {
 public ListNode insertionSortList(ListNode head) {
 if (head == null || head.next == null) return head;

 ListNode dummy = new ListNode(0);
 ListNode curr = head;

 while (curr != null) {
 ListNode next = curr.next;
 ListNode prev = dummy;

 while (prev.next != null && prev.next.val < curr.val) {
 prev = prev.next;
 }


 curr.next = prev.next;
 prev.next = curr;

 curr = next;
 }

 return dummy.next;
 }
 }*/