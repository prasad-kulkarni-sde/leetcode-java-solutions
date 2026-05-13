package Linked_List;

import java.util.HashSet;
import java.util.Set;

class Solution142 {
    public ListNode detectCycle(ListNode head) {
        ListNode fast= head,slow=head;
        boolean flag=true;
        while(fast!=null && fast.next!=null){

            fast=fast.next.next;
            slow=slow.next;

            if(slow==fast){
                flag=false;
                break;
            }
        }
        if(flag)return null;
        slow=head;

        while(slow!=fast){
            slow=slow.next;
            fast=fast.next;
        }
        return fast;

    }
}
public class LL_Med_142_Linked_List_Cycle_II {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{4,1,8,4,5});
        System.out.println(new Solution142().detectCycle(head));

    }
}


/**class Solution142 {
 public ListNode detectCycle(ListNode head) {
 Set<ListNode> set= new HashSet<>();
 ListNode temp= head;
 while(temp!=null){
 if(set.contains(temp))return temp;
 else {
 set.add(temp);
 temp=temp.next;
 }
 }
 return null;
 }
 }*/