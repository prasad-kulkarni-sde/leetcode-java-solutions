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
class Solution2807 {
    public int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode temp=head;
        while(temp.next!=null){
            int ans=gcd(temp.val,temp.next.val);
            ListNode x= new ListNode(ans,temp.next);
            temp.next=x;
            temp=x.next;

        }
        return head;

    }
}
public class LL_Med_2807_Insert_Greatest_Common_Divisors_in_Linked_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,4,5});
        System.out.println(new Solution2807().insertGreatestCommonDivisors(head).val);

    }
}
