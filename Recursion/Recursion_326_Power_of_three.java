package Recursion;
/*Given an integer n, return true if it is a power of three. Otherwise, return false.

An integer n is a power of three, if there exists an integer x such that n == 3x.

chatGpt and previous submissions*/
class Solution326 {
    public boolean isPowerOfThree(int n) {
        //  return (n >0 && (1162261467 % n) == 0); one approach
        // base case
        if (n == 1) return true;
        // invalid case
        if (n <= 0 || n % 3 != 0) return false;
        // recursive step
        return isPowerOfThree(n / 3);
    }
}


public class Recursion_326_Power_of_three {
    public static void main(String[] args) {
        System.out.println(new Solution326().isPowerOfThree(9));
    }
}
