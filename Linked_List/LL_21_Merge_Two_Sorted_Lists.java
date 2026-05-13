package Linked_List;
class Solution21 {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp=list1,prev=list2,newHead=new ListNode(-1),nxt=newHead;
        while(temp!=null && prev!=null){
            if(temp.val<prev.val){
                nxt.next=temp;
                nxt=nxt.next;
                temp=temp.next;
            }
            else{
                nxt.next=prev;
                nxt=nxt.next;
                prev=prev.next;
            }
        }
        while(temp!=null){
            nxt.next=temp;
            nxt=nxt.next;
            temp=temp.next;
        }
        while(prev!=null){
            nxt.next=prev;
            nxt=nxt.next;
            prev=prev.next;
        }
        nxt.next=null;
        return newHead.next;

    }
}
public class LL_21_Merge_Two_Sorted_Lists {
    public static void main(String[] args) {
        ListNode list1= new Solution237().convert(new int[]{1,2,4});
        ListNode list2= new Solution237().convert(new int[]{1,3,4});
        new Solution237().printLL(new Solution21().mergeTwoLists(list1,list2));


    }
}
