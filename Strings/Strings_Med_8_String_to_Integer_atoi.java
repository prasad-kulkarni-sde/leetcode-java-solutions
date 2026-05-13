package Strings;
/*tried hard but its chatGPt code
*
* Implement the myAtoi(string s) function, which converts a string to a 32-bit signed integer.

The algorithm for myAtoi(string s) is as follows:

Whitespace: Ignore any leading whitespace (" ").
Signedness: Determine the sign by checking if the next character is '-' or '+', assuming positivity if neither present.
Conversion: Read the integer by skipping leading zeros until a non-digit character is encountered or the end of the string is reached. If no digits were read, then the result is 0.
Rounding: If the integer is out of the 32-bit signed integer range [-231, 231 - 1], then round the integer to remain in the range. Specifically, integers less than -231 should be rounded to -231, and integers greater than 231 - 1 should be rounded to 231 - 1.
Return the integer as the final result.
* */
class Solution8{
    public int myAtoi(String s) {
        long a = 0;
        int minus = 0;
        int limit = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if ((ch == '+') || ch == '-' || Character.isDigit(ch)) {
                if (limit == 1 && ((ch == '+') || ch == '-')) break;

                else if (Character.isDigit(ch)) {
                    int digit = ch - '0';

                    if (a > (Integer.MAX_VALUE - digit) / 10) {
                        return (minus == 1) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                    }

                    a = (a * 10) + digit;
                    limit = 1;
                }
                else if (ch == '-') {
                    minus++;
                    limit = 1;
                }
                else limit = 1;
            }
            else if (ch == ' ' && limit == 1) break;
            else if (ch != ' ') break;
        }

        if (minus == 1) a = -a;

        return (int) a;
    }
}

public class Strings_Med_8_String_to_Integer_atoi {
    public static void main(String[] args) {
       String s= "9223372036854775808";
        System.out.println(new Solution8().myAtoi(s));

    }
}
