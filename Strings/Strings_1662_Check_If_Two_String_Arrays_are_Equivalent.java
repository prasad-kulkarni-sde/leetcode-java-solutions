package Strings;
/*Given two string arrays word1 and word2, return true if the two arrays represent the same string, and false otherwise.

A string is represented by an array if the array elements concatenated in order forms the string.

I did it on my own*/
class Solution1662 {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder c= new StringBuilder();
        StringBuilder d= new StringBuilder();
        for (String s : word1) {
            c.append(s);
        }
        for (String s : word2) {
            d.append(s);
        }
        System.out.println(c);
        System.out.println(d);
        return c.compareTo(d) == 0;
    }
}
public class Strings_1662_Check_If_Two_String_Arrays_are_Equivalent {
    public static void main(String[] args) {
        Solution1662 sol= new Solution1662();
        String[]word1 = {"ab", "c"}, word2 = {"a", "bc"};
        System.out.println(sol.arrayStringsAreEqual(word1,word2));

    }
}
