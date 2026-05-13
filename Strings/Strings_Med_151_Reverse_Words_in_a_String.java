package Strings;
/*Given an input string s, reverse the order of the words.

A word is defined as a sequence of non-space characters. The words in s will be separated by at least one space.

Return a string of the words in reverse order concatenated by a single space.

Note that s may contain leading or trailing spaces or multiple spaces between two words. The returned string should only have a single space separating the words. Do not include any extra spaces.

99% on my own */
class Solution151 {
    public String reverseWords(String s) {
        StringBuilder a= new StringBuilder();
        StringBuilder b= new StringBuilder();
        for (int i = s.length()-1; i >=0; i--) {
            if(s.charAt(i)!=' ') a.append(s.charAt(i));
            if (s.charAt(i) == ' ' && i!=0&&  s.charAt(i - 1) != ' ' ) {
                a.reverse();
                b.append(' ');
                a.trimToSize();
                b.append(a);

                b.trimToSize();
                a = new StringBuilder();
            }
            if (i==0){
                a.reverse();

                b.append(' ');
                b.append(a);
            }

        }
        return String.valueOf(b).trim();

    }
}

public class Strings_Med_151_Reverse_Words_in_a_String {
    public static void main(String[] args) {
        String s= "    hello world   ";
        System.out.println(new Solution151().reverseWords(s));

    }
}
