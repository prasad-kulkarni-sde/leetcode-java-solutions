package Strings;

import java.math.BigInteger;

/*A decimal number is called deci-binary if each of its digits is either 0 or 1 without any leading zeros. For example, 101 and 1100 are
  deci-binary, while 112 and 3001 are not.

Given a string n that represents a positive decimal integer, return the minimum number of positive deci-binary numbers needed so that they
 sum up to n.

 Did it on my own, but it has the worst runtime*/

class Solution1689 {
    public int minPartitions(String n) {
        int greatest=0;
        for (int i=0; i<n.length();i++) {
            if (Integer.parseInt(String.valueOf(n.charAt(i))) > greatest){
                greatest= Integer.parseInt(String.valueOf(n.charAt(i)));
            }
        }
        return (greatest);

    }
}
public class Strings_1689_Partitioning_Into_Minimum_Number_Of_Deci_Binary_Numbers {
    public static void main(String[] args) {
        String n= "27346209830709182346";
        Solution1689 sol= new Solution1689();
        System.out.println(sol.minPartitions(n));

    }
}
