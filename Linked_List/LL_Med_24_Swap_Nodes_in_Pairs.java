package Linked_List;
class Solution24 {
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null) return head;

        ListNode newHead = new ListNode(-1);
        ListNode pointer = newHead;

        ListNode prev = head;
        ListNode temp = head.next;

        while(temp != null) {

            ListNode nextPair = temp.next;


            pointer.next = temp;
            temp.next = prev;


            pointer = prev;


            prev.next = nextPair;


            prev = nextPair;
            if(prev != null)
                temp = prev.next;
            else
                temp = null;
        }

        return newHead.next;
    }
}

public class LL_Med_24_Swap_Nodes_in_Pairs {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,4});
        new Solution237().printLL(new Solution24().swapPairs(head));

    }
}
