package Linked_List;



class Solution86 {
    public ListNode partition(ListNode head, int x) {
        ListNode smaller= new ListNode(-1), small=smaller, bigger= new ListNode(-1), big=bigger,temp=head;

        while(temp!=null){
            if(temp.val<x){
                small.next=temp;
                small=small.next;
            }
            else{
                big.next=temp;
                big=big.next;
            }
            temp=temp.next;
        }
        small.next=bigger.next;
        big.next=null;
        return smaller.next;

    }
}
public class LL_Med_86_Partition_List {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,4,3,2,5,2});
        new Solution237().printLL(new Solution86().partition(head,3));

    }
}
