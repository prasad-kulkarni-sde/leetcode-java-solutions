package Linked_List;
class Solution61 {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0)
            return head;

        ListNode temp = head;
        int len = 1;
        while (temp.next != null) {
            temp = temp.next;
            len++;
        }

        temp.next = head;

        k = k % len;
        int steps = len - k;

        ListNode newTail = head;
        for (int i = 1; i < steps; i++) {
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }
}

public class LL_Med_61_Rotate_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2});
        new Solution237().printLL(new Solution61().rotateRight(head,1));

    }
}
