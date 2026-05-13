package Linked_List;
class Solution_GFG_07 {
    public ListNode addOne(ListNode head) {

        ListNode prev = null;
        ListNode cur = head;

        while(cur !=null){
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;

        }
        head=prev;
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        int carry = 1;


        while (head != null || carry != 0) {

            int sum = carry;

            if (head != null) {
                sum += head.val;
                head = head.next;
            }


            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            curr = curr.next;
        }

        prev = null;
        cur = dummy.next;

        while(cur !=null){
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;

        }

        return prev;
    }
}

public class LL_GFG_Add_1_to_a_number_represented_by_LinkedList {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{9,9,9,9});
        new Solution237().printLL(new Solution_GFG_07().addOne(head));

    }
}
