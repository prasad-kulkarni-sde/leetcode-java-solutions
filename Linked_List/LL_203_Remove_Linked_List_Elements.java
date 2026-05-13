package Linked_List;
class Solution203 {
    public ListNode removeElements(ListNode head, int val) {

        if(head==null ||  (head.val==val && head.next==null))return null;
        ListNode temp=head,prev=new ListNode(-1),pointer=prev;

        while(temp!=null){
            if(temp.val!=val){
                pointer.next=temp;
                pointer=pointer.next;
            }
            temp=temp.next;
        }
        pointer.next=null;
        return prev.next;

    }
}
public class LL_203_Remove_Linked_List_Elements {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,6,3,4,5,6});
        new Solution237().printLL(new Solution203().removeElements(head,6));

    }
}
