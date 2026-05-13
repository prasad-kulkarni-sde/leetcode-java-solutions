package Linked_List;
class Solution876 {
    public ListNode middleNode(ListNode head) {
        ListNode fast= head,slow=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;

    }
}
public class LL_876_Middle_of_the_Linked_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,4,5});
        System.out.println(new Solution876().middleNode(head).val);

    }
}

/**class Solution {
 public int lengthOfLL(ListNode head){
 ListNode temp=head;int count=0;
 while(temp!=null){
 temp=temp.next;
 count++;
 }
 return count;
 }
 public ListNode middleNode(ListNode head) {
 ListNode temp=head;int stop=0;
 int count= lengthOfLL(head);
 stop= (count/2);
 int cnt=0;
 while( cnt<stop){


 temp=temp.next;
 cnt++;

 }
 return temp;

 }
 }*/