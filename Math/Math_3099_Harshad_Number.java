/*An integer divisible by the sum of its digits is said to be a Harshad number. You are given an integer x. Return the sum of the digits of
 x if x is a Harshad number, otherwise, return -1.

 OMO*/

package Math;
class Solution3099 {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int m=x;
        int p=0;
        while(m>0){
            p+= m%10;
            m/=10;
        }
        if(x%p==0){
            return p;
        }
        return -1;
    }
}
public class Math_3099_Harshad_Number {
    public static void main(String[] args) {
        int x=18;
        Solution3099 sol= new Solution3099();
        System.out.println(sol.sumOfTheDigitsOfHarshadNumber(x));
    }
}
