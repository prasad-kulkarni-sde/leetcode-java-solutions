package Linked_List;
class Solution725 {
    public ListNode[] splitListToParts(ListNode head, int k) {
        if(k==1)return new ListNode[]{head};
        ListNode fast=head;
        int len=0;
        while(fast!=null ){
            len++;
            fast=fast.next;
        }

        ListNode temp=head,prev;

        ListNode[] arr= new ListNode[k];


        int count=0, index=0,cnt=0;
        if(len<=k){
            while(temp!=null && index<k){
                prev=temp.next;
                temp.next=null;
                arr[index++]=head;
                head=prev;
                temp=prev;
            }
            return arr;
        }

        boolean flag= len % k != 0;

        while(temp!=null && index<k){
            count++;

            if(count==(len/k)+1 && flag){
                if(cnt+1==len%k)flag=false;
                prev=temp.next;
                temp.next=null;
                arr[index++]=head;
                head=prev;
                temp=prev;
                count=0;
                cnt++;
            }
            else if(!flag && count==(len/k)){
                prev=temp.next;
                temp.next=null;
                arr[index++]=head;
                head=prev;
                temp=prev;
                count=0;
                cnt++;
            }
            else temp=temp.next;
        }


        return arr;


    }
}
public class LL_Med_725_Split_Linked_List_in_Parts {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{1,2,3,4,5,6,7,8,9,10});
        ListNode[]arr= new Solution725().splitListToParts(head,5);
        for(ListNode i:arr){
            new Solution237().printLL(i);
        }
    }
}
