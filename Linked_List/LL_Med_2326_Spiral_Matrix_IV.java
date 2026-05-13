package Linked_List;



class Solution2326 {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][]ans= new int[m][n];
        int rr=n-1,br=m-1,tr=0,lr=0,val=m*n,count=0;
        while(count<val){
            for(int i=tr;i<=rr && count<val;i++){
                if(head!=null){
                    ans[tr][i]=head.val;
                    head=head.next;
                }
                else ans[tr][i]=-1;

                count++;
            }
            tr++;
            for(int i=tr;i<=br && count<val;i++){
                if(head!=null){
                    ans[i][rr]=head.val;
                    head=head.next;
                }
                else ans[i][rr]=-1;
                count++;
            }
            rr--;
            for(int i=rr;i>=lr && count<val;i--){
                if(head!=null){
                    ans[br][i]=head.val;
                    head=head.next;
                }
                else ans[br][i]=-1;
                count++;
            }
            br--;
            for(int i=br;i>=tr && count<val;i--){
                if(head!=null){
                    ans[i][lr]=head.val;
                    head=head.next;
                }
                else ans[i][lr]=-1;
                count++;
            }
            lr++;


        }
        return ans;

    }
}
public class LL_Med_2326_Spiral_Matrix_IV {
    public static void main(String[] args) {
        ListNode head= new Solution237().convert(new int[]{3,0,2,6,8,1,7,9,4,2,5,5,0});
        int[][]arr= new Solution2326().spiralMatrix(3,5,head);
        for (int[] ints : arr) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();

        }

    }
}
