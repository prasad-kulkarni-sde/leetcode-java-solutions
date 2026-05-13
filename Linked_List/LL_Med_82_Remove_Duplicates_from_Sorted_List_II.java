package Linked_List;

import java.util.LinkedHashMap;
import java.util.Map;

class Solution82 {
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null )return null;
        if(head.next==null)return head;
        Map<Integer,Integer> map= new LinkedHashMap<>();
        ListNode temp = head;
        while(temp!=null){
            if(map.containsKey(temp.val))map.put(temp.val,map.getOrDefault(temp.val,0)+1);
            else map.put(temp.val,1);
            temp=temp.next;
        }
        ListNode newHead= new ListNode(-1),pointer=newHead;
        for(var i: map.entrySet()){
            if(i.getValue()==1){
                pointer.next= new ListNode(i.getKey());
                pointer=pointer.next;
            }
        }
        pointer.next=null;
        return newHead.next;

    }
}
public class LL_Med_82_Remove_Duplicates_from_Sorted_List_II {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,3,4,4,5});
        new Solution237().printLL(new Solution82().deleteDuplicates(head));

    }
}

//**/**
// * Definition for singly-linked list.
// * public class ListNode {
// *     int val;
// *     ListNode next;
// *     ListNode() {}
// *     ListNode(int val) { this.val = val; }
// *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
// * }
// */
//class Solution {
//    public ListNode deleteDuplicates(ListNode head) {
//
//        ListNode dummy = new ListNode(0);
//        dummy.next = head;
//
//        ListNode prev = dummy;
//        ListNode current = head;
//
//        while (current != null) {
//
//            // check duplicates
//            while (current.next != null && current.val == current.next.val) {
//                current = current.next;
//            }
//
//            // agar duplicate mila
//            if (prev.next != current) {
//                prev.next = current.next;
//            } else {
//                prev = prev.next;
//            }
//
//            current = current.next;
//        }
//
//        return dummy.next;
//    }
//}*/