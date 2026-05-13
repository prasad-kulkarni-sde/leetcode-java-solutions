package Bit_Manipulation;
/*Given an integer n, return an array ans of length n + 1 such that for each i (0 <= i <= n), ans[i] is the number of 1's in the
 binary representation of i.
  OMO*/
class Solution338 {
    static int count_num(int n){
        int count=0;
        while(n>0){
            count+= n&1;
            n>>=1;
        }
        return count;
    }
    public int[] countBits(int n) {
        int[]arr= new int[n+1];
        for(int i=0;i<=n;i++){
            arr[i]= count_num(i);
        }
        return arr;
    }
}
public class Bit_Manip_338_Counting_Bits {
    public static void main(String[] args) {
        int n=7;
        Solution338 sol= new Solution338();
        int []arr=sol.countBits(n);
        for(int i: arr){
            System.out.print(i+" ");
        }

    }
}

/*Best solution
*
* class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i >> 1] + (i & 1);
        }
        return ans;
    }
}*/