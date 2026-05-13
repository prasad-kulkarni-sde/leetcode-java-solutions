/*
Reversing an integer means to reverse all its digits.

For example, reversing 2021 gives 1202. Reversing 12300 gives 321 as the leading zeros are not retained.
Given an integer num, reverse num to get reversed1, then reverse reversed1 to get reversed2. Return true if reversed2 equals num.
Otherwise, return false.

OMO */

package Math;
class Solution2119 {
    public boolean isSameAfterReversals(int num) {
        int first_reversal= 0;
        int p= num;
        while(p>0){
            int x= p%10;
            first_reversal= first_reversal*10+x;
            p/=10;
        }
        int second_reversal= 0;
        while(first_reversal>0){
            int x= first_reversal%10;
            second_reversal= second_reversal*10+x;
            first_reversal/=10;
        }
        if(second_reversal==num){
            return true;
        }
        return false;


    }
}
public class Math_2119_A_Number_After_a_Double_Reversal {
    public static void main(String[] args) {
       int num = 526;
       Solution2119 sol= new Solution2119();
        System.out.println(sol.isSameAfterReversals(num));
    }
}
