package Linked_List;

import java.util.HashSet;
import java.util.Set;

class Solution3217 {
    public ListNode modifiedList(int[] nums, ListNode head) {
        Set<Integer> set= new HashSet<>();
        for(int i:nums)set.add(i);

        ListNode temp=head;
        ListNode newHead=head,pointer=head;
        boolean flag=false;

        while(temp!=null){
            if(!flag){
                if(!set.contains(temp.val)){
                    newHead=temp;
                    pointer=newHead;
                    flag=true;
                    temp=temp.next;
                    continue;
                }
                else{
                    temp=temp.next;
                    continue;
                }
            }
            if(!set.contains(temp.val)){
                pointer.next=temp;
                pointer=temp;
            }
            temp=temp.next;
        }

        pointer.next=null;

        return newHead;
    }
}
public class LL_Med_3217_Delete_Nodes_From_Linked_List_Present_in_Array {
    public static void main(String[] args) {
        int[]nums={1,2,3};
        ListNode head= new Solution237().convert(new int[]{1,2,3,4,5});
        new Solution237().printLL(new Solution3217().modifiedList(nums,head));

    }
}
