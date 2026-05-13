package Arrays;

import java.util.ArrayList;
import java.util.List;
/*Given an array of strings words and a string s, determine if s is an acronym of words.

The string s is considered an acronym of words if it can be formed by concatenating the first character of each string in words in order. For example, "ab" can be formed from ["apple", "banana"], but it can't be formed from ["bear", "aardvark"].

Return true if s is an acronym of words, and false otherwise.

I did it on my own, though below is better solution, I used string, below is string builder */

class Solution2828 {
    public boolean isAcronym(List<String> words, String s) {
        StringBuilder a= new StringBuilder();
        for (String word : words) {
            a.append(word.charAt(0));
        }
        return a.toString().equals(s);
    }
}
public class Array_Prob_2828_Check_if_a_String_Is_an_Acronym_of_Words {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>();
        words.add("alice");
        words.add("bob");
        words.add("charlie");
        String s= "abc";
        Solution2828 sol= new Solution2828();
        System.out.println(sol.isAcronym(words,s));

    }
}
