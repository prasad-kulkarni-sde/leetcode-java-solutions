package Linked_List;

import java.util.HashSet;
import java.util.Set;

class Solution160 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        Set<ListNode> set= new HashSet<>();
        ListNode temp=headA;
        ListNode temp1=headB;

        while(temp!=null || temp1!=null){
            if(set.contains(temp)&& temp!=null)return temp;
            else if(temp!=null){
                set.add(temp);
                temp=temp.next;
            }

            if(set.contains(temp1)&& temp1!=null)return temp1;
            else if(temp1!=null){
                set.add(temp1);
                temp1=temp1.next;
            }

        }
        return null;

    }
}
public class LL_160_Intersection_of_Two_Linked_Lists {
    public static void main(String[] args) {
        ListNode headA= new Solution237().convert(new int[]{4,1,8,4,5});
        ListNode headB= new Solution237().convert(new int[]{5,6,1,8,4,5});

        System.out.println(new Solution160().getIntersectionNode(headA,headB));

    }
}
