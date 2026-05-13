package Linked_List;
class Solution234 {
    public boolean isPalindrome(ListNode head) {
        ListNode temp=head;int count=0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        int a=0,b=0;
        if(count%2==0){
            a=count/2;
            b=a+1;
        }
        else{
            a=count/2;
            b=a+2;
        }
        temp=head;int cnt=0,sum1=0,sum2=0;
        while(temp!=null){
            cnt++;
            if (cnt<=a) sum1+=temp.val;
            else if (cnt>=b) sum2+=temp.val;
            temp=temp.next;

        }
        return sum1==sum2;

    }
}
public class LL_234_Palindrome_Linked_List {
    public static void main(String[] args) {

    }
}

/*class Solution234 {
    public boolean isPalindrome(ListNode head) {
        ListNode temp=head;
        StringBuilder a= new StringBuilder();
        while(temp!=null){
            a.append(temp.val);
            temp=temp.next;
        }
        return a.toString().equals(String.valueOf(new StringBuilder(a.toString()).reverse()));

    }
}*/