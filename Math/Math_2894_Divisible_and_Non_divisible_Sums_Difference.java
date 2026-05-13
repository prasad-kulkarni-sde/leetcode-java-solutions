package Math;

/*You are given positive integers n and m.

Define two integers as follows:

num1: The sum of all integers in the range [1, n] (both inclusive) that are not divisible by m.
num2: The sum of all integers in the range [1, n] (both inclusive) that are divisible by m.
Return the integer num1 - num2.

I did it on my own */
class Solution2894 {
    public int differenceOfSums(int n, int m) {
        int num1=0;
        int num2=0;

        for(int i=1;i<=n;i++){
            if(i%m!=0){
                num1+=i;
            }
            else{
                num2+=i;
            }
        }

        return num1-num2;
    }
}
public class Math_2894_Divisible_and_Non_divisible_Sums_Difference {
    public static void main(String[] args) {
       int n = 10, m = 3;
       Solution2894 sol= new Solution2894();
        System.out.println(sol.differenceOfSums(n,m));
    }
}
/* Better solution

* class Solution {
    public int differenceOfSums(int n, int m) {
        int k = n / m;
        return (n * (n + 1)) / 2 - k * (k + 1) * m;
    }
}*/