package Math;

/*
* Given an integer number n, return the difference between the product of its digits and the sum of its digits.
*
* I did it on my own*/
class Solution1281 {
    public int subtractProductAndSum(int n) {
        int sum=0;
        int product=1;
        while(n>0){
            int p=n%10;
            sum+=p;
            product*=p;
            n/=10;
        }
        return product-sum;
    }
}
public class Math_1281_Subtract_the_Product_and_Sum_of_Digits_of_an_Integer {
    public static void main(String[] args) {
     int n = 234;
     Solution1281 sol= new Solution1281();
        System.out.println(sol.subtractProductAndSum(n));
    }
}
