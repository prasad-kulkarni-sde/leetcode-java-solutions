package Strings;
/*omo
*
* A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string s, return true if it is a palindrome, or false otherwise.
*
* */
class Solution125 {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        StringBuilder a= new StringBuilder();
        for (int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if ( (('a'-ch)<=49 && ('a'-ch)>=40)||((ch-'a')>=0) && (ch-'a')<26){
                a.append(ch);
            }
        }
        System.out.println(a);
        System.out.println(a.reverse());
        return String.valueOf(a).equals(String.valueOf(a.reverse())) ;


    }
}
public class Strings_125_Valid_Palindrome {
    public static void main(String[] args) {
        String s = "Marge, let's \\\"[went].\\\" I await {news} telegram.";
        System.out.println(new Solution125().isPalindrome(s));
    }
}
