package Design;
class ListNode{
    public int val;
    public ListNode next;
    public ListNode(int val){
        this.val=val;
        this.next=null;
    }
    public ListNode(int val,ListNode next){
        this.val=val;
        this.next=next;
    }
}
class MyLinkedList {
    ListNode newHead= new ListNode(-1);
    ListNode head= newHead.next;

    public int length(ListNode head){
        ListNode temp=head;
        int count=0;
        while(temp!=null && temp.next!=null){
            count++;
            temp=temp.next.next;
        }
        if(temp==null)return count*2;
        return count*2+1;
    }

    public MyLinkedList() {
        head= this.head;
    }

    public int get(int index) {
        int len=length(head);
        if(len<=index)return -1;
        else if(index==0){
            return head.val;
        }
        ListNode temp=head; // 0 1 2 3 4
        int count=0;
        while(temp!=null && count<index){
            count++;
            temp=temp.next;
        }
        return temp.val;

    }

    public void addAtHead(int val) {
        ListNode newHead= head;

        head= new ListNode(val);
        head.next=newHead;
    }

    public void addAtTail(int val) {
        if(head==null){
            head=new ListNode(val);
            head.next=null;
            return;
        }
        if(head.next==null){
            head.next=new ListNode(val);
            head.next.next=null;
            return;
        }
        ListNode temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=new ListNode(val);
        temp=temp.next;
        temp.next=null;
    }

    public void addAtIndex(int index, int val) {
        int len=length(head);
        if(index==0){
            addAtHead(val);
            return;
        }
        else if(index==len){
            addAtTail(val);
            return;
        }
        else if(index>len)return;


        int count=0;

        ListNode temp=head;

        while(index-1>count){
            count++;
            temp=temp.next;
        }
        ListNode prev=temp.next;
        ListNode newListNode=new ListNode(val);
        temp.next=newListNode;
        newListNode.next=prev;

    }

    public void deleteAtIndex(int index) {
        ListNode temp=head;
        int len=length(head);

        if(index>=len || index<0)return;
        else if(index==0){
            head=head.next;
            return;
        }
        else if(len-1==index){
            while(temp.next.next!=null){
                temp=temp.next;
            }
            temp.next=null;
            return;
        }
        else{

            int count=1;
            temp=head.next;
            ListNode prev=head;

            while(count<index){
                count++;
                temp=temp.next;
                prev=prev.next;
            }
            prev.next=prev.next.next;
            temp.next=null;
            prev=prev.next.next;


        }
    }
}
public class Design_Med_707_Design_Linked_List {
    public static void main(String[] args) {
        
    }
}
