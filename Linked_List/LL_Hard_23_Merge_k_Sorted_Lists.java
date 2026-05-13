package Linked_List;

import java.util.PriorityQueue;

class Solution23 {

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0)
            return null;

        PriorityQueue<ListNode> pq =
                new PriorityQueue<>((a, b) -> a.val - b.val);

        for (ListNode node : lists) {
            if (node != null) {
                pq.add(node);
            }
        }

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while (!pq.isEmpty()) {

            ListNode minNode = pq.poll();
            tail.next = minNode;
            tail = tail.next;

            if (minNode.next != null) {
                pq.add(minNode.next);
            }
        }

        return dummy.next;
    }
}

public class LL_Hard_23_Merge_k_Sorted_Lists {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,4,5});
        ListNode head1= new Solution237().convert(new int[]{1,2,5});
        ListNode head2= new Solution237().convert(new int[]{1,3,5});

        ListNode[]list= new ListNode[3];
        list[0]=(head);
        list[1]=(head2);
        list[2]=(head1);

        new Solution237().printLL(new Solution23().mergeKLists(list));

    }
}
