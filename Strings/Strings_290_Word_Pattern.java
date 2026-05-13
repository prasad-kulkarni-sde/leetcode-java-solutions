package Strings;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/*Given a pattern and a string s, find if s follows the same pattern.

Here follow means a full match, such that there is a bijection between a letter in pattern and a non-empty word in s. Specifically:

Each letter in pattern maps to exactly one unique word in s.
Each unique word in s maps to exactly one letter in pattern.
No two letters map to the same word, and no two words map to the same letter.

Solved watching video */
class Solution290 {
    public boolean wordPattern(String pattern, String s) {
        String[]arr= s.split(" ");
        if(pattern.length()!=arr.length) return false;
        Map<Character,String> map= new HashMap<>();
        for(int i=0;i<pattern.length();i++){
            char ch= pattern.charAt(i);
            if(map.containsKey(ch)&&!Objects.equals(map.get(ch), arr[i])) return false;

            else if(map.containsValue(arr[i])&& !map.containsKey(ch)) return false;
            else map.put(ch,arr[i]);

        }

        return true;
    }
}
public class Strings_290_Word_Pattern {
    public static void main(String[] args) {
        String pattern = "abba", s = "dog cat cat dog";
        String[]arr= s.split(" ");
        System.out.println(new Solution290().wordPattern(pattern,s));

    }
}
