package Linked_List;


class Solution_gfg_06 {
    public int lengthOfLoop(ListNode head) {

        ListNode fast=head,slow=head;
        int flag=0,count=0;
        while(fast!=null && fast.next!=null){
            if(flag==0){
                fast=fast.next.next;
                slow=slow.next;
            }
            if(slow==fast)flag=1;
            if(flag!=0){
                count++;
                slow=slow.next;
                if(slow==fast)return count;

            }
        }
        return 0;
    }
}
public class LL_GFG_Find_length_of_Loop {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1, 2, 3, 4, 5});
        System.out.println(new Solution_gfg_06().lengthOfLoop(head));

    }
}
