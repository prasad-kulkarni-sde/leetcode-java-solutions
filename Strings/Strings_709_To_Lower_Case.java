package Strings;
/*Given a string s, return the string after replacing every uppercase letter with the same lowercase letter.
*
* I did it on my own */
class Solution709 {
    public String toLowerCase(String s) {
        return s.toLowerCase();
    }
}
public class Strings_709_To_Lower_Case {
    public static void main(String[] args) {
        String s = "Hello";
        Solution709 sol= new Solution709();
        System.out.println(sol.toLowerCase(s));

    }
}
