package Linked_List;
class Solution1721 {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode first = head;
        for(int i = 1; i < k; i++) {
            first = first.next;
        }

        ListNode fast = first;
        ListNode second = head;

        while(fast.next != null) {
            fast = fast.next;
            second = second.next;
        }

        int temp = first.val;
        first.val = second.val;
        second.val = temp;

        return head;

    }

}

public class LL_Med_1721_Swapping_Nodes_in_a_Linked_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,4,5});
        new Solution237().printLL(new Solution1721().swapNodes(head,2));

    }
}
