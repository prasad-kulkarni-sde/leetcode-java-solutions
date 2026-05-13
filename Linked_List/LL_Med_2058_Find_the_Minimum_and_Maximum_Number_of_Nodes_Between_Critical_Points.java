package Linked_List;

import java.util.ArrayList;
import java.util.List;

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
class Solution2058 {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        List<Integer> list= new ArrayList<>();
        ListNode temp=head.next,prev=head;
        int count=0;
        while(temp.next!=null){
            count++;
            if(temp.val>prev.val && temp.val>temp.next.val)list.add(count);
            else if(temp.val<prev.val && temp.val<temp.next.val)list.add(count);
            temp=temp.next;
            prev=prev.next;
        }
        int min=100000,max=0;
        if(list.size()>1)max=Math.abs(list.getFirst()-list.getLast());
        for(int i=1;i<list.size();i++){
            min=Math.min(min,Math.abs(list.get(i)-list.get(i-1)));
        }
        if(min==100000)min=-1;
        if(max==0)max=-1;
        return new int[]{min,max};

    }
}
public class LL_Med_2058_Find_the_Minimum_and_Maximum_Number_of_Nodes_Between_Critical_Points {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{3,1});
        int[]arr=new Solution2058().nodesBetweenCriticalPoints(head);
        for (int i:arr) System.out.print(i+" ");


    }
}
