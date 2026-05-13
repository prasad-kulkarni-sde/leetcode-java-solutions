package Linked_List;
class Solution445 {
    public ListNode addTwoNumbers(ListNode node1, ListNode node2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        int carry = 0;
        ListNode l1= null;
        while(node1 !=null){
            ListNode next = node1.next;
            node1.next = l1;
            l1 = node1;
            node1 = next;
        }

        ListNode l2=null;
        while(node2 !=null){
            ListNode next = node2.next;
            node2.next = l2;
            l2 = node2;
            node2 = next;
        }

        while (l1 != null || l2 != null || carry != 0) {

            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            curr.next = new ListNode(sum % 10);
            curr = curr.next;
        }

        ListNode node=null,prev=dummy.next;
        while(prev !=null){
            ListNode next = prev.next;
            prev.next = node;
            node = prev;
            prev = next;
        }


        return node;
    }
}

public class LL_Med_445_Add_Two_Numbers_II {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{7,2,4,3});
        ListNode head1= new Solution237().convert(new int[]{5,6,4});
        new Solution237().printLL(new Solution445().addTwoNumbers(head1,head));
    }
}
