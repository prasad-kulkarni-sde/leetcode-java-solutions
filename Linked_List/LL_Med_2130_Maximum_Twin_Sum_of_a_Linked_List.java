package Linked_List;

import java.util.Stack;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution2130 {
    public ListNode reverse(ListNode head){
        ListNode node = null;
        while(head!=null) {
            ListNode temp = head.next;
            head.next = node;
            node = head;
            head = temp;
        }
        return node;
    }
    public int pairSum(ListNode head) {

        ListNode fast=head,slow=head;

        while (fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        slow= reverse(slow);
        ListNode temp=head;
        int max=0;
        while(slow!=null){
            max=Math.max(slow.val+temp.val,max);
            temp=temp.next;
            slow=slow.next;
        }

        return max;


    }
}
public class LL_Med_2130_Maximum_Twin_Sum_of_a_Linked_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{5,4,2,1});
        System.out.println((new Solution2130().pairSum(head)));

    }
}
