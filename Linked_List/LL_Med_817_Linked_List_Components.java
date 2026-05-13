package Linked_List;

import java.util.HashSet;
import java.util.Set;

class Solution817 {
    public int numComponents(ListNode head, int[] nums) {
        int ans;
        Set<Integer>set= new HashSet<>();
        for(int i:nums)set.add(i);
        ListNode temp=head;
        int count=0;

        while(temp!=null&& temp.next!=null){
            count++;
            temp=temp.next.next;
        }
        if(temp==null)ans=count*2;
        else ans=(count*2)+1;

        temp=head;
        boolean link=false;

        while(temp!=null){
            if(!link){
                if(set.contains(temp.val)){
                    link=true;
                }
                else ans--;
            }
            else{
                if(!set.contains(temp.val)) link=false;
                ans--;
            }
            temp=temp.next;

        }
        return ans;

    }
}
public class LL_Med_817_Linked_List_Components {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{0,1,2,3,4});
        int[] list=new int[]{0,3,1,4};
        System.out.println(new Solution817().numComponents(head,list));

    }
}
