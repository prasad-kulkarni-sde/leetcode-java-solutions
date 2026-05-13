package Linked_List;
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
class Solution19 {
    public int length(ListNode head){
        int count=0;
        ListNode temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null || (head.next==null && n==1))return null;
        int count= length(head)-n + 1;
        ListNode temp=head;
        ListNode prev=head;
        int a=1;
        if(a==count){
            head=head.next;
            return head;
        }
        while(a<count){
            a++;
            prev=temp;
            temp=temp.next;
        }

        prev.next=prev.next.next;
        return head;

    }
}
public class LL_Med_19_Remove_Nth_Node_From_End_of_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2});
        System.out.println(new Solution19().removeNthFromEnd(head,2).val);

    }
}
