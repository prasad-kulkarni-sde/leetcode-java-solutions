package Bit_Manipulation;
/*Given an integer n, return true if it is a power of two. Otherwise, return false.

An integer n is a power of two, if there exists an integer x such that n == 2x.

Did it while learning bit manipulation
*/
class Solution231 {
    public boolean isPowerOfTwo(int n) {
        if(n<=0){
            return false;
        }
        return (n & (n-1))==0;
    }
}
public class Bit_Manip_231_Power_of_Two {
    public static void main(String[] args) {
        int n=478;
        Solution231 sol= new Solution231();
        System.out.println(sol.isPowerOfTwo(n));

    }
}
