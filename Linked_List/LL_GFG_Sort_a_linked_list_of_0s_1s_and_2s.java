package Linked_List;
class Solution_gfg6 {
    public ListNode segregate(ListNode head) {
        // code here
        ListNode temp=head;
        int cnt=0,cnt1=0,cnt2=0;
        while(temp!=null){
            if(temp.val==0)cnt++;
            else if(temp.val==1)cnt1++;
            temp=temp.next;
        }
        temp=head;
        while(temp!=null){
            if(cnt!=0){
                temp.val=0;
                cnt--;
            }
            else if(cnt1!=0){
                temp.val=1;
                cnt1--;
            }
            else temp.val=2;

            temp=temp.next;
        }
        return head;
    }
}
public class LL_GFG_Sort_a_linked_list_of_0s_1s_and_2s {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1, 2, 2, 1, 2, 0, 2, 2});
        new Solution237().printLL(new Solution_gfg6().segregate(head));

    }
}
