/*Given an integer n, return true if it is a power of four. Otherwise, return false.

An integer n is a power of four, if there exists an integer x such that n == 4x.

Did it with the help of a description after a lot of trail and error*/

package Bit_Manipulation;
class Solution342 {
    public boolean isPowerOfFour(int n) {
        return (n & (n-1))==0 && n%3==1;
    }
}
public class Bit_Manip_342_Power_of_Four {
    public static void main(String[] args) {
        int n = 16;
        Solution342 sol= new Solution342();
        System.out.println(sol.isPowerOfFour(n));

    }
}

/* My earlier approach, I'm a dumb fuck

class Solution {
    public boolean isPowerOfFour(int n) {
        if(n<4 && n!=1){
            return false;
        }
        if(n==1){
            return true;
        }
        int a = n&-n;
        int m= (int) (Math.log(a) / Math.log(2))+1;
        if(m%2==0){
          return false;
        }
        return (n & (n-1))==0;



    }
}
 */