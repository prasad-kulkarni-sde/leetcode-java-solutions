package Strings;
/*
Given a string s, calculate its reverse degree.

The reverse degree is calculated as follows:

For each character, multiply its position in the reversed alphabet ('a' = 26, 'b' = 25, ..., 'z' = 1) with its position in the string (1-indexed).
Sum these products for all characters in the string.
Return the reverse degree of s.

 Solved after seeing description
 */

import java.util.Arrays;
class Solution3498 {
    public int reverseDegree(String s) {
        int sum=0;
        for (int i =0;i<s.length();i++){
            int rev = 26 - (s.charAt(i) - 'a' + 1) + 1;
            sum+= rev* (i+1);
        }
        return sum;

    }
}
public class Strings_3498_Reverse_Degree_of_a_String {
    public static void main(String[] args) {
        Solution3498 sol = new Solution3498();
        String s = "abc";
        int sum = sol.reverseDegree(s);
        System.out.println(sum);
    }
}
