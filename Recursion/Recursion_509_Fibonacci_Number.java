package Recursion;


class Solution509 {
    public int fib(int n) {
        if(n==0||n==1) return n;
        return fib(n-1)+fib(n-2);
    }
}
public class Recursion_509_Fibonacci_Number {
    public static void main(String[] args) {
        System.out.println(new Solution509().fib(5));
    }
}

/*best approach
*
* class Solution {

    public static int f(int n,int[] dp){
        if(n==0) return 0 ;
        if(n==1) return 1 ;
        if(dp[n]!=-1)
        return dp[n];
        dp[n]=f(n-1,dp)+f(n-2,dp);
        return dp[n];
    }
    public int fib(int n) {
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        int ans=f(n,dp);
        return ans;
    }
}*/