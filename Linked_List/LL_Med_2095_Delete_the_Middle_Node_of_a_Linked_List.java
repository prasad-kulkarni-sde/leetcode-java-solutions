package Linked_List;
import Linked_List.ListNode;

class Solution2095 {
    public int length_of_ll(ListNode head){
        int count=0;
        ListNode temp=head;
        while(temp.next!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
    public ListNode deleteMiddle(ListNode head) {
        int cnt= length_of_ll(head);
        int a=0;

        ListNode temp=head;

        while(temp.next!=null){
            a++;
            if(a+1==Math.ceil((double)cnt/(double)2.0)){
                temp.next=temp.next.next;
                break;
            }
            temp=temp.next;
        }
        return head;



    }
}
public class LL_Med_2095_Delete_the_Middle_Node_of_a_Linked_List {
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,6,7};



    }
}
