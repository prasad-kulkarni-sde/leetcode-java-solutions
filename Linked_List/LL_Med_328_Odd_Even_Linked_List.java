package Linked_List;
class Solution328 {
    public ListNode oddEvenList(ListNode head) {
        if(head==null || head.next==null)return head;
        ListNode even=head.next,evenHead=head.next,odd=head;

        while(even!=null && even.next!=null){
            odd.next=odd.next.next;
            even.next=even.next.next;

            odd=odd.next;
            even=even.next;

        }
        odd.next=evenHead;
        return head;
    }
}
public class LL_Med_328_Odd_Even_Linked_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,4,5});
        new Solution237().printLL(new Solution328().oddEvenList(head));

    }
}
