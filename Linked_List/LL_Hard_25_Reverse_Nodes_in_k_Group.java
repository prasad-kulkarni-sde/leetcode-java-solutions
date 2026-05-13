package Linked_List;
class Solution25 {
    public ListNode reverseList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode newHead = reverseList(head.next);
        head.next.next = head;
        head.next = null;

        return newHead;

    }
    public ListNode getKthNode(ListNode head, int k){
        ListNode temp=head;
        int count=1;
        while(temp!=null && count!=k){
            count++;
            temp=temp.next;
        }
        return temp;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head,prevLast=null;

        while(temp!=null){
            ListNode kthNode= getKthNode(temp,k);
            if(kthNode==null){
                if(prevLast!=null)prevLast.next=temp;
                break;
            }
            ListNode nextNode=kthNode.next;
            kthNode.next=null;
            reverseList(temp);
            if(temp==head)head=kthNode;
            else prevLast.next=kthNode;

            prevLast=temp;
            temp=nextNode;
        }
        return head;


    }
}
public class LL_Hard_25_Reverse_Nodes_in_k_Group {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,4,5});
        new Solution237().printLL(new Solution25().reverseKGroup(head,2));

    }
}
