package Linked_List;

 class ListNode {
      int val;
      ListNode next;
      ListNode(int val, ListNode next) {
          this.val = val;
          this.next=next;
      }

     ListNode(int val){this.val=val;
      this.next=null;}
 }

class Solution237 {
    public  ListNode convert(int[]arr){           // writing to LL
        ListNode head= new ListNode(arr[0]);
        ListNode mover=head;

        for (int i=1;i<arr.length;i++){
            ListNode temp= new ListNode(arr[i]);
            mover.next=temp;
            mover=temp;
        }
        return head;
    }
    public void printLL(ListNode head){
        ListNode temp=head;
        while (temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
    }
    public void deleteNode(ListNode node) {
        node.val=node.next.val;
        node.next=node.next.next;

    }
}
public class LL_Med_237_Delete_Node_in_a_Linked_List {
    public static void main(String[] args) {
        new Solution237().deleteNode(new ListNode(5));

    }
}
