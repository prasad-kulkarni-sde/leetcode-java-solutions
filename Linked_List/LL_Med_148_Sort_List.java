package Linked_List;
class Solution148 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp=list1,prev=list2,newHead=new ListNode(-1),nxt=newHead;
        while(temp!=null && prev!=null){
            if(temp.val<prev.val){
                nxt.next=temp;
                nxt=nxt.next;
                temp=temp.next;
            }
            else{
                nxt.next=prev;
                nxt=nxt.next;
                prev=prev.next;
            }
        }
        while(temp!=null){
            nxt.next=temp;
            nxt=nxt.next;
            temp=temp.next;
        }
        while(prev!=null){
            nxt.next=prev;
            nxt=nxt.next;
            prev=prev.next;
        }
        nxt.next=null;
        return newHead.next;

    }
    public ListNode findMiddle(ListNode head){
        ListNode fast=head.next,slow=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null)return head;
        ListNode middle= findMiddle(head);
        ListNode leftHead=head,rightHead=middle.next;
        middle.next=null;

        leftHead=sortList(leftHead);
        rightHead=sortList(rightHead);

        return mergeTwoLists(leftHead,rightHead);
    }
}
public class LL_Med_148_Sort_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{4,2,1,3});
        new Solution237().printLL(new Solution148().sortList(head));
    }
}
