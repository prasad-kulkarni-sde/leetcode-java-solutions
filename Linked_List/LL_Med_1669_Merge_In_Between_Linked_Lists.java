package Linked_List;
class Solution1669 {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        int count=0;
        ListNode head1= list1;
        ListNode p= list1;
        ListNode q= list1;
        ListNode head2= list2;
        ListNode last= list2;

        while(head1!=null){
            count++;
            if(count==a)p=head1;
            if(count-1==b)q=head1.next;
            head1=head1.next;
        }
        while(head2.next!=null) head2=head2.next;

        p.next=list2;
        head2.next=q;
        return list1;
    }
}
public class LL_Med_1669_Merge_In_Between_Linked_Lists {
    public static void main(String[] args) {
        ListNode list1= new Solution237().convert(new int[]{10,1,13,6,9,5});
        ListNode list2= new Solution237().convert(new int[]{1000000,1000001,1000002});
        System.out.println(new Solution1669().mergeInBetween(list1,3,4,list2).val);

    }
}
