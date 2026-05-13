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
class Solution2181 {
    public ListNode mergeNodes(ListNode head) {
        ListNode temp=head;
        ListNode prev=head;
        ListNode q=temp.next;
        int sum=0;
        while(q!=null){
            sum+=q.val;
            if(q.val==0){
                temp.val=sum;
                prev=temp;
                temp=temp.next;
                sum=0;
            }
            q=q.next;
        }

        prev.next=null;
        return head;

    }
}
public class LL_Med_2181_Merge_Nodes_in_Between_Zeros {
    public static void main(String[] args) {
        ListNode head=new Solution237().convert(new int[]{0,3,1,0,4,5,2,0});
        System.out.println(new Solution2181().mergeNodes(head).val);


    }
}
