package Math;

/*
Given an integer num, return the number of digits in num that divide num.

An integer val divides nums if nums % val == 0.

OMO   */
class Solution2520 {
    public int countDigits(int num) {
        int x=num;
        int count=0;
        while(x>0){
            int p= x%10;
            if(num%p==0){
                count++;
            }
            x/=10;
        }
        return count;
    }
}
public class Math_2520_Count_the_Digits_That_Divide_a_Number {
    public static void main(String[] args) {
      int num=7;
      Solution2520 sol= new Solution2520();
        System.out.println(sol.countDigits(num));
    }
}
