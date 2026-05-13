package Strings;
/*You are given a string num consisting of only digits. A string of digits is called balanced if the sum of the digits at even indices is equal to the sum of digits at odd indices.

Return true if num is balanced, otherwise return false.

OMO -- Marks my 200th problem */
class Solution3340 {
    public boolean isBalanced(String num) {
        int sum_odd=0,sum_even=0;
        char[]arr= num.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (i%2==0) sum_even+=Integer.parseInt(String.valueOf(arr[i]));
            else sum_odd+=Integer.parseInt(String.valueOf(arr[i]));
        }
        return sum_even==sum_odd;
    }
}
public class String_3340_Check_Balanced_String {
    public static void main(String[] args) {
        String num = "1234";
        System.out.println(new Solution3340().isBalanced(num));
    }
}
