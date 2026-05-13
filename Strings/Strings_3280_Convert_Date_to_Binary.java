/*You are given a string date representing a Gregorian calendar date in the yyyy-mm-dd format.

date can be written in its binary representation obtained by converting year, month, and day to their binary representations without any leading zeroes and writing them down in year-month-day format.

Return the binary representation of date. I did it on my own*/

package Strings;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

class Solution3280 {
    public String convertDateToBinary(String date) {
        int a= Integer.parseInt(date.substring(0,4));
        int b= Integer.parseInt(date.substring(5,7));
        int c= Integer.parseInt(date.substring(8));

        String d= Integer.toBinaryString(a);
        String e= Integer.toBinaryString(b);
        String f= Integer.toBinaryString(c);

        String m = d+"-"+e+"-"+f;
        return m;

    }
}
public class Strings_3280_Convert_Date_to_Binary {
    public static void main(String[] args) throws Exception {

       String date = "1900-01-01";
        Solution3280 sol= new Solution3280();
        String m= sol.convertDateToBinary(date);
        System.out.println(m);
    }
}
