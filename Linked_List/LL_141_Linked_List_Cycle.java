package Linked_List;
class Solution141 {
    public boolean hasCycle(ListNode head) {
        ListNode fast=head,slow=head;
        while(fast!=null&&fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast==slow)return true;

        }
        return false;
    }
}
public class LL_141_Linked_List_Cycle {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{3,2,0,-4});
        System.out.println(new Solution141().hasCycle(head));

    }
}
