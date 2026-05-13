package Math;

/*Implement pow(x, n), which calculates x raised to the power n (i.e., xn).
*
* Not the correct approach*/

class Solution50 {
    public double myPow(double x, int n) {
        return Math.pow(x,n);
    }
}
public class Math_50_Pow {
    public static void main(String[] args) {
        int n = 10;
        double  x = 2.00000;
        Solution50 sol= new Solution50();
        System.out.println(sol.myPow(x,n));

    }
}
