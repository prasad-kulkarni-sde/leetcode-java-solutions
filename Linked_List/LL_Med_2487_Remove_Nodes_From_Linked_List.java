package Linked_List;
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution2487 {
    public ListNode removeNodes(ListNode head) {
        ListNode node = null;
        while(head!=null) {
            ListNode temp = head.next;
            head.next = node;
            node = head;
            head = temp;
        }

        ListNode temp=node.next;

        ListNode pointer=node,node1=null;

        while(temp!=null){
            if(temp.val>=pointer.val){
                pointer.next=temp;
                pointer=temp;
            }
            temp=temp.next;
        }
        pointer.next=null;


        while(node!=null) {
            ListNode temp1 = node.next;
            node.next = node1;
            node1 = node;
            node = temp1;
        }
        return node1;


    }
}
public class LL_Med_2487_Remove_Nodes_From_Linked_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{5,2,13,3,8});
        new Solution237().printLL(new Solution2487().removeNodes(head));

    }
}
